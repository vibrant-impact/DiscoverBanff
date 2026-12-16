package com.vibrantimpact.discoverbanff.data

import android.content.Context
import androidx.core.content.edit
import com.vibrantimpact.discoverbanff.viewmodel.GameViewModel

/**
 * Persists and restores player progress for Discover Banff using SharedPreferences.
 */
object GameSaveManager {

    private const val preferencesFileName = "discoverBanffSaveState"
    private const val keyHasSavedProgress = "hasSavedProgress"
    private const val keyHasStartedGame = "hasStartedGame"
    private const val keyCurrentLocation = "currentLocation"

    private const val keyHasOpenedMailbox = "hasOpenedMailbox"
    private const val keyHasReadMailboxNote = "hasReadMailboxNote"
    private const val keyHasCollectedShovel = "hasCollectedShovel"
    private const val keyIsMuseumDoorUnlocked = "isMuseumDoorUnlocked"
    private const val keyHasSeenReturnFromLairMessage = "hasSeenReturnFromLairMessage"

    private const val keyHasCollectedGaffHook = "hasCollectedGaffHook"
    private const val keyHasOpenedFallsCanister = "hasOpenedFallsCanister"
    private const val keyHasCollectedWoodenMatches = "hasCollectedWoodenMatches"

    private const val keyHasOpenedBasinChest = "hasOpenedBasinChest"
    private const val keyHasCollectedVintageBrassToken = "hasCollectedVintageBrassToken"

    private const val keyHasPhotographedGhostBride = "hasPhotographedGhostBride"
    private const val keyHasFoundCafeLead = "hasFoundCafeLead"

    private const val keyHasEnteredSnowyOwlCafe = "hasEnteredSnowyOwlCafe"
    private const val keyHasTradedVintageBrassToken = "hasTradedVintageBrassToken"
    private const val keyHasCollectedObservatoryStoryLead = "hasCollectedObservatoryStoryLead"

    private const val keyHasCollectedObservatoryLockerKey = "hasCollectedObservatoryLockerKey"
    private const val keyHasMeltedWeatherStationDoorIce = "hasMeltedWeatherStationDoorIce"

    private const val keyHasReadObservatoryLogbook = "hasReadObservatoryLogbook"
    private const val keyHasCollectedObservatoryJournalLead = "hasCollectedObservatoryJournalLead"
    private const val keyHasOpenedObservatoryLocker = "hasOpenedObservatoryLocker"
    private const val keyHasCollectedRustyCrowbar = "hasCollectedRustyCrowbar"

    private const val keyHasOpenedMinnewankaCrate = "hasOpenedMinnewankaCrate"
    private const val keyHasCollectedWoodcuttersAxe = "hasCollectedWoodcuttersAxe"

    private const val keyHasBrokenCaveEntranceBoards = "hasBrokenCaveEntranceBoards"
    private const val keyHasTriggeredIcicleFall = "hasTriggeredIcicleFall"

    private const val keyHasWokenInBigfootLair = "hasWokenInBigfootLair"
    private const val keyHasInspectedLairExit = "hasInspectedLairExit"
    private const val keyHasMetBigfootFamily = "hasMetBigfootFamily"
    private const val keyHasInspectedLostLemonMine = "hasInspectedLostLemonMine"
    private const val keyHasTakenBigfootEvidencePhoto = "hasTakenBigfootEvidencePhoto"
    private const val keyHasEscapedBigfootLair = "hasEscapedBigfootLair"
    private const val keyHasReturnedFromBigfootLair = "hasReturnedFromBigfootLair"
    private const val keyHasFoundGoldNuggetInPocket = "hasFoundGoldNuggetInPocket"
    private const val keyHasSpokenToCuratorAfterLair = "hasSpokenToCuratorAfterLair"
    private const val keyShouldShowMuseumWakeUpAfterLair = "shouldShowMuseumWakeUpAfterLair"

    private const val keyCollectedInventoryItemIds = "collectedInventoryItemIds"
    private const val keyUsedInventoryItemIds = "usedInventoryItemIds"
    private const val keyPhotoIds = "photoIds"
    private const val keyHasSolvedCuratorPuzzle = "hasSolvedCuratorPuzzle"

