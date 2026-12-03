package com.example.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.DirectionsBoat
import androidx.compose.material.icons.rounded.DirectionsCar
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.Flag
import androidx.compose.material.icons.rounded.Flight
import androidx.compose.material.icons.rounded.GpsFixed
import androidx.compose.material.icons.rounded.LocalPolice
import androidx.compose.material.icons.rounded.MedicalServices
import androidx.compose.material.icons.rounded.Radar
import androidx.compose.material.icons.rounded.Security
import androidx.compose.material.icons.rounded.Speed
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.StarOutline
import androidx.compose.material.icons.rounded.Terrain
import androidx.compose.material.icons.rounded.TwoWheeler
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.example.model.MissionCategory
import com.example.model.Rarity
import com.example.model.VehicleCategory
import com.example.ui.theme.LeonidaMonoSmall
import com.example.ui.theme.LocalLeonidaColors
import java.text.NumberFormat
import java.util.Locale

fun formatCash(amount: Int): String {
    val formatter = NumberFormat.getIntegerInstance(Locale.FRANCE)
    return "${formatter.format(amount)} $"
}

fun vehicleCategoryIcon(category: VehicleCategory): ImageVector = when (category) {
    VehicleCategory.SUPERCAR -> Icons.Rounded.Speed
    VehicleCategory.MUSCLE -> Icons.Rounded.DirectionsCar
    VehicleCategory.BOAT -> Icons.Rounded.DirectionsBoat
    VehicleCategory.AIRCRAFT -> Icons.Rounded.Flight
    VehicleCategory.OFFROAD -> Icons.Rounded.Terrain
    VehicleCategory.SPECIAL -> Icons.Rounded.Radar
}

fun missionCategoryIcon(category: MissionCategory): ImageVector = when (category) {
    MissionCategory.HEIST -> Icons.Rounded.Security
    MissionCategory.STREET_RACE -> Icons.Rounded.Flag
    MissionCategory.INVESTIGATION -> Icons.Rounded.Explore
    MissionCategory.SMUGGLING -> Icons.Rounded.TwoWheeler
    MissionCategory.RESCUE -> Icons.Rounded.MedicalServices
    MissionCategory.SABOTAGE -> Icons.Rounded.GpsFixed
}

@Composable
fun rarityColor(rarity: Rarity): Color = when (rarity) {
    Rarity.LEGENDARY -> MaterialTheme.colorScheme.tertiary
    Rarity.EPIC -> LocalLeonidaColors.current.epic
    Rarity.RARE -> MaterialTheme.colorScheme.secondary
}

@Composable
fun TacticalPillBadge(
    text: String,
    accentColor: Color,
    modifier: Modifier = Modifier,
    icon: ImageVector? = null
) {
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(50))
            .background(accentColor.copy(alpha = 0.16f))
            .border(1.dp, accentColor.copy(alpha = 0.45f), RoundedCornerShape(50))
            .padding(horizontal = 10.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(5.dp)
    ) {
        if (icon != null) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = accentColor,
                modifier = Modifier.size(13.dp)
            )
        }
        Text(
            text = text,
            style = MaterialTheme.typography.labelMedium,
            color = accentColor,
            maxLines = 1
        )
    }
}

@Composable
fun VehicleStatBar(
    label: String,
    value: Int,
    accentColor: Color,
    modifier: Modifier = Modifier
) {
    val animatedProgress by animateFloatAsState(
        targetValue = (value.coerceIn(0, 100)) / 100f,
        animationSpec = tween(durationMillis = 550),
        label = "stat_bar_$label"
    )
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = "$value/100",
                style = LeonidaMonoSmall,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(7.dp)
                .clip(RoundedCornerShape(4.dp))
                .background(MaterialTheme.colorScheme.surfaceContainerHigh)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(animatedProgress)
                    .fillMaxHeight()
                    .clip(RoundedCornerShape(4.dp))
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(
                                accentColor.copy(alpha = 0.7f),
                                accentColor
                            )
                        )
                    )
            )
        }
    }
}

@Composable
fun DifficultyStarsRow(
    difficulty: Int,
    maxStars: Int = 5,
    tint: Color = MaterialTheme.colorScheme.tertiary,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(2.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        for (i in 1..maxStars) {
            Icon(
                imageVector = if (i <= difficulty) Icons.Rounded.Star else Icons.Rounded.StarOutline,
                contentDescription = null,
                tint = if (i <= difficulty) tint else MaterialTheme.colorScheme.outline,
                modifier = Modifier.size(15.dp)
            )
        }
    }
}

@Composable
fun WantedStarsStrip(
    heatStars: Int,
    modifier: Modifier = Modifier
) {
    val alertColor = MaterialTheme.colorScheme.error
    val mutedColor = MaterialTheme.colorScheme.outline
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(50))
            .background(MaterialTheme.colorScheme.surfaceContainerHigh)
            .border(1.dp, if (heatStars > 0) alertColor.copy(alpha = 0.5f) else mutedColor.copy(alpha = 0.4f), RoundedCornerShape(50))
            .padding(horizontal = 10.dp, vertical = 5.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(3.dp)
    ) {
        Icon(
            imageVector = Icons.Rounded.LocalPolice,
            contentDescription = "Indice de recherche",
            tint = if (heatStars > 0) alertColor else MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(15.dp)
        )
        for (i in 1..5) {
            Icon(
                imageVector = if (i <= heatStars) Icons.Rounded.Star else Icons.Rounded.StarOutline,
                contentDescription = null,
                tint = if (i <= heatStars) alertColor else mutedColor,
                modifier = Modifier.size(14.dp)
            )
        }
    }
}
