package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.DeleteSweep
import androidx.compose.material.icons.rounded.Flag
import androidx.compose.material.icons.rounded.Key
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Replay
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.LeonidaCatalog
import com.example.model.ExplorerProgress
import com.example.model.SideMissionPoi
import com.example.ui.components.DifficultyStarsRow
import com.example.ui.components.TacticalPillBadge
import com.example.ui.components.formatCash
import com.example.ui.components.missionCategoryIcon
import com.example.ui.theme.LeonidaMonoMedium
import com.example.ui.theme.LeonidaMonoSmall
import com.example.ui.theme.LocalLeonidaColors

private enum class MissionStatusFilter(val label: String) {
    ALL("Toutes"),
    AVAILABLE("À jouer"),
    COMPLETED("Terminées")
}

@Composable
fun MissionsJournalScreen(
    searchQuery: String,
    progress: ExplorerProgress,
    onSearchChange: (String) -> Unit,
    onLocateOnMap: (String) -> Unit,
    onLaunchMission: (String) -> Unit,
    onResetProgress: () -> Unit,
    modifier: Modifier = Modifier
) {
    val scheme = MaterialTheme.colorScheme
    val semantic = LocalLeonidaColors.current
    var statusFilter by remember { mutableStateOf(MissionStatusFilter.ALL) }
    var showResetDialog by remember { mutableStateOf(false) }

    val missions = remember(searchQuery, statusFilter, progress.completedMissionIds) {
        val q = searchQuery.trim().lowercase()
        LeonidaCatalog.sideMissions.filter { m ->
            val completed = progress.completedMissionIds.contains(m.id)
            val matchesStatus = when (statusFilter) {
                MissionStatusFilter.ALL -> true
                MissionStatusFilter.AVAILABLE -> !completed
                MissionStatusFilter.COMPLETED -> completed
            }
            val matchesQuery = q.isEmpty() ||
                m.title.lowercase().contains(q) ||
                m.district.displayName.lowercase().contains(q) ||
                m.category.label.lowercase().contains(q) ||
                m.contactName.lowercase().contains(q)
            matchesStatus && matchesQuery
        }
    }

    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            containerColor = scheme.surfaceContainerHigh,
            title = { Text(stringResource(R.string.reset_dialog_title)) },
            text = { Text(stringResource(R.string.reset_dialog_message)) },
            confirmButton = {
                TextButton(
                    onClick = {
                        showResetDialog = false
                        onResetProgress()
                    },
                    modifier = Modifier.testTag("confirm_reset_button")
                ) {
                    Text(
                        text = stringResource(R.string.reset_dialog_confirm),
                        color = scheme.error,
                        fontWeight = FontWeight.Bold
                    )
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetDialog = false }) {
                    Text(stringResource(R.string.reset_dialog_cancel))
                }
            }
        )
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(scheme.background),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp)
                .testTag("missions_journal_list"),
            contentPadding = PaddingValues(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Hero Banner + Agent Profile Dashboard
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(230.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.img_side_missions_banner_1796332825210),
                        contentDescription = "Marina nocturne des missions secondaires de Vice City",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(
                                        scheme.background.copy(alpha = 0.50f),
                                        scheme.background.copy(alpha = 0.30f),
                                        scheme.background
                                    )
                                )
                            )
                    )

                    IconButton(
                        onClick = { showResetDialog = true },
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .statusBarsPadding()
                            .padding(12.dp)
                            .size(48.dp)
                            .clip(CircleShape)
                            .background(scheme.background.copy(alpha = 0.72f))
                            .testTag("reset_progress_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.DeleteSweep,
                            contentDescription = stringResource(R.string.cd_reset_progress),
                            tint = scheme.onSurfaceVariant
                        )
                    }

                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(horizontal = 18.dp, vertical = 14.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        TacticalPillBadge(
                            text = LeonidaCatalog.rankForReputation(progress.totalReputation).uppercase(),
                            accentColor = scheme.primary,
                            icon = Icons.Rounded.Flag
                        )
                        Text(
                            text = "MISSIONS SECONDAIRES INTERACTIVES",
                            style = MaterialTheme.typography.headlineMedium,
                            color = scheme.onBackground
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            StatMiniCard(
                                label = "CASH",
                                value = formatCash(progress.totalCashEarned),
                                accent = semantic.success,
                                modifier = Modifier.weight(1f)
                            )
                            StatMiniCard(
                                label = "MISSIONS",
                                value = "${progress.completedMissionIds.size}/${LeonidaCatalog.sideMissions.size}",
                                accent = scheme.primary,
                                modifier = Modifier.weight(0.8f)
                            )
                            StatMiniCard(
                                label = "REP",
                                value = "${progress.totalReputation}",
                                accent = scheme.tertiary,
                                modifier = Modifier.weight(0.7f)
                            )
                        }
                    }
                }
            }

            // Search + Status Filters
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = onSearchChange,
                        placeholder = {
                            Text(
                                text = stringResource(R.string.search_missions_placeholder),
                                style = MaterialTheme.typography.bodyMedium
                            )
                        },
                        singleLine = true,
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Rounded.Search,
                                contentDescription = null,
                                tint = scheme.primary
                            )
                        },
                        trailingIcon = {
                            if (searchQuery.isNotEmpty()) {
                                IconButton(onClick = { onSearchChange("") }) {
                                    Icon(
                                        imageVector = Icons.Rounded.Close,
                                        contentDescription = "Effacer",
                                        tint = scheme.onSurfaceVariant
                                    )
                                }
                            }
                        },
                        shape = RoundedCornerShape(14.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = scheme.surfaceContainer,
                            unfocusedContainerColor = scheme.surfaceContainer,
                            focusedBorderColor = scheme.primary,
                            unfocusedBorderColor = scheme.outlineVariant
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("missions_search_input")
                    )

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        MissionStatusFilter.entries.forEach { filter ->
                            val selected = statusFilter == filter
                            FilterChip(
                                selected = selected,
                                onClick = { statusFilter = filter },
                                label = { Text(filter.label) },
                                colors = FilterChipDefaults.filterChipColors(
                                    containerColor = scheme.surfaceContainer,
                                    selectedContainerColor = scheme.primary,
                                    selectedLabelColor = scheme.onPrimary
                                )
                            )
                        }
                    }
                }
            }

            if (missions.isEmpty()) {
                item {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(32.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Flag,
                            contentDescription = null,
                            tint = scheme.outline,
                            modifier = Modifier.size(44.dp)
                        )
                        Text(
                            text = "Aucune mission dans cette catégorie.",
                            style = MaterialTheme.typography.titleMedium,
                            color = scheme.onSurfaceVariant
                        )
                    }
                }
            } else {
                items(missions, key = { it.id }) { mission ->
                    MissionJournalCard(
                        mission = mission,
                        isCompleted = progress.completedMissionIds.contains(mission.id),
                        onLocateOnMap = { onLocateOnMap(mission.id) },
                        onLaunchMission = { onLaunchMission(mission.id) },
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun StatMiniCard(
    label: String,
    value: String,
    accent: androidx.compose.ui.graphics.Color,
    modifier: Modifier = Modifier
) {
    val scheme = MaterialTheme.colorScheme
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(scheme.surfaceContainer.copy(alpha = 0.9f))
            .border(1.dp, accent.copy(alpha = 0.45f), RoundedCornerShape(12.dp))
            .padding(horizontal = 10.dp, vertical = 7.dp),
        verticalArrangement = Arrangement.spacedBy(1.dp)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = scheme.onSurfaceVariant
        )
        Text(
            text = value,
            style = LeonidaMonoMedium,
            color = accent,
            maxLines = 1
        )
    }
}

@Composable
private fun MissionJournalCard(
    mission: SideMissionPoi,
    isCompleted: Boolean,
    onLocateOnMap: () -> Unit,
    onLaunchMission: () -> Unit,
    modifier: Modifier = Modifier
) {
    val scheme = MaterialTheme.colorScheme
    val semantic = LocalLeonidaColors.current
    val linkedVehicle = mission.linkedVehicleId?.let { LeonidaCatalog.findVehicle(it) }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(scheme.surfaceContainer)
            .border(
                1.dp,
                if (isCompleted) semantic.success.copy(alpha = 0.55f) else scheme.primary.copy(alpha = 0.35f),
                RoundedCornerShape(20.dp)
            )
            .padding(16.dp)
            .testTag("mission_card_${mission.id}"),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                TacticalPillBadge(
                    text = mission.codename,
                    accentColor = scheme.primary
                )
                TacticalPillBadge(
                    text = mission.category.label,
                    accentColor = scheme.tertiary,
                    icon = missionCategoryIcon(mission.category)
                )
            }
            if (isCompleted) {
                TacticalPillBadge(
                    text = "Terminée",
                    accentColor = semantic.success,
                    icon = Icons.Rounded.CheckCircle
                )
            } else {
                DifficultyStarsRow(difficulty = mission.difficulty)
            }
        }

        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text(
                text = mission.title,
                style = MaterialTheme.typography.titleLarge,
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
                    text = "Contact : ${mission.contactName}",
                    style = MaterialTheme.typography.bodySmall,
                    color = scheme.onSurfaceVariant
                )
            }
        }

        Text(
            text = mission.summary,
            style = MaterialTheme.typography.bodyMedium,
            color = scheme.onSurfaceVariant
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .background(scheme.surfaceContainerHigh)
                .padding(horizontal = 12.dp, vertical = 9.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = "${mission.stages.size} étapes interactives · Mini-défis inclus",
                    style = MaterialTheme.typography.bodySmall,
                    color = scheme.onSurface
                )
                if (linkedVehicle != null) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Key,
                            contentDescription = null,
                            tint = scheme.tertiary,
                            modifier = Modifier.size(13.dp)
                        )
                        Text(
                            text = "Indice : ${linkedVehicle.name}",
                            style = MaterialTheme.typography.labelSmall,
                            color = scheme.tertiary
                        )
                    }
                }
            }
            Column(horizontalAlignment = Alignment.End) {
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

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            OutlinedButton(
                onClick = onLocateOnMap,
                modifier = Modifier
                    .weight(0.95f)
                    .heightIn(min = 48.dp)
                    .testTag("locate_mission_${mission.id}"),
                shape = RoundedCornerShape(13.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.LocationOn,
                    contentDescription = null,
                    tint = scheme.secondary,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(Modifier.width(5.dp))
                Text(stringResource(R.string.action_locate_on_map), color = scheme.onSurface)
            }

            Button(
                onClick = onLaunchMission,
                modifier = Modifier
                    .weight(1.1f)
                    .heightIn(min = 48.dp)
                    .testTag("play_mission_${mission.id}"),
                shape = RoundedCornerShape(13.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isCompleted) scheme.surfaceContainerHighest else scheme.primary,
                    contentColor = if (isCompleted) scheme.onSurface else scheme.onPrimary
                )
            ) {
                Icon(
                    imageVector = if (isCompleted) Icons.Rounded.Replay else Icons.Rounded.PlayArrow,
                    contentDescription = null,
                    modifier = Modifier.size(19.dp)
                )
                Spacer(Modifier.width(5.dp))
                Text(
                    text = if (isCompleted) "Rejouer" else "Lancer",
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
