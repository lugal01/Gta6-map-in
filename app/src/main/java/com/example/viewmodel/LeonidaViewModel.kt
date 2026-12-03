package com.example.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.LeonidaCatalog
import com.example.data.ProgressRepository
import com.example.model.ActiveMissionRun
import com.example.model.ExplorerProgress
import com.example.model.LeonidaDistrict
import com.example.model.MapPoi
import com.example.model.MissionChoice
import com.example.model.MissionLogEntry
import com.example.model.PoiFilter
import com.example.model.Rarity
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

enum class AppTab {
    MAP,
    VEHICLES,
    MISSIONS
}

data class MapFocusRequest(
    val poiId: String,
    val mapX: Float,
    val mapY: Float,
    val token: Long = System.nanoTime()
)

data class LeonidaUiState(
    val currentTab: AppTab = AppTab.MAP,
    val activeFilter: PoiFilter = PoiFilter.ALL,
    val selectedDistrict: LeonidaDistrict? = null,
    val mapSearchQuery: String = "",
    val vehicleSearchQuery: String = "",
    val selectedRarity: Rarity? = null,
    val missionSearchQuery: String = "",
    val selectedPoiId: String? = null,
    val mapFocusRequest: MapFocusRequest? = null,
    val activeMissionRun: ActiveMissionRun? = null,
    val bannerNotification: String? = null
)

