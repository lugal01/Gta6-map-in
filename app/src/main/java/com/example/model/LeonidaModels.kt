package com.example.model

enum class LeonidaDistrict(
    val displayName: String,
    val subtitle: String,
    val mapX: Float,
    val mapY: Float
) {
    PORT_GELLHORN(
        displayName = "Port Gellhorn",
        subtitle = "Docks industriels & motels",
        mapX = 0.23f,
        mapY = 0.11f
    ),
    DOWNTOWN_VICE(
        displayName = "Downtown Vice",
        subtitle = "Gratte-ciel & échangeurs",
        mapX = 0.66f,
        mapY = 0.34f
    ),
    VICE_BEACH(
        displayName = "Vice Beach",
        subtitle = "Côte néon & île barrière",
        mapX = 0.84f,
        mapY = 0.56f
    ),
    AMBROSIA(
        displayName = "Ambrosia",
        subtitle = "Axes routiers & entrepôts",
        mapX = 0.44f,
        mapY = 0.38f
    ),
    GRASSRIVERS(
        displayName = "Grassrivers",
        subtitle = "Marécages & mangroves",
        mapX = 0.24f,
        mapY = 0.64f
    ),
    LEONIDA_KEYS(
        displayName = "Leonida Keys",
        subtitle = "Archipel tropical & récifs",
        mapX = 0.50f,
        mapY = 0.88f
    )
}

enum class PoiFilter(val label: String) {
    ALL("Tous"),
    VEHICLES("Véhicules"),
    MISSIONS("Missions"),
    REMAINING("À faire")
}

enum class VehicleCategory(val label: String) {
    SUPERCAR("Supercar"),
    MUSCLE("Sportive"),
    BOAT("Nautique"),
    AIRCRAFT("Aérien"),
    OFFROAD("Tout-terrain"),
    SPECIAL("Spécial")
}

enum class Rarity(val label: String) {
    RARE("Rare"),
    EPIC("Épique"),
    LEGENDARY("Légendaire")
}

enum class MissionCategory(val label: String) {
    HEIST("Braquage"),
    STREET_RACE("Course clandestine"),
    INVESTIGATION("Enquête"),
    SMUGGLING("Contrebande"),
    RESCUE("Exfiltration"),
    SABOTAGE("Sabotage")
}

enum class MissionChallengeType {
    NONE,
    SIGNAL_TUNER,
    STEALTH_PULSE,
    CODE_MATRIX
}

data class HiddenVehiclePoi(
    val id: String,
    val name: String,
    val manufacturer: String,
    val district: LeonidaDistrict,
    val mapX: Float,
    val mapY: Float,
    val gpsLabel: String,
    val category: VehicleCategory,
    val rarity: Rarity,
    val spawnWindow: String,
    val estimatedValue: Int,
    val description: String,
    val accessHint: String,
    val secretIntel: String,
    val speedStat: Int,
    val accelStat: Int,
    val handlingStat: Int,
    val linkedMissionId: String? = null
)

data class MissionChoice(
    val id: String,
    val label: String,
    val approachTag: String,
    val riskLabel: String,
    val outcomeText: String,
    val heatDelta: Int,
    val stealthDelta: Int,
    val bonusCash: Int
)

data class MissionStage(
    val stageNumber: Int,
    val title: String,
    val locationHint: String,
    val briefing: String,
    val challengeType: MissionChallengeType = MissionChallengeType.NONE,
    val challengePrompt: String = "",
    val challengeTargetValue: Int = 50,
    val choices: List<MissionChoice>
)

data class SideMissionPoi(
    val id: String,
    val title: String,
    val codename: String,
    val contactName: String,
    val district: LeonidaDistrict,
    val mapX: Float,
    val mapY: Float,
    val gpsLabel: String,
    val category: MissionCategory,
    val difficulty: Int,
    val baseRewardCash: Int,
    val reputationReward: Int,
    val summary: String,
    val triggerCondition: String,
    val linkedVehicleId: String? = null,
    val stages: List<MissionStage>
)

sealed interface MapPoi {
    val id: String
    val title: String
    val district: LeonidaDistrict
    val mapX: Float
    val mapY: Float
    val gpsLabel: String

    data class VehiclePin(val vehicle: HiddenVehiclePoi) : MapPoi {
        override val id: String = vehicle.id
        override val title: String = vehicle.name
        override val district: LeonidaDistrict = vehicle.district
        override val mapX: Float = vehicle.mapX
        override val mapY: Float = vehicle.mapY
        override val gpsLabel: String = vehicle.gpsLabel
    }

    data class MissionPin(val mission: SideMissionPoi) : MapPoi {
        override val id: String = mission.id
        override val title: String = mission.title
        override val district: LeonidaDistrict = mission.district
        override val mapX: Float = mission.mapX
        override val mapY: Float = mission.mapY
        override val gpsLabel: String = mission.gpsLabel
    }
}

data class ExplorerProgress(
    val discoveredVehicleIds: Set<String> = emptySet(),
    val completedMissionIds: Set<String> = emptySet(),
    val unlockedVehicleIntelIds: Set<String> = emptySet(),
    val activeWaypointId: String? = null,
    val totalCashEarned: Int = 0,
    val totalReputation: Int = 0,
    val showDistrictLabels: Boolean = true
)

data class MissionLogEntry(
    val stageTitle: String,
    val choiceLabel: String,
    val outcome: String
)

data class ActiveMissionRun(
    val mission: SideMissionPoi,
    val currentStageIndex: Int = 0,
    val heatStars: Int = 0,
    val stealthIntegrity: Int = 100,
    val accumulatedBonusCash: Int = 0,
    val challengeSolvedForCurrentStage: Boolean = false,
    val lastOutcome: String? = null,
    val log: List<MissionLogEntry> = emptyList(),
    val isFinished: Boolean = false,
    val isSuccess: Boolean = true
) {
    val currentStage: MissionStage?
        get() = mission.stages.getOrNull(currentStageIndex)

    val requiresChallenge: Boolean
        get() = currentStage?.challengeType != MissionChallengeType.NONE && !challengeSolvedForCurrentStage

    val finalPayout: Int
        get() = if (isSuccess) mission.baseRewardCash + accumulatedBonusCash else 0
}