    fun saveGame(context: Context, gameViewModel: GameViewModel) {
        val sharedPreferences = context.getSharedPreferences(preferencesFileName, Context.MODE_PRIVATE)
        sharedPreferences.edit {
            putBoolean(keyHasSavedProgress, true)
            putBoolean(keyHasStartedGame, gameViewModel.hasStartedGame)
            putString(keyCurrentLocation, gameViewModel.currentLocation.name)

            putBoolean(keyHasOpenedMailbox, gameViewModel.hasOpenedMailbox)
            putBoolean(keyHasReadMailboxNote, gameViewModel.hasReadMailboxNote)
            putBoolean(keyHasCollectedShovel, gameViewModel.hasCollectedShovel)
            putBoolean(keyIsMuseumDoorUnlocked, gameViewModel.isMuseumDoorUnlocked)
            putBoolean(keyHasSeenReturnFromLairMessage, gameViewModel.hasSeenReturnFromLairMessage)

            putBoolean(keyHasCollectedGaffHook, gameViewModel.hasCollectedGaffHook)
            putBoolean(keyHasOpenedFallsCanister, gameViewModel.hasOpenedFallsCanister)
            putBoolean(keyHasCollectedWoodenMatches, gameViewModel.hasCollectedWoodenMatches)

            putBoolean(keyHasOpenedBasinChest, gameViewModel.hasOpenedBasinChest)
            putBoolean(keyHasCollectedVintageBrassToken, gameViewModel.hasCollectedVintageBrassToken)

            putBoolean(keyHasPhotographedGhostBride, gameViewModel.hasPhotographedGhostBride)
            putBoolean(keyHasFoundCafeLead, gameViewModel.hasFoundCafeLead)

            putBoolean(keyHasEnteredSnowyOwlCafe, gameViewModel.hasEnteredSnowyOwlCafe)
            putBoolean(keyHasTradedVintageBrassToken, gameViewModel.hasTradedVintageBrassToken)
            putBoolean(keyHasCollectedObservatoryStoryLead, gameViewModel.hasCollectedObservatoryStoryLead)

            putBoolean(keyHasCollectedObservatoryLockerKey, gameViewModel.hasCollectedObservatoryLockerKey)
            putBoolean(keyHasMeltedWeatherStationDoorIce, gameViewModel.hasMeltedWeatherStationDoorIce)

            putBoolean(keyHasReadObservatoryLogbook, gameViewModel.hasReadObservatoryLogbook)
            putBoolean(keyHasCollectedObservatoryJournalLead, gameViewModel.hasCollectedObservatoryJournalLead)
            putBoolean(keyHasOpenedObservatoryLocker, gameViewModel.hasOpenedObservatoryLocker)
            putBoolean(keyHasCollectedRustyCrowbar, gameViewModel.hasCollectedRustyCrowbar)

            putBoolean(keyHasOpenedMinnewankaCrate, gameViewModel.hasOpenedMinnewankaCrate)
            putBoolean(keyHasCollectedWoodcuttersAxe, gameViewModel.hasCollectedWoodcuttersAxe)

            putBoolean(keyHasBrokenCaveEntranceBoards, gameViewModel.hasBrokenCaveEntranceBoards)
            putBoolean(keyHasTriggeredIcicleFall, gameViewModel.hasTriggeredIcicleFall)

            putBoolean(keyHasWokenInBigfootLair, gameViewModel.hasWokenInBigfootLair)
            putBoolean(keyHasInspectedLairExit, gameViewModel.hasInspectedLairExit)
            putBoolean(keyHasMetBigfootFamily, gameViewModel.hasMetBigfootFamily)
            putBoolean(keyHasInspectedLostLemonMine, gameViewModel.hasInspectedLostLemonMine)
            putBoolean(keyHasTakenBigfootEvidencePhoto, gameViewModel.hasTakenBigfootEvidencePhoto)
            putBoolean(keyHasEscapedBigfootLair, gameViewModel.hasEscapedBigfootLair)
            putBoolean(keyHasReturnedFromBigfootLair, gameViewModel.hasReturnedFromBigfootLair)
            putBoolean(keyHasFoundGoldNuggetInPocket, gameViewModel.hasFoundGoldNuggetInPocket)
            putBoolean(keyHasSpokenToCuratorAfterLair, gameViewModel.hasSpokenToCuratorAfterLair)
            putBoolean(keyShouldShowMuseumWakeUpAfterLair, gameViewModel.shouldShowMuseumWakeUpAfterLair)

            putStringSet(keyCollectedInventoryItemIds, gameViewModel.collectedInventoryItemIDs.toSet())
            putStringSet(keyUsedInventoryItemIds, gameViewModel.usedInventoryItemIDs.toSet())
            putStringSet(keyPhotoIds, gameViewModel.photoIDs.toSet())
            putBoolean(keyHasSolvedCuratorPuzzle, gameViewModel.hasSolvedCuratorPuzzle)
        }
    }