class LeonidaViewModel(
    private val repository: ProgressRepository
) : ViewModel() {

    val progress: StateFlow<ExplorerProgress> = repository.progressFlow.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = ExplorerProgress()
    )

    private val _uiState = MutableStateFlow(LeonidaUiState())
    val uiState: StateFlow<LeonidaUiState> = _uiState.asStateFlow()

    fun selectTab(tab: AppTab) {
        _uiState.update { it.copy(currentTab = tab) }
    }

    fun selectFilter(filter: PoiFilter) {
        _uiState.update { it.copy(activeFilter = filter) }
    }

    fun selectDistrict(district: LeonidaDistrict?) {
        _uiState.update { state ->
            state.copy(selectedDistrict = if (state.selectedDistrict == district) null else district)
        }
    }

    fun updateMapSearch(query: String) {
        _uiState.update { it.copy(mapSearchQuery = query) }
    }

    fun updateVehicleSearch(query: String) {
        _uiState.update { it.copy(vehicleSearchQuery = query) }
    }

    fun selectRarity(rarity: Rarity?) {
        _uiState.update { state ->
            state.copy(selectedRarity = if (state.selectedRarity == rarity) null else rarity)
        }
    }

    fun updateMissionSearch(query: String) {
        _uiState.update { it.copy(missionSearchQuery = query) }
    }

    fun selectPoi(poi: MapPoi?) {
        _uiState.update { it.copy(selectedPoiId = poi?.id) }
    }

    fun focusPoiOnMap(poiId: String) {
        val pin = LeonidaCatalog.findPin(poiId) ?: return
        _uiState.update {
            it.copy(
                currentTab = AppTab.MAP,
                activeFilter = PoiFilter.ALL,
                selectedDistrict = null,
                mapSearchQuery = "",
                selectedPoiId = pin.id,
                mapFocusRequest = MapFocusRequest(
                    poiId = pin.id,
                    mapX = pin.mapX,
                    mapY = pin.mapY
                )
            )
        }
    }

    fun consumeMapFocusRequest() {
        _uiState.update { it.copy(mapFocusRequest = null) }
    }

    fun toggleVehicleDiscovered(vehicleId: String) {
        viewModelScope.launch {
            val alreadyFound = progress.value.discoveredVehicleIds.contains(vehicleId)
            repository.toggleVehicleDiscovered(vehicleId)
            val vehicleName = LeonidaCatalog.findVehicle(vehicleId)?.name ?: "Véhicule"
            _uiState.update {
                it.copy(
                    bannerNotification = if (alreadyFound) {
                        "$vehicleName retiré du garage"
                    } else {
                        "$vehicleName ajouté au garage (+150 REP)"
                    }
                )
            }
        }
    }

    fun toggleWaypoint(poiId: String) {
        viewModelScope.launch {
            val currentWaypoint = progress.value.activeWaypointId
            val next = if (currentWaypoint == poiId) null else poiId
            repository.setWaypoint(next)
            val targetName = LeonidaCatalog.findPin(poiId)?.title ?: "Point d'intérêt"
            _uiState.update {
                it.copy(
                    bannerNotification = if (next == null) {
                        "Repère GPS retiré"
                    } else {
                        "Itinéraire GPS activé vers $targetName"
                    }
                )
            }
        }
    }

    fun toggleDistrictLabels() {
        viewModelScope.launch {
            repository.toggleDistrictLabels()
        }
    }

    fun startInteractiveMission(missionId: String) {
        val mission = LeonidaCatalog.findMission(missionId) ?: return
        _uiState.update {
            it.copy(
                selectedPoiId = null,
                activeMissionRun = ActiveMissionRun(mission = mission)
            )
        }
    }

    fun markCurrentChallengeSolved() {
        _uiState.update { state ->
            val run = state.activeMissionRun ?: return@update state
            state.copy(
                activeMissionRun = run.copy(challengeSolvedForCurrentStage = true)
            )
        }
    }

    fun chooseMissionOption(choice: MissionChoice) {
        val currentRun = _uiState.value.activeMissionRun ?: return
        val stage = currentRun.currentStage ?: return

        val nextHeat = (currentRun.heatStars + choice.heatDelta).coerceIn(0, 5)
        val nextStealth = (currentRun.stealthIntegrity + choice.stealthDelta).coerceIn(0, 100)
        val nextBonus = currentRun.accumulatedBonusCash + choice.bonusCash
        val updatedLog = currentRun.log + MissionLogEntry(
            stageTitle = stage.title,
            choiceLabel = choice.label,
            outcome = choice.outcomeText
        )

        val failedByHeatOrStealth = nextHeat >= 5 || nextStealth <= 0
        val nextStageIndex = currentRun.currentStageIndex + 1
        val reachedEnd = nextStageIndex >= currentRun.mission.stages.size

        val finished = failedByHeatOrStealth || reachedEnd
        val succeeded = reachedEnd && !failedByHeatOrStealth

        val updatedRun = currentRun.copy(
            currentStageIndex = if (finished) currentRun.currentStageIndex else nextStageIndex,
            heatStars = nextHeat,
            stealthIntegrity = nextStealth,
            accumulatedBonusCash = nextBonus,
            challengeSolvedForCurrentStage = false,
            lastOutcome = choice.outcomeText,
            log = updatedLog,
            isFinished = finished,
            isSuccess = succeeded
        )

        _uiState.update { it.copy(activeMissionRun = updatedRun) }

        if (finished && succeeded) {
            viewModelScope.launch {
                repository.recordMissionCompleted(
                    missionId = currentRun.mission.id,
                    cashEarned = updatedRun.finalPayout,
                    reputationEarned = currentRun.mission.reputationReward,
                    unlockedVehicleId = currentRun.mission.linkedVehicleId
                )
            }
        }
    }

    fun retryActiveMission() {
        val mission = _uiState.value.activeMissionRun?.mission ?: return
        _uiState.update {
            it.copy(activeMissionRun = ActiveMissionRun(mission = mission))
        }
    }

    fun closeMissionRun() {
        _uiState.update { it.copy(activeMissionRun = null) }
    }

    fun resetProgress() {
        viewModelScope.launch {
            repository.resetAllProgress()
            _uiState.update {
                it.copy(
                    selectedPoiId = null,
                    activeMissionRun = null,
                    bannerNotification = "Progression réinitialisée"
                )
            }
        }
    }

    fun dismissBannerNotification() {
        _uiState.update { it.copy(bannerNotification = null) }
    }
}

class LeonidaViewModelFactory(
    private val repository: ProgressRepository
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(LeonidaViewModel::class.java)) {
            return LeonidaViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
}
