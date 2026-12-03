package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.GpsFixed
import androidx.compose.material.icons.rounded.Layers
import androidx.compose.material.icons.rounded.MyLocation
import androidx.compose.material.icons.rounded.Remove
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.LeonidaCatalog
import com.example.model.ExplorerProgress
import com.example.model.LeonidaDistrict
import com.example.model.MapPoi
import com.example.model.PoiFilter
import com.example.ui.components.PoiDetailSheet
import com.example.ui.components.formatCash
import com.example.ui.components.missionCategoryIcon
import com.example.ui.components.rarityColor
import com.example.ui.components.vehicleCategoryIcon
import com.example.ui.theme.LeonidaMonoSmall
import com.example.ui.theme.LocalLeonidaColors
import com.example.viewmodel.LeonidaUiState
import kotlin.math.hypot
import kotlin.math.max
import kotlin.math.roundToInt

private const val MAP_ASPECT_RATIO = 0.75f
private const val SAFEHOUSE_X = 0.67f
private const val SAFEHOUSE_Y = 0.43f

@Composable
fun LeonidaMapScreen(
    uiState: LeonidaUiState,
    progress: ExplorerProgress,
    onSelectFilter: (PoiFilter) -> Unit,
    onSelectDistrict: (LeonidaDistrict?) -> Unit,
    onUpdateSearch: (String) -> Unit,
    onSelectPoi: (MapPoi?) -> Unit,
    onToggleWaypoint: (String) -> Unit,
    onToggleVehicleFound: (String) -> Unit,
    onLaunchMission: (String) -> Unit,
    onToggleLabels: () -> Unit,
    onConsumeFocusRequest: () -> Unit,
    modifier: Modifier = Modifier
) {
    val scheme = MaterialTheme.colorScheme
    val semantic = LocalLeonidaColors.current
    val density = LocalDensity.current

    var scale by remember { mutableFloatStateOf(1.18f) }
    var offset by remember { mutableStateOf(Offset.Zero) }
    var isSearchExpanded by remember { mutableStateOf(false) }

    val filteredPins = remember(
        uiState.activeFilter,
        uiState.selectedDistrict,
        uiState.mapSearchQuery,
        progress.discoveredVehicleIds,
        progress.completedMissionIds
    ) {
        val query = uiState.mapSearchQuery.trim().lowercase()
        LeonidaCatalog.allPins.filter { pin ->
            val matchesType = when (uiState.activeFilter) {
                PoiFilter.ALL -> true
                PoiFilter.VEHICLES -> pin is MapPoi.VehiclePin
                PoiFilter.MISSIONS -> pin is MapPoi.MissionPin
                PoiFilter.REMAINING -> when (pin) {
                    is MapPoi.VehiclePin -> !progress.discoveredVehicleIds.contains(pin.id)
                    is MapPoi.MissionPin -> !progress.completedMissionIds.contains(pin.id)
                }
            }
            val matchesDistrict = uiState.selectedDistrict == null || pin.district == uiState.selectedDistrict
            val matchesQuery = query.isEmpty() ||
                pin.title.lowercase().contains(query) ||
                pin.district.displayName.lowercase().contains(query) ||
                (pin is MapPoi.VehiclePin && pin.vehicle.category.label.lowercase().contains(query)) ||
                (pin is MapPoi.MissionPin && pin.mission.category.label.lowercase().contains(query))

            matchesType && matchesDistrict && matchesQuery
        }
    }

    val selectedPoi = remember(uiState.selectedPoiId) {
        uiState.selectedPoiId?.let { LeonidaCatalog.findPin(it) }
    }
    val waypointPoi = remember(progress.activeWaypointId) {
        progress.activeWaypointId?.let { LeonidaCatalog.findPin(it) }
    }

    val pulseTransition = rememberInfiniteTransition(label = "radar_pulse")
    val radarPulse by pulseTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1900, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "pulse_progress"
    )

    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .background(semantic.surfaceDeep)
    ) {
        val viewportW = constraints.maxWidth.toFloat().coerceAtLeast(1f)
        val viewportH = constraints.maxHeight.toFloat().coerceAtLeast(1f)

        // Base map dimensions preserving exact 3:4 aspect ratio while filling viewport edge-to-edge
        val baseMapW = max(viewportW, viewportH * MAP_ASPECT_RATIO)
        val baseMapH = baseMapW / MAP_ASPECT_RATIO

        fun clampOffset(candidate: Offset, targetScale: Float): Offset {
            val maxX = ((baseMapW * targetScale - viewportW) / 2f).coerceAtLeast(0f) + viewportW * 0.12f
            val maxY = ((baseMapH * targetScale - viewportH) / 2f).coerceAtLeast(0f) + viewportH * 0.18f
            return Offset(
                x = candidate.x.coerceIn(-maxX, maxX),
                y = candidate.y.coerceIn(-maxY, maxY)
            )
        }

        fun focusOnNormalizedPoint(normX: Float, normY: Float, targetScale: Float) {
            val clampedScale = targetScale.coerceIn(1f, 3.2f)
            val desiredX = -(normX - 0.5f) * baseMapW * clampedScale
            val desiredY = -(normY - 0.5f) * baseMapH * clampedScale - viewportH * 0.08f
            scale = clampedScale
            offset = clampOffset(Offset(desiredX, desiredY), clampedScale)
        }

        // React to external focus requests (e.g., "Voir sur la carte" from Vehicles or Missions tab)
        LaunchedEffect(uiState.mapFocusRequest?.token, viewportW, viewportH) {
            val req = uiState.mapFocusRequest ?: return@LaunchedEffect
            focusOnNormalizedPoint(req.mapX, req.mapY, 2.15f)
            onConsumeFocusRequest()
        }

        // Interactive Map Layer
        Box(
            modifier = Modifier
                .fillMaxSize()
                .testTag("leonida_map_canvas")
                .pointerInput(baseMapW, baseMapH) {
                    detectTransformGestures { _, pan, zoom, _ ->
                        val nextScale = (scale * zoom).coerceIn(1f, 3.2f)
                        val scaleRatio = nextScale / scale
                        val nextOffset = Offset(
                            x = offset.x * scaleRatio + pan.x,
                            y = offset.y * scaleRatio + pan.y
                        )
                        scale = nextScale
                        offset = clampOffset(nextOffset, nextScale)
                    }
                }
                .pointerInput(baseMapW, baseMapH) {
                    detectTapGestures(
                        onTap = {
                            if (selectedPoi != null) {
                                onSelectPoi(null)
                            }
                        },
                        onDoubleTap = { tapOffset ->
                            val nextScale = if (scale < 2.0f) 2.25f else 1.15f
                            val ratio = nextScale / scale
                            val centeredTap = Offset(
                                x = tapOffset.x - viewportW / 2f,
                                y = tapOffset.y - viewportH / 2f
                            )
                            val nextOffset = if (nextScale <= 1.2f) {
                                Offset.Zero
                            } else {
                                Offset(
                                    x = (offset.x - centeredTap.x) * ratio,
                                    y = (offset.y - centeredTap.y) * ratio
                                )
                            }
                            scale = nextScale
                            offset = clampOffset(nextOffset, nextScale)
                        }
                    )
                }
        ) {
            // Base Leonida Map Image positioned & scaled smoothly
            val baseWidthDp = with(density) { baseMapW.toDp() }
            val baseHeightDp = with(density) { baseMapH.toDp() }

            Image(
                painter = painterResource(id = R.drawable.img_leonida_map_1796332823483),
                contentDescription = stringResource(R.string.cd_map_canvas),
                contentScale = ContentScale.FillBounds,
                modifier = Modifier
                    .align(Alignment.Center)
                    .size(width = baseWidthDp, height = baseHeightDp)
                    .graphicsLayer {
                        scaleX = scale
                        scaleY = scale
                        translationX = offset.x
                        translationY = offset.y
                    }
            )

            // Helper converting normalized map coordinates -> live screen pixel coordinates
            fun toScreen(normX: Float, normY: Float): Offset = Offset(
                x = viewportW / 2f + (normX - 0.5f) * baseMapW * scale + offset.x,
                y = viewportH / 2f + (normY - 0.5f) * baseMapH * scale + offset.y
            )

            // Screen-space tactical overlay Canvas: subtle cartography grid, GPS waypoint line, radar pulses, safehouse indicator
            Canvas(modifier = Modifier.fillMaxSize()) {
                // Subtle tactical grid lines
                val gridSteps = 8
                val gridColor = scheme.secondary.copy(alpha = 0.06f)
                for (i in 1 until gridSteps) {
                    val t = i / gridSteps.toFloat()
                    val vStart = toScreen(t, 0f)
                    val vEnd = toScreen(t, 1f)
                    drawLine(gridColor, vStart, vEnd, strokeWidth = 1f)
                    val hStart = toScreen(0f, t)
                    val hEnd = toScreen(1f, t)
                    drawLine(gridColor, hStart, hEnd, strokeWidth = 1f)
                }

                // Player safehouse anchor point in Downtown Vice
                val safehousePos = toScreen(SAFEHOUSE_X, SAFEHOUSE_Y)
                drawCircle(
                    color = scheme.secondary.copy(alpha = 0.20f),
                    radius = 18f,
                    center = safehousePos
                )
                drawCircle(
                    color = scheme.onPrimary,
                    radius = 6f,
                    center = safehousePos
                )
                drawCircle(
                    color = scheme.secondary,
                    radius = 6f,
                    center = safehousePos,
                    style = Stroke(width = 2.5f)
                )

                // Active GPS Waypoint route curve
                if (waypointPoi != null) {
                    val targetPos = toScreen(waypointPoi.mapX, waypointPoi.mapY)
                    val midPoint = Offset(
                        x = (safehousePos.x + targetPos.x) / 2f + (targetPos.y - safehousePos.y) * 0.14f,
                        y = (safehousePos.y + targetPos.y) / 2f - (targetPos.x - safehousePos.x) * 0.14f
                    )
                    val routePath = Path().apply {
                        moveTo(safehousePos.x, safehousePos.y)
                        quadraticTo(midPoint.x, midPoint.y, targetPos.x, targetPos.y)
                    }
                    // Outer neon glow
                    drawPath(
                        path = routePath,
                        brush = Brush.linearGradient(
                            colors = listOf(scheme.secondary, scheme.primary),
                            start = safehousePos,
                            end = targetPos
                        ),
                        style = Stroke(
                            width = 9f,
                            cap = StrokeCap.Round
                        ),
                        alpha = 0.25f
                    )
                    // Animated tactical dash path
                    drawPath(
                        path = routePath,
                        brush = Brush.linearGradient(
                            colors = listOf(scheme.secondary, scheme.primary),
                            start = safehousePos,
                            end = targetPos
                        ),
                        style = Stroke(
                            width = 4f,
                            cap = StrokeCap.Round,
                            pathEffect = PathEffect.dashPathEffect(
                                intervals = floatArrayOf(18f, 12f),
                                phase = -radarPulse * 60f
                            )
                        )
                    )
                }

                // Animated radar pulse around selected POI (or active waypoint)
                val pulseTarget = selectedPoi ?: waypointPoi
                if (pulseTarget != null) {
                    val center = toScreen(pulseTarget.mapX, pulseTarget.mapY)
                    val pulseColor = if (pulseTarget is MapPoi.VehiclePin) scheme.secondary else scheme.primary
                    drawCircle(
                        color = pulseColor.copy(alpha = (1f - radarPulse) * 0.65f),
                        radius = 24f + radarPulse * 62f,
                        center = center,
                        style = Stroke(width = 3f)
                    )
                }
            }

            // Toggleable District Labels in screen-space
            if (progress.showDistrictLabels) {
                LeonidaDistrict.entries.forEach { district ->
                    val screenPos = toScreen(district.mapX, district.mapY)
                    val isFocusedDistrict = uiState.selectedDistrict == district
                    Box(
                        modifier = Modifier
                            .offset {
                                IntOffset(
                                    x = (screenPos.x - with(density) { 54.dp.toPx() }).roundToInt(),
                                    y = (screenPos.y - with(density) { 12.dp.toPx() }).roundToInt()
                                )
                            }
                            .clip(RoundedCornerShape(8.dp))
                            .background(
                                if (isFocusedDistrict) scheme.primary.copy(alpha = 0.85f)
                                else scheme.background.copy(alpha = 0.72f)
                            )
                            .border(
                                1.dp,
                                if (isFocusedDistrict) scheme.primary else scheme.outline.copy(alpha = 0.55f),
                                RoundedCornerShape(8.dp)
                            )
                            .clickable {
                                onSelectDistrict(district)
                                focusOnNormalizedPoint(district.mapX, district.mapY, 1.75f)
                            }
                            .padding(horizontal = 8.dp, vertical = 3.dp)
                    ) {
                        Text(
                            text = district.displayName.uppercase(),
                            style = MaterialTheme.typography.labelSmall,
                            color = if (isFocusedDistrict) scheme.onPrimary else scheme.onSurface.copy(alpha = 0.92f),
                            maxLines = 1
                        )
                    }
                }
            }

            // Interactive Map Markers (always crisp 48dp touch targets!)
            val markerHalfPx = with(density) { 24.dp.toPx() }
            filteredPins.forEach { pin ->
                val screenPos = toScreen(pin.mapX, pin.mapY)
                val isSelected = selectedPoi?.id == pin.id
                val isWaypoint = waypointPoi?.id == pin.id
                val isDone = when (pin) {
                    is MapPoi.VehiclePin -> progress.discoveredVehicleIds.contains(pin.id)
                    is MapPoi.MissionPin -> progress.completedMissionIds.contains(pin.id)
                }

                MapPinMarker(
                    pin = pin,
                    isSelected = isSelected,
                    isWaypoint = isWaypoint,
                    isCompleted = isDone,
                    onClick = {
                        onSelectPoi(pin)
                        focusOnNormalizedPoint(pin.mapX, pin.mapY, max(scale, 1.65f))
                    },
                    modifier = Modifier
                        .offset {
                            IntOffset(
                                x = (screenPos.x - markerHalfPx).roundToInt(),
                                y = (screenPos.y - markerHalfPx).roundToInt()
                            )
                        }
                        .testTag("map_pin_${pin.id}")
                )
            }
        }

        // Top Floating Tactical HUD (respects status bar / camera notch safe area)
        Column(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            scheme.background.copy(alpha = 0.94f),
                            scheme.background.copy(alpha = 0.68f),
                            Color.Transparent
                        )
                    )
                )
                .statusBarsPadding()
                .padding(horizontal = 14.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            val totalCount = LeonidaCatalog.allPins.size
            val doneCount = progress.discoveredVehicleIds.size + progress.completedMissionIds.size
            val percent = ((doneCount.toFloat() / totalCount) * 100).roundToInt()

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "LEONIDA ATLAS",
                        style = MaterialTheme.typography.titleLarge,
                        color = scheme.onBackground
                    )
                    Text(
                        text = "$doneCount/$totalCount découverts ($percent%) · ${formatCash(progress.totalCashEarned)}",
                        style = LeonidaMonoSmall,
                        color = scheme.secondary
                    )
                }

                IconButton(
                    onClick = {
                        isSearchExpanded = !isSearchExpanded
                        if (!isSearchExpanded) onUpdateSearch("")
                    },
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(scheme.surfaceContainer.copy(alpha = 0.9f))
                        .border(1.dp, scheme.outlineVariant, CircleShape)
                        .testTag("toggle_map_search_button")
                ) {
                    Icon(
                        imageVector = if (isSearchExpanded) Icons.Rounded.Close else Icons.Rounded.Search,
                        contentDescription = "Rechercher sur la carte",
                        tint = scheme.onSurface
                    )
                }
            }

            AnimatedVisibility(visible = isSearchExpanded) {
                OutlinedTextField(
                    value = uiState.mapSearchQuery,
                    onValueChange = onUpdateSearch,
                    placeholder = {
                        Text(
                            text = stringResource(R.string.search_map_placeholder),
                            style = MaterialTheme.typography.bodyMedium,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    },
                    singleLine = true,
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Rounded.Search,
                            contentDescription = null,
                            tint = scheme.secondary
                        )
                    },
                    trailingIcon = {
                        if (uiState.mapSearchQuery.isNotEmpty()) {
                            IconButton(onClick = { onUpdateSearch("") }) {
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
                        focusedContainerColor = scheme.surfaceContainer.copy(alpha = 0.95f),
                        unfocusedContainerColor = scheme.surfaceContainer.copy(alpha = 0.88f),
                        focusedBorderColor = scheme.secondary,
                        unfocusedBorderColor = scheme.outline
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("map_search_input")
                )
            }

            // Primary POI type filters
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                PoiFilter.entries.forEach { filter ->
                    val selected = uiState.activeFilter == filter
                    FilterChip(
                        selected = selected,
                        onClick = { onSelectFilter(filter) },
                        label = {
                            Text(
                                text = filter.label,
                                style = MaterialTheme.typography.labelMedium
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            containerColor = scheme.surfaceContainer.copy(alpha = 0.88f),
                            labelColor = scheme.onSurfaceVariant,
                            selectedContainerColor = scheme.primary,
                            selectedLabelColor = scheme.onPrimary
                        ),
                        border = FilterChipDefaults.filterChipBorder(
                            enabled = true,
                            selected = selected,
                            borderColor = scheme.outlineVariant,
                            selectedBorderColor = scheme.primary
                        ),
                        modifier = Modifier.testTag("map_filter_${filter.name.lowercase()}")
                    )
                }
            }

            // District Quick-Jump Bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                LeonidaDistrict.entries.forEach { district ->
                    val selected = uiState.selectedDistrict == district
                    Surface(
                        onClick = {
                            onSelectDistrict(district)
                            if (!selected) {
                                focusOnNormalizedPoint(district.mapX, district.mapY, 1.75f)
                            }
                        },
                        shape = RoundedCornerShape(10.dp),
                        color = if (selected) scheme.secondaryContainer else scheme.surface.copy(alpha = 0.78f),
                        modifier = Modifier
                            .border(
                                1.dp,
                                if (selected) scheme.secondary else scheme.outlineVariant,
                                RoundedCornerShape(10.dp)
                            )
                            .testTag("district_chip_${district.name.lowercase()}")
                    ) {
                        Text(
                            text = district.displayName,
                            style = MaterialTheme.typography.labelSmall,
                            color = if (selected) scheme.secondary else scheme.onSurfaceVariant,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                        )
                    }
                }
            }
        }

        // Right-edge Tactical Map Controls (48dp touch targets)
        Column(
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .padding(end = 12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            MapControlIconButton(
                icon = Icons.Rounded.Add,
                contentDescription = stringResource(R.string.cd_zoom_in),
                onClick = {
                    val next = (scale * 1.32f).coerceAtMost(3.2f)
                    scale = next
                    offset = clampOffset(offset, next)
                },
                testTag = "map_zoom_in_button"
            )
            MapControlIconButton(
                icon = Icons.Rounded.Remove,
                contentDescription = stringResource(R.string.cd_zoom_out),
                onClick = {
                    val next = (scale / 1.32f).coerceAtLeast(1f)
                    scale = next
                    offset = clampOffset(offset, next)
                },
                testTag = "map_zoom_out_button"
            )
            MapControlIconButton(
                icon = Icons.Rounded.MyLocation,
                contentDescription = stringResource(R.string.cd_recenter_map),
                onClick = {
                    scale = 1.18f
                    offset = Offset.Zero
                },
                testTag = "map_recenter_button"
            )
            MapControlIconButton(
                icon = Icons.Rounded.Layers,
                contentDescription = stringResource(R.string.cd_toggle_labels),
                active = progress.showDistrictLabels,
                onClick = onToggleLabels,
                testTag = "map_toggle_labels_button"
            )
        }

        // Bottom HUD: Active GPS Waypoint Pill + Map Legend (hidden while POI detail sheet is open)
        AnimatedVisibility(
            visible = selectedPoi == null,
            enter = fadeIn(),
            exit = fadeOut(),
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 12.dp)
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                if (waypointPoi != null) {
                    val distKm = (hypot(
                        (waypointPoi.mapX - SAFEHOUSE_X).toDouble(),
                        (waypointPoi.mapY - SAFEHOUSE_Y).toDouble()
                    ) * 14.2).coerceAtLeast(0.4)
                    Surface(
                        onClick = {
                            onSelectPoi(waypointPoi)
                            focusOnNormalizedPoint(waypointPoi.mapX, waypointPoi.mapY, 2.0f)
                        },
                        shape = RoundedCornerShape(16.dp),
                        color = scheme.surfaceContainer.copy(alpha = 0.94f),
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, scheme.secondary.copy(alpha = 0.6f), RoundedCornerShape(16.dp))
                            .testTag("active_waypoint_banner")
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 14.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.GpsFixed,
                                    contentDescription = null,
                                    tint = scheme.secondary,
                                    modifier = Modifier.size(20.dp)
                                )
                                Column {
                                    Text(
                                        text = "GPS ACTIF · %.1f km".format(distKm),
                                        style = LeonidaMonoSmall,
                                        color = scheme.secondary
                                    )
                                    Text(
                                        text = waypointPoi.title,
                                        style = MaterialTheme.typography.titleSmall,
                                        color = scheme.onSurface,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                            IconButton(
                                onClick = { onToggleWaypoint(waypointPoi.id) },
                                modifier = Modifier.size(40.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Close,
                                    contentDescription = stringResource(R.string.action_clear_waypoint),
                                    tint = scheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }

                // Compact Legend Strip
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(scheme.background.copy(alpha = 0.84f))
                        .border(1.dp, scheme.outlineVariant, RoundedCornerShape(50))
                        .padding(horizontal = 14.dp, vertical = 7.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    LegendDot(color = scheme.secondary, label = "Véhicule caché")
                    LegendDot(color = scheme.primary, label = "Mission interactive")
                    LegendDot(color = semantic.success, label = "Validé")
                }
            }
        }

        // Animated Tactical POI Detail Sheet
        AnimatedVisibility(
            visible = selectedPoi != null,
            enter = slideInVertically(initialOffsetY = { it }) + fadeIn(),
            exit = slideOutVertically(targetOffsetY = { it }) + fadeOut(),
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
        ) {
            if (selectedPoi != null) {
                PoiDetailSheet(
                    poi = selectedPoi,
                    progress = progress,
                    onClose = { onSelectPoi(null) },
                    onToggleWaypoint = onToggleWaypoint,
                    onToggleVehicleFound = onToggleVehicleFound,
                    onLaunchMission = onLaunchMission,
                    modifier = Modifier.padding(top = 90.dp)
                )
            }
        }
    }
}

