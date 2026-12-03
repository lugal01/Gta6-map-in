package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.ErrorOutline
import androidx.compose.material.icons.rounded.GpsFixed
import androidx.compose.material.icons.rounded.Key
import androidx.compose.material.icons.rounded.Radar
import androidx.compose.material.icons.rounded.Replay
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.Terminal
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.LeonidaCatalog
import com.example.model.ActiveMissionRun
import com.example.model.MissionChallengeType
import com.example.model.MissionChoice
import com.example.model.MissionStage
import com.example.ui.components.TacticalPillBadge
import com.example.ui.components.WantedStarsStrip
import com.example.ui.components.formatCash
import com.example.ui.theme.LeonidaMonoMedium
import com.example.ui.theme.LeonidaMonoSmall
import com.example.ui.theme.LocalLeonidaColors
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.roundToInt
import kotlin.math.sin

@Composable
fun InteractiveMissionScreen(
    run: ActiveMissionRun,
    onChallengeSolved: () -> Unit,
    onSelectChoice: (MissionChoice) -> Unit,
    onRetry: () -> Unit,
    onClose: () -> Unit,
    onLocateVehicle: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onClose)

    val scheme = MaterialTheme.colorScheme
    val semantic = LocalLeonidaColors.current

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        scheme.background,
                        scheme.surface,
                        scheme.background
                    )
                )
            )
            .statusBarsPadding()
            .navigationBarsPadding()
            .testTag("interactive_mission_screen"),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 640.dp)
        ) {
            // Top Mission Terminal Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    IconButton(
                        onClick = onClose,
                        modifier = Modifier
                            .size(48.dp)
                            .clip(CircleShape)
                            .background(scheme.surfaceContainer)
                            .testTag("mission_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = stringResource(R.string.cd_back),
                            tint = scheme.onSurface
                        )
                    }
                    Column {
                        Text(
                            text = "${run.mission.codename} · ${run.mission.district.displayName.uppercase()}",
                            style = LeonidaMonoSmall,
                            color = scheme.primary
                        )
                        Text(
                            text = run.mission.title,
                            style = MaterialTheme.typography.titleLarge,
                            color = scheme.onBackground
                        )
                    }
                }
                WantedStarsStrip(heatStars = run.heatStars)
            }

            // Telemetry bar: Stage progress + Stealth integrity + Bonus cash
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                val stageCount = run.mission.stages.size.coerceAtLeast(1)
                val progressFraction = if (run.isFinished && run.isSuccess) {
                    1f
                } else {
                    (run.currentStageIndex.toFloat() / stageCount).coerceIn(0.08f, 1f)
                }

                LinearProgressIndicator(
                    progress = { progressFraction },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .clip(CircleShape),
                    color = if (run.isFinished && !run.isSuccess) scheme.error else scheme.primary,
                    trackColor = scheme.surfaceContainerHigh
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Shield,
                            contentDescription = null,
                            tint = if (run.stealthIntegrity > 40) scheme.secondary else scheme.error,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = "COUVERTURE : ${run.stealthIntegrity}%",
                            style = LeonidaMonoSmall,
                            color = if (run.stealthIntegrity > 40) scheme.secondary else scheme.error
                        )
                    }
                    Text(
                        text = "BONUS : +${formatCash(run.accumulatedBonusCash)}",
                        style = LeonidaMonoSmall,
                        color = semantic.success
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Main Scrollable Mission Stage / Debrief Body
            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                if (run.isFinished) {
                    MissionDebriefContent(
                        run = run,
                        onRetry = onRetry,
                        onClose = onClose,
                        onLocateVehicle = onLocateVehicle
                    )
                } else {
                    val stage = run.currentStage
                    if (stage != null) {
                        if (run.lastOutcome != null) {
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = scheme.secondaryContainer.copy(alpha = 0.5f),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .border(1.dp, scheme.secondary.copy(alpha = 0.4f), RoundedCornerShape(14.dp))
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                                    verticalAlignment = Alignment.Top
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Terminal,
                                        contentDescription = null,
                                        tint = scheme.secondary,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                        Text(
                                            text = "RAPPORT D'ÉTAPE PRÉCÉDENTE",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = scheme.secondary
                                        )
                                        Text(
                                            text = run.lastOutcome,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = scheme.onSurface
                                        )
                                    }
                                }
                            }
                        }

                        ActiveStageContent(
                            stage = stage,
                            totalStages = run.mission.stages.size,
                            challengeSolved = !run.requiresChallenge,
                            onChallengeSolved = onChallengeSolved,
                            onSelectChoice = onSelectChoice
                        )
                    }
                }
                Spacer(modifier = Modifier.height(18.dp))
            }
        }
    }
}

