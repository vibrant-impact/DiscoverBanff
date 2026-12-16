package com.vibrantimpact.discoverbanff.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Replay
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.vibrantimpact.discoverbanff.data.GameSaveManager
import com.vibrantimpact.discoverbanff.data.Photo

/**
 * Bottom sheet modal displaying captured historical photos, collection counts,
 * field notes, researcher rank progress, and a game reset option.
 */
@Composable
fun JournalView(
    journalPhotos: List<Photo>,
    photoCount: Int,
    totalPhotoCount: Int,
    researcherRank: String,
    researcherRankMessage: String,
    hasObservatoryLogbookEntry: Boolean = false,
    onResetGame: () -> Unit = {},
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var showResetConfirmation by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFF16181D))
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onDismiss) {
                Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = "Close",
                    tint = Color.White.copy(alpha = 0.9f)
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Journal",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }

        // Collection Progress Summary Card
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp, bottom = 10.dp)
                .background(Color(0xFF22262F), RoundedCornerShape(16.dp))
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Historical photos captured:", fontWeight = FontWeight.Bold, color = Color.Gray)
                Text("$photoCount / $totalPhotoCount", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Color.White)
            }

            HorizontalDivider(color = Color.White.copy(alpha = 0.1f))

            Text(researcherRankMessage, fontSize = 13.sp, color = Color.LightGray)
            Text("Capture all 9 clues and solve the Curator's puzzle to earn Master Lorekeeper status.", fontSize = 13.sp, color = Color.LightGray)

            HorizontalDivider(color = Color.White.copy(alpha = 0.1f))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Researcher Rank:", fontWeight = FontWeight.Bold, color = Color.White)
                Text(
                    text = researcherRank,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    color = if (researcherRank == "Curious Visitor") Color(0xFFFFD54F) else Color(0xFF66BB6A)
                )
            }
        }

        // Reset Game Button
        OutlinedButton(
            onClick = { showResetConfirmation = true },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 12.dp),
            border = BorderStroke(1.dp, Color(0xFFFF8A80).copy(alpha = 0.65f)),
            shape = RoundedCornerShape(10.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Replay,
                contentDescription = null,
                tint = Color(0xFFFF8A80),
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Reset Game",
                color = Color(0xFFFF8A80),
                fontWeight = FontWeight.Bold
            )
        }

        if (journalPhotos.isEmpty() && !hasObservatoryLogbookEntry) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(vertical = 40.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Icon(Icons.Default.CameraAlt, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(56.dp))
                Spacer(modifier = Modifier.size(16.dp))
                Text("No Journal Photos Yet", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.White)
                Text(
                    "Take photos of important Banff history hotspots to collect notes and hidden letters.",
                    fontSize = 14.sp,
                    color = Color.Gray,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = 32.dp, vertical = 8.dp)
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                if (hasObservatoryLogbookEntry) {
                    item {
                        val storyLeadResId = context.resources.getIdentifier(
                            "item_observatory_story_lead",
                            "drawable",
                            context.packageName
                        )

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Color(0xFF22262F), RoundedCornerShape(12.dp))
                                .padding(12.dp),
                            horizontalArrangement = Arrangement.spacedBy(14.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            if (storyLeadResId != 0) {
                                Image(
                                    painter = painterResource(id = storyLeadResId),
                                    contentDescription = "Sanson's Observatory Logbook",
                                    contentScale = ContentScale.Fit,
                                    modifier = Modifier
                                        .size(72.dp)
                                        .background(Color.White.copy(alpha = 0.08f), RoundedCornerShape(8.dp))
                                        .padding(6.dp)
                                )
                            }

                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = "Sanson's Observatory Logbook",
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFFFFD54F),
                                    fontSize = 16.sp
                                )
                                Text(
                                    text = "“Large tracks visible below Tunnel Mountain after last snowfall. Not bear. Not boot. Direction suggests possible cave access above the timberline.”",
                                    fontSize = 13.sp,
                                    color = Color.LightGray
                                )
                            }
                        }
                    }
                }

                items(journalPhotos) { photo ->
                    val imageResId = context.resources.getIdentifier(photo.cameraImageName, "drawable", context.packageName)
                    val rotation = when (photo.id) {
                        Photo.museumExterior.id -> -2f
                        Photo.bowFalls.id -> 1.5f
                        Photo.caveAndBasin.id -> -1f
                        Photo.banffSpringsHotel.id -> 2f
                        Photo.downtownBanff.id -> -1.5f
                        Photo.hotSprings.id -> 1f
                        Photo.sulphurMountain.id -> -2f
                        Photo.lakeMinnewanka.id -> 1.8f
                        Photo.tunnelMountain.id -> -0.8f
                        else -> 0f
                    }

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color(0xFF22262F), RoundedCornerShape(12.dp))
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.spacedBy(14.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Column(
                            modifier = Modifier
                                .rotate(rotation)
                                .shadow(4.dp, RoundedCornerShape(8.dp))
                                .background(Color.White, RoundedCornerShape(8.dp))
                                .padding(6.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            if (imageResId != 0) {
                                Image(
                                    painter = painterResource(id = imageResId),
                                    contentDescription = photo.photoName,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier.size(68.dp)
                                )
                            }
                            Text(
                                text = photo.secretLetter,
                                fontWeight = FontWeight.Bold,
                                color = Color.Red,
                                fontSize = 12.sp
                            )
                        }

                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = photo.photoName,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White,
                                    fontSize = 16.sp,
                                    modifier = Modifier.weight(1f, fill = false)
                                )
                                Box(
                                    modifier = Modifier
                                        .size(34.dp)
                                        .background(Color(0xFFFF9800).copy(alpha = 0.15f), CircleShape),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(photo.secretLetter, color = Color(0xFFFF9800), fontWeight = FontWeight.Bold, fontSize = 16.sp)
                                }
                            }
                            Text(photo.historicalNote, fontSize = 13.sp, color = Color.LightGray)
                        }
                    }
                }
            }
        }
    }

    if (showResetConfirmation) {
        AlertDialog(
            onDismissRequest = { showResetConfirmation = false },
            title = { Text("Reset Game?") },
            text = { Text("This will clear your collected photos, bag items, and story progress so you can start over from the beginning.") },
            confirmButton = {
                TextButton(
                    onClick = {
                        showResetConfirmation = false
                        GameSaveManager.clearSavedGame(context)
                        onResetGame()
                        onDismiss()
                    }
                ) {
                    Text("Reset", color = Color(0xFFFF8A80), fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetConfirmation = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}