package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.GpsFixed
import androidx.compose.material.icons.rounded.Key
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Navigation
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Replay
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.TipsAndUpdates
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.LeonidaCatalog
import com.example.model.ExplorerProgress
import com.example.model.HiddenVehiclePoi
import com.example.model.MapPoi
import com.example.model.SideMissionPoi
import com.example.ui.theme.LeonidaMonoMedium
import com.example.ui.theme.LeonidaMonoSmall
import com.example.ui.theme.LocalLeonidaColors

@Composable
fun PoiDetailSheet(
    poi: MapPoi,
    progress: ExplorerProgress,
    onClose: () -> Unit,
    onToggleWaypoint: (String) -> Unit,
    onToggleVehicleFound: (String) -> Unit,
    onLaunchMission: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val isWaypoint = progress.activeWaypointId == poi.id
    val scheme = MaterialTheme.colorScheme
    val semantic = LocalLeonidaColors.current

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .testTag("poi_detail_sheet"),
        shape = RoundedCornerShape(topStart = 26.dp, topEnd = 26.dp),
        color = scheme.surface,
        tonalElevation = 8.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .border(
                    width = 1.dp,
                    brush = Brush.horizontalGradient(
                        listOf(
                            scheme.secondary.copy(alpha = 0.55f),
                            scheme.primary.copy(alpha = 0.55f)
                        )
                    ),
                    shape = RoundedCornerShape(topStart = 26.dp, topEnd = 26.dp)
                )
                .padding(horizontal = 20.dp, vertical = 14.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Drag handle indicator
            Box(
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .width(42.dp)
                    .height(4.dp)
                    .clip(CircleShape)
                    .background(scheme.outline.copy(alpha = 0.65f))
            )

            when (poi) {
                is MapPoi.VehiclePin -> {
                    VehicleDetailContent(
                        vehicle = poi.vehicle,
                        isFound = progress.discoveredVehicleIds.contains(poi.vehicle.id),
                        hasIntel = progress.unlockedVehicleIntelIds.contains(poi.vehicle.id),
                        isWaypoint = isWaypoint,
                        onClose = onClose,
                        onToggleFound = { onToggleVehicleFound(poi.vehicle.id) },
                        onToggleWaypoint = { onToggleWaypoint(poi.vehicle.id) },
                        onLaunchLinkedMission = { missionId -> onLaunchMission(missionId) }
                    )
                }

                is MapPoi.MissionPin -> {
                    MissionDetailContent(
                        mission = poi.mission,
                        isCompleted = progress.completedMissionIds.contains(poi.mission.id),
                        isWaypoint = isWaypoint,
                        onClose = onClose,
                        onToggleWaypoint = { onToggleWaypoint(poi.mission.id) },
                        onLaunchMission = { onLaunchMission(poi.mission.id) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(6.dp))
        }
    }
}

@Composable
private fun VehicleDetailContent(
    vehicle: HiddenVehiclePoi,
    isFound: Boolean,
    hasIntel: Boolean,
    isWaypoint: Boolean,
    onClose: () -> Unit,
    onToggleFound: () -> Unit,
    onToggleWaypoint: () -> Unit,
    onLaunchLinkedMission: (String) -> Unit
) {
    val scheme = MaterialTheme.colorScheme
    val semantic = LocalLeonidaColors.current
    val rarityAccent = rarityColor(vehicle.rarity)

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Top
    ) {
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                TacticalPillBadge(
                    text = vehicle.rarity.label.uppercase(),
                    accentColor = rarityAccent
                )
                TacticalPillBadge(
                    text = vehicle.category.label,
                    accentColor = scheme.secondary,
                    icon = vehicleCategoryIcon(vehicle.category)
                )
                if (isFound) {
                    TacticalPillBadge(
                        text = stringResource(R.string.action_found_badge),
                        accentColor = semantic.success,
                        icon = Icons.Rounded.CheckCircle
                    )
                }
            }
            Text(
                text = vehicle.name,
                style = MaterialTheme.typography.headlineSmall,
                color = scheme.onSurface
            )
            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = vehicle.district.displayName,
                    style = MaterialTheme.typography.labelLarge,
                    color = scheme.primary
                )
                Text(
                    text = vehicle.gpsLabel,
                    style = LeonidaMonoSmall,
                    color = scheme.onSurfaceVariant
                )
            }
        }
        IconButton(
            onClick = onClose,
            modifier = Modifier.testTag("close_poi_sheet_button")
        ) {
            Icon(
                imageVector = Icons.Rounded.Close,
                contentDescription = stringResource(R.string.cd_close_sheet),
                tint = scheme.onSurfaceVariant
            )
        }
    }

    Text(
        text = vehicle.description,
        style = MaterialTheme.typography.bodyMedium,
        color = scheme.onSurface.copy(alpha = 0.9f)
    )

    // Key specs strip
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(scheme.surfaceContainer)
            .border(1.dp, scheme.outlineVariant, RoundedCornerShape(14.dp))
            .padding(12.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.Schedule,
                    contentDescription = null,
                    tint = scheme.secondary,
                    modifier = Modifier.size(14.dp)
                )
                Text(
                    text = "FENÊTRE D'APPARITION",
                    style = MaterialTheme.typography.labelSmall,
                    color = scheme.onSurfaceVariant
                )
            }
            Text(
                text = vehicle.spawnWindow,
                style = MaterialTheme.typography.titleSmall,
                color = scheme.onSurface
            )
        }
        Column(
            horizontalAlignment = Alignment.End,
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(
                text = "VALEUR ESTIMÉE",
                style = MaterialTheme.typography.labelSmall,
                color = scheme.onSurfaceVariant
            )
            Text(
                text = formatCash(vehicle.estimatedValue),
                style = LeonidaMonoMedium,
                color = scheme.tertiary
            )
        }
    }

    // Performance bars
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(scheme.surfaceContainer)
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        VehicleStatBar("Vitesse de pointe", vehicle.speedStat, scheme.primary)
        VehicleStatBar("Accélération", vehicle.accelStat, scheme.secondary)
        VehicleStatBar("Maniabilité", vehicle.handlingStat, scheme.tertiary)
    }

    // Access hint card
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(scheme.secondaryContainer.copy(alpha = 0.45f))
            .border(1.dp, scheme.secondary.copy(alpha = 0.35f), RoundedCornerShape(14.dp))
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(5.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Icon(
                imageVector = Icons.Rounded.TipsAndUpdates,
                contentDescription = null,
                tint = scheme.secondary,
                modifier = Modifier.size(16.dp)
            )
            Text(
                text = "INDICE D'ACCÈS SUR PLACE",
                style = MaterialTheme.typography.labelMedium,
                color = scheme.secondary
            )
        }
        Text(
            text = vehicle.accessHint,
            style = MaterialTheme.typography.bodyMedium,
            color = scheme.onSurface
        )
    }

    // Secret intel linked to side mission
    val linkedMission = vehicle.linkedMissionId?.let { LeonidaCatalog.findMission(it) }
    if (linkedMission != null) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(14.dp))
                .background(
                    if (hasIntel) semantic.successContainer.copy(alpha = 0.55f)
                    else scheme.surfaceContainerHigh
                )
                .border(
                    1.dp,
                    if (hasIntel) semantic.success.copy(alpha = 0.5f) else scheme.outline,
                    RoundedCornerShape(14.dp)
                )
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(
                    imageVector = if (hasIntel) Icons.Rounded.Key else Icons.Rounded.Lock,
                    contentDescription = null,
                    tint = if (hasIntel) semantic.success else scheme.tertiary,
                    modifier = Modifier.size(16.dp)
                )
                Text(
                    text = if (hasIntel) "RENSEIGNEMENT DÉBLOQUÉ" else "RENSEIGNEMENT VERROUILLÉ",
                    style = MaterialTheme.typography.labelMedium,
                    color = if (hasIntel) semantic.success else scheme.tertiary
                )
            }
            if (hasIntel) {
                Text(
                    text = vehicle.secretIntel,
                    style = MaterialTheme.typography.bodyMedium,
                    color = scheme.onSurface
                )
            } else {
                Text(
                    text = "Terminez la mission « ${linkedMission.title} » pour révéler l'astuce secrète sans alarme.",
                    style = MaterialTheme.typography.bodySmall,
                    color = scheme.onSurfaceVariant
                )
                OutlinedButton(
                    onClick = { onLaunchLinkedMission(linkedMission.id) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 48.dp)
                        .testTag("launch_linked_mission_button"),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.PlayArrow,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(Modifier.width(6.dp))
                    Text("Jouer « ${linkedMission.title} »")
                }
            }
        }
    }

    HorizontalDivider(color = scheme.outlineVariant)

    // Action row
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        OutlinedButton(
            onClick = onToggleWaypoint,
            modifier = Modifier
                .weight(1f)
                .heightIn(min = 48.dp)
                .testTag("toggle_waypoint_button"),
            shape = RoundedCornerShape(14.dp)
        ) {
            Icon(
                imageVector = if (isWaypoint) Icons.Rounded.GpsFixed else Icons.Rounded.Navigation,
                contentDescription = null,
                tint = scheme.secondary,
                modifier = Modifier.size(18.dp)
            )
            Spacer(Modifier.width(6.dp))
            Text(
                text = if (isWaypoint) stringResource(R.string.action_clear_waypoint) else stringResource(R.string.action_set_waypoint),
                color = scheme.onSurface
            )
        }

        Button(
            onClick = onToggleFound,
            modifier = Modifier
                .weight(1f)
                .heightIn(min = 48.dp)
                .testTag("toggle_vehicle_found_button"),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = if (isFound) semantic.successContainer else scheme.secondary,
                contentColor = if (isFound) semantic.success else scheme.onSecondary
            )
        ) {
            Icon(
                imageVector = Icons.Rounded.CheckCircle,
                contentDescription = null,
                modifier = Modifier.size(18.dp)
            )
            Spacer(Modifier.width(6.dp))
            Text(
                text = if (isFound) "Dans le garage" else stringResource(R.string.action_mark_found),
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
private fun MissionDetailContent(
    mission: SideMissionPoi,
    isCompleted: Boolean,
    isWaypoint: Boolean,
    onClose: () -> Unit,
    onToggleWaypoint: () -> Unit,
    onLaunchMission: () -> Unit
) {
    val scheme = MaterialTheme.colorScheme
    val semantic = LocalLeonidaColors.current

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Top
    ) {
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                TacticalPillBadge(
                    text = mission.codename,
                    accentColor = scheme.primary
                )
                TacticalPillBadge(
                    text = mission.category.label,
                    accentColor = scheme.tertiary,
                    icon = missionCategoryIcon(mission.category)
                )
                if (isCompleted) {
                    TacticalPillBadge(
                        text = "Terminée",
                        accentColor = semantic.success,
                        icon = Icons.Rounded.CheckCircle
                    )
                }
            }
            Text(
                text = mission.title,
                style = MaterialTheme.typography.headlineSmall,
                color = scheme.onSurface
            )
            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = mission.district.displayName,
                    style = MaterialTheme.typography.labelLarge,
                    color = scheme.secondary
                )
                Text(
                    text = mission.gpsLabel,
                    style = LeonidaMonoSmall,
                    color = scheme.onSurfaceVariant
                )
            }
        }
        IconButton(
            onClick = onClose,
            modifier = Modifier.testTag("close_poi_sheet_button")
        ) {
            Icon(
                imageVector = Icons.Rounded.Close,
                contentDescription = stringResource(R.string.cd_close_sheet),
                tint = scheme.onSurfaceVariant
            )
        }
    }

    Text(
        text = mission.summary,
        style = MaterialTheme.typography.bodyMedium,
        color = scheme.onSurface.copy(alpha = 0.92f)
    )

    // Contact, Difficulty & Rewards box
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(scheme.surfaceContainer)
            .border(1.dp, scheme.outlineVariant, RoundedCornerShape(14.dp))
            .padding(12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(
                text = "CONTACT : ${mission.contactName.uppercase()}",
                style = MaterialTheme.typography.labelSmall,
                color = scheme.onSurfaceVariant
            )
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = "Difficulté",
                    style = MaterialTheme.typography.labelMedium,
                    color = scheme.onSurface
                )
                DifficultyStarsRow(difficulty = mission.difficulty)
            }
        }
        Column(
            horizontalAlignment = Alignment.End,
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(
                text = formatCash(mission.baseRewardCash),
                style = LeonidaMonoMedium,
                color = semantic.success
            )
            Text(
                text = "+${mission.reputationReward} REP",
                style = LeonidaMonoSmall,
                color = scheme.tertiary
            )
        }
    }

    // Trigger & Stages preview
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(scheme.primaryContainer.copy(alpha = 0.35f))
            .border(1.dp, scheme.primary.copy(alpha = 0.35f), RoundedCornerShape(14.dp))
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "DÉCLENCHEMENT SUR LA CARTE",
            style = MaterialTheme.typography.labelSmall,
            color = scheme.primary
        )
        Text(
            text = mission.triggerCondition,
            style = MaterialTheme.typography.bodyMedium,
            color = scheme.onSurface
        )
        HorizontalDivider(color = scheme.primary.copy(alpha = 0.2f))
        Text(
            text = "ÉTAPES INTERACTIVES (${mission.stages.size})",
            style = MaterialTheme.typography.labelSmall,
            color = scheme.onSurfaceVariant
        )
        mission.stages.forEach { stage ->
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(20.dp)
                        .clip(CircleShape)
                        .background(scheme.primary.copy(alpha = 0.22f)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "${stage.stageNumber}",
                        style = LeonidaMonoSmall,
                        color = scheme.primary
                    )
                }
                Text(
                    text = stage.title,
                    style = MaterialTheme.typography.bodySmall,
                    color = scheme.onSurface
                )
            }
        }
    }

    val linkedVehicle = mission.linkedVehicleId?.let { LeonidaCatalog.findVehicle(it) }
    if (linkedVehicle != null) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .background(scheme.surfaceContainerHigh)
                .padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(
                imageVector = Icons.Rounded.Key,
                contentDescription = null,
                tint = scheme.tertiary,
                modifier = Modifier.size(18.dp)
            )
            Text(
                text = "Débloque un indice secret pour : ${linkedVehicle.name}",
                style = MaterialTheme.typography.bodySmall,
                color = scheme.onSurface
            )
        }
    }

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        OutlinedButton(
            onClick = onToggleWaypoint,
            modifier = Modifier
                .weight(0.9f)
                .heightIn(min = 48.dp)
                .testTag("toggle_waypoint_button"),
            shape = RoundedCornerShape(14.dp)
        ) {
            Icon(
                imageVector = if (isWaypoint) Icons.Rounded.GpsFixed else Icons.Rounded.Navigation,
                contentDescription = null,
                tint = scheme.secondary,
                modifier = Modifier.size(18.dp)
            )
            Spacer(Modifier.width(6.dp))
            Text(
                text = if (isWaypoint) "Retirer GPS" else "Repère GPS",
                color = scheme.onSurface
            )
        }

        Button(
            onClick = onLaunchMission,
            modifier = Modifier
                .weight(1.2f)
                .heightIn(min = 48.dp)
                .testTag("launch_mission_button"),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = scheme.primary,
                contentColor = scheme.onPrimary
            )
        ) {
            Icon(
                imageVector = if (isCompleted) Icons.Rounded.Replay else Icons.Rounded.PlayArrow,
                contentDescription = null,
                modifier = Modifier.size(19.dp)
            )
            Spacer(Modifier.width(6.dp))
            Text(
                text = if (isCompleted) stringResource(R.string.action_replay_mission) else stringResource(R.string.action_launch_mission),
                fontWeight = FontWeight.Bold
            )
        }
    }
}
