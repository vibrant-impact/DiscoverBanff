package com.vibrantimpact.discoverbanff.ui.locations

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.unit.dp
import com.vibrantimpact.discoverbanff.audio.GameSound
import com.vibrantimpact.discoverbanff.audio.SoundManager
import com.vibrantimpact.discoverbanff.data.InventoryItem
import com.vibrantimpact.discoverbanff.data.LocationId
import com.vibrantimpact.discoverbanff.data.SceneHotspot
import com.vibrantimpact.discoverbanff.data.SceneOverlayObject
import com.vibrantimpact.discoverbanff.ui.components.HotspotZoomOverlay
import com.vibrantimpact.discoverbanff.ui.components.ImageSceneView
import com.vibrantimpact.discoverbanff.ui.components.InventoryView
import com.vibrantimpact.discoverbanff.ui.components.ItemCollectedOverlay
import com.vibrantimpact.discoverbanff.ui.components.JournalView
import com.vibrantimpact.discoverbanff.ui.hud.TopHUDView
import com.vibrantimpact.discoverbanff.viewmodel.GameViewModel

private enum class ObservatoryZoomOverlay {
    LOCKER_NEEDS_KEY, LOCKER_WITH_KEY, OBSERVATORY_JOURNAL_LEAD,
}

/**
 * Scene screen for the Sulphur Mountain Observatory weather station.
 * Features old equipment inspection, logbook reading yielding tunnel mountain lore,
 * and a cabinet lock puzzle unlocked using the Observatory Locker Key.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ObservatoryView(
    viewModel: GameViewModel,
    modifier: Modifier = Modifier
) {
    val canvasSize = remember { Size(1290f, 2796f) }

    var showingInventory by remember { mutableStateOf(false) }
    var showingJournal by remember { mutableStateOf(false) }

    var alertTitle by remember { mutableStateOf("") }
    var alertMessage by remember { mutableStateOf("") }
    var showingAlert by remember { mutableStateOf(false) }

    var activeZoomOverlay by remember { mutableStateOf<ObservatoryZoomOverlay?>(null) }
    var collectedItemOverlay by remember { mutableStateOf<InventoryItem?>(null) }

    val rawHotspots = remember {
        listOf(
            SceneHotspot("locker", "Observatory Locker", Rect(748f, 1410f, 748f + 207f, 1410f + 289f)),
            SceneHotspot("logbook", "Observatory Logbook", Rect(955f, 1214f, 955f + 335f, 1214f + 566f)),
            SceneHotspot("old_equipment", "Old Observatory Equipment", Rect(20f, 1217f, 20f + 553f, 1217f + 512f))
        )
    }

    val activeHotspots = remember(viewModel.hasCollectedObservatoryJournalLead, viewModel.hasCollectedRustyCrowbar) {
        rawHotspots.filter { hotspot ->
            when (hotspot.id) {
                "logbook" -> !viewModel.hasCollectedObservatoryJournalLead
                "locker" -> !viewModel.hasCollectedRustyCrowbar
                else -> true
            }
        }
    }

    val activeOverlayObjects = remember(viewModel.hasCollectedRustyCrowbar) {
        val list = mutableListOf<SceneOverlayObject>()
        if (viewModel.hasCollectedRustyCrowbar) {
            list.add(
                SceneOverlayObject(
                    "locker_open",
                    "observatory_lock_gone_overlay",
                    Rect(744f, 1466f, 744f + 204f, 1466f + 238f)
                )
            )
        }
        list
    }

    Box(modifier = modifier.fillMaxSize()) {
        ImageSceneView(
            imageName = "observatory_base",
            canvasSize = canvasSize,
            hotspots = activeHotspots,
            overlayObjects = activeOverlayObjects,
            showDebugHotspots = false,
            onHotspotTapped = { hotspot ->
                SoundManager.shared.play(GameSound.TAP, 0.4f)
                when (hotspot.id) {
                    "logbook" -> {
                        activeZoomOverlay = ObservatoryZoomOverlay.OBSERVATORY_JOURNAL_LEAD
                    }
                    "locker" -> {
                        if (viewModel.hasInventoryItem(InventoryItem.OBSERVATORY_LOCKER_KEY)) {
                            activeZoomOverlay = ObservatoryZoomOverlay.LOCKER_WITH_KEY
                        } else {
                            activeZoomOverlay = ObservatoryZoomOverlay.LOCKER_NEEDS_KEY
                        }
                    }

                    "old_equipment" -> {
                        alertTitle = "Old Observatory Equipment"
                        alertMessage = "The equipment is dusty and dated. Whoever worked here believed logs and measurements mattered — even when no one else was watching."
                        showingAlert = true
                    }
                }
            }
        )

        TopHUDView(
            locationTitle = "Sulphur Mountain Observatory",
            locationSubtitle = "Records from the summit",
            onBagTapped = {
                SoundManager.shared.play(GameSound.CLICK, 0.5f)
                showingInventory = true },
            onJournalTapped = {
                SoundManager.shared.play(GameSound.CLICK, 0.5f)
                showingJournal = true }
        )

        Button(
            onClick = {
                SoundManager.shared.play(GameSound.LOCATION_TRAVEL, 0.5f)
                viewModel.currentLocation = LocationId.SULPHUR_MOUNTAIN },
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(16.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null)
            Spacer(modifier = Modifier.size(8.dp))
            Text("Back Outside")
        }

        when (activeZoomOverlay) {
            ObservatoryZoomOverlay.OBSERVATORY_JOURNAL_LEAD -> {
                HotspotZoomOverlay(
                    title = "Sanson's Logbook",
                    imageName = "zoom_observatory_logbook",
                    description = "The logbook is full of weather notes, summit conditions, and tiny sketches in the margins.\n\nOne entry is circled:\n\n“Large tracks visible below Tunnel Mountain after last snowfall. Not bear. Not boot. Direction suggests possible cave access above the timberline.”\n\nI wonder what's in that cave.",
                    primaryButtonTitle = "Add to Journal",
                    onPrimaryAction = {
                        SoundManager.shared.play(GameSound.ITEM_COLLECT, 0.85f)
                        viewModel.saveObservatoryLogbookToJournal()
                        activeZoomOverlay = null
                        collectedItemOverlay = InventoryItem.OBSERVATORY_JOURNAL_LEAD
                    },
                    onClose = {
                        SoundManager.shared.play(GameSound.CLOSE, 0.45f)
                        activeZoomOverlay = null
                    }
                )
            }
            ObservatoryZoomOverlay.LOCKER_NEEDS_KEY -> {
                HotspotZoomOverlay(
                    title = "Locked Locker",
                    imageName = "zoom_observatory_lock",
                    description = "The metal locker is locked tight. Where might I find the key?",
                    primaryButtonTitle = "Close",
                    onPrimaryAction = {
                        SoundManager.shared.play(GameSound.CLOSE, 0.45f)
                        activeZoomOverlay = null
                    },
                    onClose = {
                        SoundManager.shared.play(GameSound.CLOSE, 0.45f)
                        activeZoomOverlay = null
                    }
                )
            }
            ObservatoryZoomOverlay.LOCKER_WITH_KEY -> {
                HotspotZoomOverlay(
                    title = "Observatory Locker",
                    imageName = "zoom_observatory_lock",
                    description = "The locker clicks open with the key. Inside, nestled in an oily cloth, is a rusty crowbar. It looks heavy enough to pry through thick ice or old boards.",
                    primaryButtonTitle = "Take Rusty Crowbar",
                    onPrimaryAction = {
                        SoundManager.shared.play(GameSound.ITEM_COLLECT, 0.85f)
                        viewModel.hasOpenedObservatoryLocker = true
                        viewModel.useInventoryItem(InventoryItem.OBSERVATORY_LOCKER_KEY)
                        viewModel.collectInventoryItem(InventoryItem.RUSTY_CROWBAR)
                        activeZoomOverlay = null
                        collectedItemOverlay = InventoryItem.RUSTY_CROWBAR
                    },
                    onClose = {
                        SoundManager.shared.play(GameSound.CLOSE, 0.45f)
                        activeZoomOverlay = null
                    }
                )
            }
            null -> {}
        }

        collectedItemOverlay?.let { item ->
            val isJournalLead = item == InventoryItem.OBSERVATORY_JOURNAL_LEAD
            ItemCollectedOverlay(
                item = item,
                headerText = if (isJournalLead) "Added to Journal" else "Item Collected",
                buttonTitle = if (isJournalLead) "Close" else "Add to Bag",
                onDismiss = {
                    SoundManager.shared.play(GameSound.CLOSE, 0.45f)
                    collectedItemOverlay = null
                }
            )
        }
    }

    if (showingInventory) {
        ModalBottomSheet(onDismissRequest = { showingInventory = false }) {
            InventoryView(items = viewModel.inventory, onDismiss = {
                SoundManager.shared.play(GameSound.CLOSE, 0.45f)
                showingInventory = false })
        }
    }

    if (showingJournal) {
        ModalBottomSheet(onDismissRequest = { showingJournal = false }) {
            JournalView(
                journalPhotos = viewModel.journalPhotos,
                photoCount = viewModel.photoCount,
                totalPhotoCount = viewModel.totalPhotoCount,
                researcherRank = viewModel.researcherRank,
                researcherRankMessage = viewModel.researcherRankMessage,
                hasObservatoryLogbookEntry = viewModel.hasCollectedObservatoryJournalLead,
                onDismiss = {
                    SoundManager.shared.play(GameSound.CLOSE, 0.45f)
                    showingJournal = false },
                onResetGame = {
                    viewModel.resetForNewGame()
                }
            )
        }
    }

    if (showingAlert) {
        AlertDialog(
            onDismissRequest = { showingAlert = false },
            title = { Text(alertTitle) },
            text = { Text(alertMessage) },
            confirmButton = { TextButton(onClick = { showingAlert = false }) { Text("OK") } }
        )
    }
}