@Composable
private fun MapPinMarker(
    pin: MapPoi,
    isSelected: Boolean,
    isWaypoint: Boolean,
    isCompleted: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val scheme = MaterialTheme.colorScheme
    val semantic = LocalLeonidaColors.current

    val accentColor = when {
        isCompleted -> semantic.success
        pin is MapPoi.VehiclePin -> rarityColor(pin.vehicle.rarity)
        else -> scheme.primary
    }

    val icon = when (pin) {
        is MapPoi.VehiclePin -> vehicleCategoryIcon(pin.vehicle.category)
        is MapPoi.MissionPin -> missionCategoryIcon(pin.mission.category)
    }

    val badgeShape = if (pin is MapPoi.VehiclePin) RoundedCornerShape(11.dp) else CircleShape
    val badgeSize = if (isSelected || isWaypoint) 38.dp else 32.dp

    Box(
        modifier = modifier
            .size(48.dp)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .size(badgeSize)
                .clip(badgeShape)
                .background(
                    if (isSelected) accentColor
                    else scheme.background.copy(alpha = 0.92f)
                )
                .border(
                    width = if (isSelected || isWaypoint) 2.5.dp else 1.8.dp,
                    color = if (isWaypoint && !isSelected) scheme.secondary else accentColor,
                    shape = badgeShape
                ),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = pin.title,
                tint = if (isSelected) scheme.onPrimary else accentColor,
                modifier = Modifier.size(if (isSelected) 20.dp else 17.dp)
            )
        }

        if (isCompleted) {
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(top = 4.dp, end = 4.dp)
                    .size(14.dp)
                    .clip(CircleShape)
                    .background(semantic.success)
                    .border(1.dp, scheme.background, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Rounded.Check,
                    contentDescription = null,
                    tint = scheme.background,
                    modifier = Modifier.size(10.dp)
                )
            }
        }
    }
}

@Composable
private fun MapControlIconButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    contentDescription: String,
    onClick: () -> Unit,
    testTag: String,
    active: Boolean = false
) {
    val scheme = MaterialTheme.colorScheme
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(14.dp),
        color = if (active) scheme.secondaryContainer else scheme.surfaceContainer.copy(alpha = 0.92f),
        modifier = Modifier
            .size(48.dp)
            .border(
                1.dp,
                if (active) scheme.secondary else scheme.outlineVariant,
                RoundedCornerShape(14.dp)
            )
            .testTag(testTag)
    ) {
        Box(contentAlignment = Alignment.Center) {
            Icon(
                imageVector = icon,
                contentDescription = contentDescription,
                tint = if (active) scheme.secondary else scheme.onSurface,
                modifier = Modifier.size(22.dp)
            )
        }
    }
}

@Composable
private fun LegendDot(color: Color, label: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(5.dp)
    ) {
        Box(
            modifier = Modifier
                .size(8.dp)
                .clip(CircleShape)
                .background(color)
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            fontWeight = FontWeight.Medium
        )
    }
}