    fun restoreGame(context: Context, gameViewModel: GameViewModel): Boolean {
        val sharedPreferences = context.getSharedPreferences(preferencesFileName, Context.MODE_PRIVATE)
        if (!sharedPreferences.getBoolean(keyHasSavedProgress, false)) {
            return false
        }

        val savedLocationName = sharedPreferences.getString(keyCurrentLocation, LocationId.MUSEUM_EXTERIOR.name)
        val restoredLocation = runCatching {
            LocationId.valueOf(savedLocationName ?: LocationId.MUSEUM_EXTERIOR.name)
        }.getOrDefault(LocationId.MUSEUM_EXTERIOR)

        gameViewModel.applySavedProgress(
            restoredStartedGame = sharedPreferences.getBoolean(keyHasStartedGame, false),
            restoredLocation = restoredLocation,
            restoredOpenedMailbox = sharedPreferences.getBoolean(keyHasOpenedMailbox, false),
            restoredReadMailboxNote = sharedPreferences.getBoolean(keyHasReadMailboxNote, false),
            restoredCollectedShovel = sharedPreferences.getBoolean(keyHasCollectedShovel, false),
            restoredMuseumDoorUnlocked = sharedPreferences.getBoolean(keyIsMuseumDoorUnlocked, false),
            restoredSeenReturnFromLairMessage = sharedPreferences.getBoolean(keyHasSeenReturnFromLairMessage, false),
            restoredCollectedGaffHook = sharedPreferences.getBoolean(keyHasCollectedGaffHook, false),
            restoredOpenedFallsCanister = sharedPreferences.getBoolean(keyHasOpenedFallsCanister, false),
            restoredCollectedWoodenMatches = sharedPreferences.getBoolean(keyHasCollectedWoodenMatches, false),
            restoredOpenedBasinChest = sharedPreferences.getBoolean(keyHasOpenedBasinChest, false),
            restoredCollectedVintageBrassToken = sharedPreferences.getBoolean(keyHasCollectedVintageBrassToken, false),
            restoredPhotographedGhostBride = sharedPreferences.getBoolean(keyHasPhotographedGhostBride, false),
            restoredFoundCafeLead = sharedPreferences.getBoolean(keyHasFoundCafeLead, false),
            restoredEnteredSnowyOwlCafe = sharedPreferences.getBoolean(keyHasEnteredSnowyOwlCafe, false),
            restoredTradedVintageBrassToken = sharedPreferences.getBoolean(keyHasTradedVintageBrassToken, false),
            restoredCollectedObservatoryStoryLead = sharedPreferences.getBoolean(keyHasCollectedObservatoryStoryLead, false),
            restoredCollectedObservatoryLockerKey = sharedPreferences.getBoolean(keyHasCollectedObservatoryLockerKey, false),
            restoredMeltedWeatherStationDoorIce = sharedPreferences.getBoolean(keyHasMeltedWeatherStationDoorIce, false),
            restoredReadObservatoryLogbook = sharedPreferences.getBoolean(keyHasReadObservatoryLogbook, false),
            restoredCollectedObservatoryJournalLead = sharedPreferences.getBoolean(keyHasCollectedObservatoryJournalLead, false),
            restoredOpenedObservatoryLocker = sharedPreferences.getBoolean(keyHasOpenedObservatoryLocker, false),
            restoredCollectedRustyCrowbar = sharedPreferences.getBoolean(keyHasCollectedRustyCrowbar, false),
            restoredOpenedMinnewankaCrate = sharedPreferences.getBoolean(keyHasOpenedMinnewankaCrate, false),
            restoredCollectedWoodcuttersAxe = sharedPreferences.getBoolean(keyHasCollectedWoodcuttersAxe, false),
            restoredBrokenCaveEntranceBoards = sharedPreferences.getBoolean(keyHasBrokenCaveEntranceBoards, false),
            restoredTriggeredIcicleFall = sharedPreferences.getBoolean(keyHasTriggeredIcicleFall, false),
            restoredWokenInBigfootLair = sharedPreferences.getBoolean(keyHasWokenInBigfootLair, false),
            restoredInspectedLairExit = sharedPreferences.getBoolean(keyHasInspectedLairExit, false),
            restoredMetBigfootFamily = sharedPreferences.getBoolean(keyHasMetBigfootFamily, false),
            restoredInspectedLostLemonMine = sharedPreferences.getBoolean(keyHasInspectedLostLemonMine, false),
            restoredTakenBigfootEvidencePhoto = sharedPreferences.getBoolean(keyHasTakenBigfootEvidencePhoto, false),
            restoredEscapedBigfootLair = sharedPreferences.getBoolean(keyHasEscapedBigfootLair, false),
            restoredReturnedFromBigfootLair = sharedPreferences.getBoolean(keyHasReturnedFromBigfootLair, false),
            restoredFoundGoldNuggetInPocket = sharedPreferences.getBoolean(keyHasFoundGoldNuggetInPocket, false),
            restoredSpokenToCuratorAfterLair = sharedPreferences.getBoolean(keyHasSpokenToCuratorAfterLair, false),
            restoredShowMuseumWakeUpAfterLair = sharedPreferences.getBoolean(keyShouldShowMuseumWakeUpAfterLair, false),
            restoredCollectedInventoryIds = sharedPreferences.getStringSet(keyCollectedInventoryItemIds, emptySet())?.toSet() ?: emptySet(),
            restoredUsedInventoryIds = sharedPreferences.getStringSet(keyUsedInventoryItemIds, emptySet())?.toSet() ?: emptySet(),
            restoredPhotoIds = sharedPreferences.getStringSet(keyPhotoIds, emptySet())?.toSet() ?: emptySet(),
            restoredSolvedCuratorPuzzle = sharedPreferences.getBoolean(keyHasSolvedCuratorPuzzle, false)
        )
        return true
    }

    fun clearSavedGame(context: Context) {
        val sharedPreferences = context.getSharedPreferences(preferencesFileName, Context.MODE_PRIVATE)
        sharedPreferences.edit {
            clear()
        }
    }
}