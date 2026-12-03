package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.ExplorerProgress
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.leonidaDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "leonida_map_progress"
)

class ProgressRepository(private val context: Context) {

    private object Keys {
        val DISCOVERED_VEHICLES = stringSetPreferencesKey("discovered_vehicles")
        val COMPLETED_MISSIONS = stringSetPreferencesKey("completed_missions")
        val UNLOCKED_INTEL = stringSetPreferencesKey("unlocked_intel")
        val ACTIVE_WAYPOINT = stringPreferencesKey("active_waypoint")
        val TOTAL_CASH = intPreferencesKey("total_cash")
        val TOTAL_REPUTATION = intPreferencesKey("total_reputation")
        val SHOW_DISTRICT_LABELS = booleanPreferencesKey("show_district_labels")
    }

    val progressFlow: Flow<ExplorerProgress> = context.leonidaDataStore.data.map { prefs ->
        ExplorerProgress(
            discoveredVehicleIds = prefs[Keys.DISCOVERED_VEHICLES] ?: emptySet(),
            completedMissionIds = prefs[Keys.COMPLETED_MISSIONS] ?: emptySet(),
            unlockedVehicleIntelIds = prefs[Keys.UNLOCKED_INTEL] ?: emptySet(),
            activeWaypointId = prefs[Keys.ACTIVE_WAYPOINT]?.takeIf { it.isNotBlank() },
            totalCashEarned = prefs[Keys.TOTAL_CASH] ?: 0,
            totalReputation = prefs[Keys.TOTAL_REPUTATION] ?: 0,
            showDistrictLabels = prefs[Keys.SHOW_DISTRICT_LABELS] ?: true
        )
    }

    suspend fun toggleVehicleDiscovered(vehicleId: String) {
        context.leonidaDataStore.edit { prefs ->
            val current = prefs[Keys.DISCOVERED_VEHICLES]?.toMutableSet() ?: mutableSetOf()
            val rep = prefs[Keys.TOTAL_REPUTATION] ?: 0
            if (current.contains(vehicleId)) {
                current.remove(vehicleId)
                prefs[Keys.TOTAL_REPUTATION] = (rep - 150).coerceAtLeast(0)
            } else {
                current.add(vehicleId)
                prefs[Keys.TOTAL_REPUTATION] = rep + 150
            }
            prefs[Keys.DISCOVERED_VEHICLES] = current
        }
    }

    suspend fun recordMissionCompleted(
        missionId: String,
        cashEarned: Int,
        reputationEarned: Int,
        unlockedVehicleId: String?
    ) {
        context.leonidaDataStore.edit { prefs ->
            val completed = prefs[Keys.COMPLETED_MISSIONS]?.toMutableSet() ?: mutableSetOf()
            val isFirstCompletion = !completed.contains(missionId)
            completed.add(missionId)
            prefs[Keys.COMPLETED_MISSIONS] = completed

            if (isFirstCompletion) {
                prefs[Keys.TOTAL_CASH] = (prefs[Keys.TOTAL_CASH] ?: 0) + cashEarned
                prefs[Keys.TOTAL_REPUTATION] = (prefs[Keys.TOTAL_REPUTATION] ?: 0) + reputationEarned
            } else {
                // Replay awards a 25% tactical bonus
                prefs[Keys.TOTAL_CASH] = (prefs[Keys.TOTAL_CASH] ?: 0) + (cashEarned / 4)
            }

            if (unlockedVehicleId != null) {
                val intel = prefs[Keys.UNLOCKED_INTEL]?.toMutableSet() ?: mutableSetOf()
                intel.add(unlockedVehicleId)
                prefs[Keys.UNLOCKED_INTEL] = intel
            }
        }
    }

    suspend fun setWaypoint(poiId: String?) {
        context.leonidaDataStore.edit { prefs ->
            if (poiId.isNullOrBlank()) {
                prefs.remove(Keys.ACTIVE_WAYPOINT)
            } else {
                prefs[Keys.ACTIVE_WAYPOINT] = poiId
            }
        }
    }

    suspend fun toggleDistrictLabels() {
        context.leonidaDataStore.edit { prefs ->
            val current = prefs[Keys.SHOW_DISTRICT_LABELS] ?: true
            prefs[Keys.SHOW_DISTRICT_LABELS] = !current
        }
    }

    suspend fun resetAllProgress() {
        context.leonidaDataStore.edit { prefs ->
            prefs.clear()
        }
    }
}