@Composable
private fun ActiveStageContent(
    stage: MissionStage,
    totalStages: Int,
    challengeSolved: Boolean,
    onChallengeSolved: () -> Unit,
    onSelectChoice: (MissionChoice) -> Unit
) {
    val scheme = MaterialTheme.colorScheme
    val semantic = LocalLeonidaColors.current

    // Stage briefing card
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(scheme.surfaceContainer)
            .border(1.dp, scheme.outlineVariant, RoundedCornerShape(20.dp))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            TacticalPillBadge(
                text = "ÉTAPE ${stage.stageNumber}/$totalStages",
                accentColor = scheme.primary
            )
            Text(
                text = stage.locationHint,
                style = LeonidaMonoSmall,
                color = scheme.onSurfaceVariant
            )
        }
        Text(
            text = stage.title,
            style = MaterialTheme.typography.headlineSmall,
            color = scheme.onSurface
        )
        Text(
            text = stage.briefing,
            style = MaterialTheme.typography.bodyLarge,
            color = scheme.onSurface.copy(alpha = 0.9f)
        )
    }

    // Optional interactive mini-challenge for this stage
    if (stage.challengeType != MissionChallengeType.NONE) {
        when (stage.challengeType) {
            MissionChallengeType.SIGNAL_TUNER -> {
                SignalTunerMiniGame(
                    prompt = stage.challengePrompt,
                    targetFreq = stage.challengeTargetValue,
                    isSolved = challengeSolved,
                    onSolved = onChallengeSolved
                )
            }

            MissionChallengeType.STEALTH_PULSE -> {
                StealthPulseMiniGame(
                    prompt = stage.challengePrompt,
                    isSolved = challengeSolved,
                    onSolved = onChallengeSolved
                )
            }

            MissionChallengeType.CODE_MATRIX -> {
                CodeMatrixMiniGame(
                    prompt = stage.challengePrompt,
                    targetSum = stage.challengeTargetValue,
                    isSolved = challengeSolved,
                    onSolved = onChallengeSolved
                )
            }

            MissionChallengeType.NONE -> Unit
        }
    }

    // Choices section (locked until mini-challenge is solved if stage has one)
    AnimatedVisibility(visible = challengeSolved) {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(
                text = "DÉCISION TACTIQUE",
                style = MaterialTheme.typography.labelLarge,
                color = scheme.secondary
            )
            stage.choices.forEach { choice ->
                Surface(
                    onClick = { onSelectChoice(choice) },
                    shape = RoundedCornerShape(18.dp),
                    color = scheme.surfaceContainerHigh,
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, scheme.outline, RoundedCornerShape(18.dp))
                        .testTag("mission_choice_${choice.id}")
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            TacticalPillBadge(
                                text = choice.approachTag,
                                accentColor = scheme.primary
                            )
                            Text(
                                text = "+${formatCash(choice.bonusCash)}",
                                style = LeonidaMonoSmall,
                                color = semantic.success
                            )
                        }
                        Text(
                            text = choice.label,
                            style = MaterialTheme.typography.titleMedium,
                            color = scheme.onSurface
                        )
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = choice.riskLabel,
                                style = MaterialTheme.typography.bodySmall,
                                color = scheme.tertiary
                            )
                            if (choice.heatDelta > 0) {
                                Text(
                                    text = "+${choice.heatDelta}★ recherche",
                                    style = LeonidaMonoSmall,
                                    color = scheme.error
                                )
                            } else if (choice.heatDelta < 0) {
                                Text(
                                    text = "${choice.heatDelta}★ recherche",
                                    style = LeonidaMonoSmall,
                                    color = semantic.success
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SignalTunerMiniGame(
    prompt: String,
    targetFreq: Int,
    isSolved: Boolean,
    onSolved: () -> Unit
) {
    val scheme = MaterialTheme.colorScheme
    val semantic = LocalLeonidaColors.current
    var currentFreq by remember(targetFreq) { mutableFloatStateOf(28f) }
    val delta = abs(currentFreq.roundToInt() - targetFreq)
    val inLockZone = delta <= 4

    val waveAnim = rememberInfiniteTransition(label = "signal_wave")
    val phase by waveAnim.animateFloat(
        initialValue = 0f,
        targetValue = (2f * PI).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(1600, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "wave_phase"
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(scheme.surfaceContainer)
            .border(
                1.5.dp,
                if (isSolved) semantic.success else scheme.secondary.copy(alpha = 0.6f),
                RoundedCornerShape(18.dp)
            )
            .padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.Radar,
                    contentDescription = null,
                    tint = if (isSolved) semantic.success else scheme.secondary,
                    modifier = Modifier.size(18.dp)
                )
                Text(
                    text = if (isSolved) "SIGNAL VERROUILLÉ" else "SYNTONISEUR TACTIQUE",
                    style = MaterialTheme.typography.labelLarge,
                    color = if (isSolved) semantic.success else scheme.secondary
                )
            }
            Text(
                text = "${currentFreq.roundToInt()} MHz",
                style = LeonidaMonoMedium,
                color = if (inLockZone || isSolved) semantic.success else scheme.primary
            )
        }

        Text(
            text = prompt,
            style = MaterialTheme.typography.bodySmall,
            color = scheme.onSurfaceVariant
        )

        // Dual oscilloscope wave canvas
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(74.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(scheme.background)
        ) {
            val midY = size.height / 2f
            val targetPath = Path()
            val userPath = Path()
            val steps = 60
            for (i in 0..steps) {
                val x = (i / steps.toFloat()) * size.width
                val t = (i / steps.toFloat()) * 4f * PI.toFloat()
                val targetY = midY + sin(t * (targetFreq / 50f) + phase) * (size.height * 0.30f)
                val userY = midY + sin(t * (currentFreq / 50f) + phase) * (size.height * 0.30f)
                if (i == 0) {
                    targetPath.moveTo(x, targetY)
                    userPath.moveTo(x, userY)
                } else {
                    targetPath.lineTo(x, targetY)
                    userPath.lineTo(x, userY)
                }
            }
            drawPath(
                path = targetPath,
                color = scheme.primary.copy(alpha = 0.55f),
                style = Stroke(width = 3f, cap = StrokeCap.Round)
            )
            drawPath(
                path = userPath,
                color = if (inLockZone || isSolved) semantic.success else scheme.secondary,
                style = Stroke(width = 4f, cap = StrokeCap.Round)
            )
        }

        if (!isSolved) {
            Slider(
                value = currentFreq,
                onValueChange = { currentFreq = it },
                valueRange = 20f..95f,
                colors = SliderDefaults.colors(
                    thumbColor = if (inLockZone) semantic.success else scheme.secondary,
                    activeTrackColor = if (inLockZone) semantic.success else scheme.secondary
                ),
                modifier = Modifier.testTag("signal_tuner_slider")
            )
            Button(
                onClick = { if (inLockZone) onSolved() },
                enabled = inLockZone,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp)
                    .testTag("signal_tuner_confirm"),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = semantic.success,
                    contentColor = scheme.background
                )
            ) {
                Text(
                    text = if (inLockZone) "Verrouiller la fréquence (${currentFreq.roundToInt()} MHz)" else "Ajustez le curseur vers $targetFreq MHz",
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
private fun StealthPulseMiniGame(
    prompt: String,
    isSolved: Boolean,
    onSolved: () -> Unit
) {
    val scheme = MaterialTheme.colorScheme
    val semantic = LocalLeonidaColors.current
    var feedback by remember { mutableStateOf<String?>(null) }

    val pulseAnim = rememberInfiniteTransition(label = "stealth_bar")
    val cursorPos by pulseAnim.animateFloat(
        initialValue = 0.05f,
        targetValue = 0.95f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1350, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "cursor_pos"
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(scheme.surfaceContainer)
            .border(
                1.5.dp,
                if (isSolved) semantic.success else scheme.primary.copy(alpha = 0.6f),
                RoundedCornerShape(18.dp)
            )
            .padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Icon(
                imageVector = Icons.Rounded.GpsFixed,
                contentDescription = null,
                tint = if (isSolved) semantic.success else scheme.primary,
                modifier = Modifier.size(18.dp)
            )
            Text(
                text = if (isSolved) "IMPULSION SYNCHRONISÉE" else "TIMING RADAR",
                style = MaterialTheme.typography.labelLarge,
                color = if (isSolved) semantic.success else scheme.primary
            )
        }
        Text(
            text = prompt,
            style = MaterialTheme.typography.bodySmall,
            color = scheme.onSurfaceVariant
        )

        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(34.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(scheme.background)
        ) {
            // Safe green window 0.34 .. 0.66
            drawRoundRect(
                color = semantic.success.copy(alpha = 0.32f),
                topLeft = Offset(size.width * 0.34f, 4f),
                size = Size(size.width * 0.32f, size.height - 8f),
                cornerRadius = CornerRadius(8f, 8f)
            )
            val markerX = if (isSolved) size.width * 0.5f else size.width * cursorPos
            drawLine(
                color = if (isSolved) semantic.success else scheme.primary,
                start = Offset(markerX, 2f),
                end = Offset(markerX, size.height - 2f),
                strokeWidth = 10f,
                cap = StrokeCap.Round
            )
        }

        if (feedback != null && !isSolved) {
            Text(
                text = feedback!!,
                style = MaterialTheme.typography.bodySmall,
                color = scheme.tertiary
            )
        }

        if (!isSolved) {
            Button(
                onClick = {
                    if (cursorPos in 0.34f..0.66f) {
                        feedback = null
                        onSolved()
                    } else {
                        feedback = "Décalé ! Attendez que la barre rose traverse la zone verte centrale."
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp)
                    .testTag("stealth_pulse_trigger"),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = scheme.primary,
                    contentColor = scheme.onPrimary
                )
            ) {
                Text("Déclencher maintenant", fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
private fun CodeMatrixMiniGame(
    prompt: String,
    targetSum: Int,
    isSolved: Boolean,
    onSolved: () -> Unit
) {
    val scheme = MaterialTheme.colorScheme
    val semantic = LocalLeonidaColors.current
    val modules = remember { listOf(2, 3, 4, 5, 6, 8) }
    var selectedIndices by remember(targetSum) { mutableStateOf<Set<Int>>(emptySet()) }
    var errorMsg by remember(targetSum) { mutableStateOf<String?>(null) }

    val currentSum = selectedIndices.sumOf { modules[it] }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(scheme.surfaceContainer)
            .border(
                1.5.dp,
                if (isSolved) semantic.success else scheme.tertiary.copy(alpha = 0.65f),
                RoundedCornerShape(18.dp)
            )
            .padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = if (isSolved) "MATRICE DÉVERROUILLÉE" else "DÉCRYPTAGE DIGICODE",
                style = MaterialTheme.typography.labelLarge,
                color = if (isSolved) semantic.success else scheme.tertiary
            )
            Text(
                text = "SOMME : $currentSum / $targetSum (${selectedIndices.size}/3)",
                style = LeonidaMonoSmall,
                color = if (currentSum == targetSum && selectedIndices.size == 3) semantic.success else scheme.onSurface
            )
        }

        Text(
            text = prompt,
            style = MaterialTheme.typography.bodySmall,
            color = scheme.onSurfaceVariant
        )

        if (!isSolved) {
            // 2 rows of 3 tactical numeric buttons
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                modules.chunked(3).forEachIndexed { rowIndex, rowValues ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        rowValues.forEachIndexed { colIndex, value ->
                            val idx = rowIndex * 3 + colIndex
                            val selected = selectedIndices.contains(idx)
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .heightIn(min = 48.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(
                                        if (selected) scheme.tertiary else scheme.surfaceContainerHigh
                                    )
                                    .border(
                                        1.5.dp,
                                        if (selected) scheme.tertiary else scheme.outline,
                                        RoundedCornerShape(12.dp)
                                    )
                                    .clickable {
                                        errorMsg = null
                                        val next = selectedIndices.toMutableSet()
                                        if (selected) {
                                            next.remove(idx)
                                        } else if (next.size < 3) {
                                            next.add(idx)
                                        }
                                        selectedIndices = next
                                        if (next.size == 3) {
                                            val total = next.sumOf { modules[it] }
                                            if (total == targetSum) {
                                                onSolved()
                                            } else {
                                                errorMsg = "Somme = $total (cible : $targetSum). Modifiez un module !"
                                            }
                                        }
                                    }
                                    .testTag("matrix_cell_$value"),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "0$value",
                                    style = LeonidaMonoMedium,
                                    color = if (selected) scheme.onTertiary else scheme.onSurface
                                )
                            }
                        }
                    }
                }
            }
            if (errorMsg != null) {
                Text(
                    text = errorMsg!!,
                    style = MaterialTheme.typography.bodySmall,
                    color = scheme.error
                )
            }
        }
    }
}

@Composable
private fun MissionDebriefContent(
    run: ActiveMissionRun,
    onRetry: () -> Unit,
    onClose: () -> Unit,
    onLocateVehicle: (String) -> Unit
) {
    val scheme = MaterialTheme.colorScheme
    val semantic = LocalLeonidaColors.current
    val linkedVehicle = run.mission.linkedVehicleId?.let { LeonidaCatalog.findVehicle(it) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(22.dp))
            .background(
                if (run.isSuccess) semantic.successContainer.copy(alpha = 0.45f)
                else scheme.errorContainer.copy(alpha = 0.55f)
            )
            .border(
                1.5.dp,
                if (run.isSuccess) semantic.success else scheme.error,
                RoundedCornerShape(22.dp)
            )
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Icon(
            imageVector = if (run.isSuccess) Icons.Rounded.CheckCircle else Icons.Rounded.WarningAmber,
            contentDescription = null,
            tint = if (run.isSuccess) semantic.success else scheme.error,
            modifier = Modifier.size(48.dp)
        )
        Text(
            text = if (run.isSuccess) "MISSION ACCOMPLIE" else "COUVERTURE GRILLÉE",
            style = MaterialTheme.typography.headlineMedium,
            color = if (run.isSuccess) semantic.success else scheme.error
        )
        Text(
            text = if (run.isSuccess) {
                "Contrat « ${run.mission.title} » validé avec ${run.mission.contactName}."
            } else {
                "L'indice de recherche a saturé le secteur. Retentez avec une approche plus tactique."
            },
            style = MaterialTheme.typography.bodyMedium,
            color = scheme.onSurface
        )

        if (run.isSuccess) {
            HorizontalDivider(color = semantic.success.copy(alpha = 0.3f))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "GAIN TOTAL",
                        style = MaterialTheme.typography.labelSmall,
                        color = scheme.onSurfaceVariant
                    )
                    Text(
                        text = formatCash(run.finalPayout),
                        style = MaterialTheme.typography.titleLarge,
                        color = semantic.success
                    )
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "RÉPUTATION",
                        style = MaterialTheme.typography.labelSmall,
                        color = scheme.onSurfaceVariant
                    )
                    Text(
                        text = "+${run.mission.reputationReward} REP",
                        style = MaterialTheme.typography.titleLarge,
                        color = scheme.tertiary
                    )
                }
            }
        }
    }

    if (run.isSuccess && linkedVehicle != null) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(18.dp))
                .background(scheme.surfaceContainer)
                .border(1.dp, scheme.tertiary.copy(alpha = 0.6f), RoundedCornerShape(18.dp))
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.Key,
                    contentDescription = null,
                    tint = scheme.tertiary,
                    modifier = Modifier.size(20.dp)
                )
                Text(
                    text = "INDICE VÉHICULE DÉBLOQUÉ",
                    style = MaterialTheme.typography.labelLarge,
                    color = scheme.tertiary
                )
            }
            Text(
                text = linkedVehicle.name,
                style = MaterialTheme.typography.titleMedium,
                color = scheme.onSurface
            )
            Text(
                text = linkedVehicle.secretIntel,
                style = MaterialTheme.typography.bodySmall,
                color = scheme.onSurfaceVariant
            )
            OutlinedButton(
                onClick = { onLocateVehicle(linkedVehicle.id) },
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp)
                    .testTag("debrief_locate_vehicle_button"),
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.GpsFixed,
                    contentDescription = null,
                    tint = scheme.secondary,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(Modifier.width(6.dp))
                Text("Localiser sur la carte", color = scheme.secondary)
            }
        }
    }

    // Operation Log Summary
    if (run.log.isNotEmpty()) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(18.dp))
                .background(scheme.surfaceContainer)
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = "JOURNAL D'OPÉRATION",
                style = MaterialTheme.typography.labelLarge,
                color = scheme.onSurfaceVariant
            )
            run.log.forEach { entry ->
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = entry.stageTitle,
                        style = MaterialTheme.typography.titleSmall,
                        color = scheme.primary
                    )
                    Text(
                        text = "→ ${entry.choiceLabel}",
                        style = MaterialTheme.typography.bodySmall,
                        color = scheme.onSurface
                    )
                    Text(
                        text = entry.outcome,
                        style = MaterialTheme.typography.bodySmall,
                        color = scheme.onSurfaceVariant
                    )
                }
            }
        }
    }

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        OutlinedButton(
            onClick = onRetry,
            modifier = Modifier
                .weight(1f)
                .heightIn(min = 48.dp)
                .testTag("mission_retry_button"),
            shape = RoundedCornerShape(14.dp)
        ) {
            Icon(
                imageVector = Icons.Rounded.Replay,
                contentDescription = null,
                modifier = Modifier.size(18.dp)
            )
            Spacer(Modifier.width(6.dp))
            Text("Rejouer")
        }

        Button(
            onClick = onClose,
            modifier = Modifier
                .weight(1f)
                .heightIn(min = 48.dp)
                .testTag("mission_finish_button"),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = if (run.isSuccess) scheme.primary else scheme.secondary,
                contentColor = scheme.onPrimary
            )
        ) {
            Icon(
                imageVector = if (run.isSuccess) Icons.Rounded.CheckCircle else Icons.Rounded.ErrorOutline,
                contentDescription = null,
                modifier = Modifier.size(18.dp)
            )
            Spacer(Modifier.width(6.dp))
            Text("Retour carte", fontWeight = FontWeight.Bold)
        }
    }
}
