package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.DirectionsCar
import androidx.compose.material.icons.rounded.Key
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.LeonidaCatalog
import com.example.model.ExplorerProgress
import com.example.model.HiddenVehiclePoi
import com.example.model.Rarity
import com.example.ui.components.TacticalPillBadge
import com.example.ui.components.VehicleStatBar
import com.example.ui.components.formatCash
import com.example.ui.components.rarityColor
import com.example.ui.components.vehicleCategoryIcon
import com.example.ui.theme.LeonidaMonoMedium
import com.example.ui.theme.LeonidaMonoSmall
import com.example.ui.theme.LocalLeonidaColors

@Composable
fun VehiclesCatalogScreen(
    searchQuery: String,
    selectedRarity: Rarity?,
    progress: ExplorerProgress,
    onSearchChange: (String) -> Unit,
    onSelectRarity: (Rarity?) -> Unit,
    onLocateOnMap: (String) -> Unit,
    onToggleDiscovered: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val scheme = MaterialTheme.colorScheme
    val semantic = LocalLeonidaColors.current

    val vehicles = remember(searchQuery, selectedRarity) {
        val q = searchQuery.trim().lowercase()
        LeonidaCatalog.hiddenVehicles.filter { v ->
            val matchesRarity = selectedRarity == null || v.rarity == selectedRarity
            val matchesQuery = q.isEmpty() ||
                v.name.lowercase().contains(q) ||
                v.district.displayName.lowercase().contains(q) ||
                v.category.label.lowercase().contains(q) ||
                v.manufacturer.lowercase().contains(q)
            matchesRarity && matchesQuery
        }
    }

    val foundCount = progress.discoveredVehicleIds.size
    val totalCount = LeonidaCatalog.hiddenVehicles.size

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
                .testTag("vehicles_catalog_list"),
            contentPadding = PaddingValues(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Hero Banner
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(215.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.img_hidden_vehicles_banner_1796332825701),
                        contentDescription = "Garage caché des véhicules de Leonida",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(
                                        scheme.background.copy(alpha = 0.45f),
                                        scheme.background.copy(alpha = 0.25f),
                                        scheme.background
                                    )
                                )
                            )
                    )
                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .statusBarsPadding()
                            .padding(horizontal = 18.dp, vertical = 14.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        TacticalPillBadge(
                            text = "GARAGE CLANDESTIN",
                            accentColor = scheme.secondary,
                            icon = Icons.Rounded.DirectionsCar
                        )
                        Text(
                            text = "VÉHICULES CACHÉS DE LEONIDA",
                            style = MaterialTheme.typography.headlineMedium,
                            color = scheme.onBackground
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "$foundCount sur $totalCount localisés et enregistrés",
                                style = MaterialTheme.typography.bodySmall,
                                color = scheme.onSurfaceVariant
                            )
                            Text(
                                text = "${((foundCount.toFloat() / totalCount) * 100).toInt()}%",
                                style = LeonidaMonoMedium,
                                color = scheme.secondary
                            )
                        }
                        LinearProgressIndicator(
                            progress = { foundCount.toFloat() / totalCount },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(6.dp)
                                .clip(CircleShape),
                            color = scheme.secondary,
                            trackColor = scheme.surfaceContainerHigh
                        )
                    }
                }
            }

            // Search + Rarity Filter Strip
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
                                text = stringResource(R.string.search_vehicles_placeholder),
                                style = MaterialTheme.typography.bodyMedium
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
                            focusedBorderColor = scheme.secondary,
                            unfocusedBorderColor = scheme.outlineVariant
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("vehicles_search_input")
                    )

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        FilterChip(
                            selected = selectedRarity == null,
                            onClick = { onSelectRarity(null) },
                            label = { Text("Toutes raretés") },
                            colors = FilterChipDefaults.filterChipColors(
                                containerColor = scheme.surfaceContainer,
                                selectedContainerColor = scheme.secondary,
                                selectedLabelColor = scheme.onSecondary
                            )
                        )
                        Rarity.entries.forEach { rarity ->
                            val selected = selectedRarity == rarity
                            val accent = rarityColor(rarity)
                            FilterChip(
                                selected = selected,
                                onClick = { onSelectRarity(rarity) },
                                label = { Text(rarity.label) },
                                colors = FilterChipDefaults.filterChipColors(
                                    containerColor = scheme.surfaceContainer,
                                    selectedContainerColor = accent,
                                    selectedLabelColor = scheme.background
                                )
                            )
                        }
                    }
                }
            }

            if (vehicles.isEmpty()) {
                item {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(32.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.DirectionsCar,
                            contentDescription = null,
                            tint = scheme.outline,
                            modifier = Modifier.size(44.dp)
                        )
                        Text(
                            text = "Aucun véhicule ne correspond à ce filtre.",
                            style = MaterialTheme.typography.titleMedium,
                            color = scheme.onSurfaceVariant
                        )
                    }
                }
            } else {
                items(vehicles, key = { it.id }) { vehicle ->
                    VehicleCatalogCard(
                        vehicle = vehicle,
                        isFound = progress.discoveredVehicleIds.contains(vehicle.id),
                        hasSecretIntel = progress.unlockedVehicleIntelIds.contains(vehicle.id),
                        onLocateOnMap = { onLocateOnMap(vehicle.id) },
                        onToggleFound = { onToggleDiscovered(vehicle.id) },
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun VehicleCatalogCard(
    vehicle: HiddenVehiclePoi,
    isFound: Boolean,
    hasSecretIntel: Boolean,
    onLocateOnMap: () -> Unit,
    onToggleFound: () -> Unit,
    modifier: Modifier = Modifier
) {
    val scheme = MaterialTheme.colorScheme
    val semantic = LocalLeonidaColors.current
    val rarityAccent = rarityColor(vehicle.rarity)

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(scheme.surfaceContainer)
            .border(
                width = 1.dp,
                color = if (isFound) semantic.success.copy(alpha = 0.55f) else rarityAccent.copy(alpha = 0.35f),
                shape = RoundedCornerShape(20.dp)
            )
            .padding(16.dp)
            .testTag("vehicle_card_${vehicle.id}"),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                TacticalPillBadge(
                    text = vehicle.rarity.label.uppercase(),
                    accentColor = rarityAccent
                )
                TacticalPillBadge(
                    text = vehicle.category.label,
                    accentColor = scheme.secondary,
                    icon = vehicleCategoryIcon(vehicle.category)
                )
            }
            Text(
                text = formatCash(vehicle.estimatedValue),
                style = LeonidaMonoMedium,
                color = scheme.tertiary
            )
        }

        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text(
                text = vehicle.name,
                style = MaterialTheme.typography.titleLarge,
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

        Text(
            text = vehicle.description,
            style = MaterialTheme.typography.bodyMedium,
            color = scheme.onSurfaceVariant
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            VehicleStatBar(
                label = "Vitesse",
                value = vehicle.speedStat,
                accentColor = scheme.primary,
                modifier = Modifier.weight(1f)
            )
            VehicleStatBar(
                label = "Accél.",
                value = vehicle.accelStat,
                accentColor = scheme.secondary,
                modifier = Modifier.weight(1f)
            )
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .background(scheme.surfaceContainerHigh)
                .padding(horizontal = 10.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.Schedule,
                    contentDescription = null,
                    tint = scheme.secondary,
                    modifier = Modifier.size(15.dp)
                )
                Text(
                    text = vehicle.spawnWindow,
                    style = MaterialTheme.typography.bodySmall,
                    color = scheme.onSurface
                )
            }
            if (hasSecretIntel) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Key,
                        contentDescription = null,
                        tint = semantic.success,
                        modifier = Modifier.size(14.dp)
                    )
                    Text(
                        text = "Indice secret actif",
                        style = MaterialTheme.typography.labelSmall,
                        color = semantic.success
                    )
                }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            OutlinedButton(
                onClick = onLocateOnMap,
                modifier = Modifier
                    .weight(1f)
                    .heightIn(min = 48.dp)
                    .testTag("locate_vehicle_${vehicle.id}"),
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
                onClick = onToggleFound,
                modifier = Modifier
                    .weight(1f)
                    .heightIn(min = 48.dp)
                    .testTag("found_vehicle_${vehicle.id}"),
                shape = RoundedCornerShape(13.dp),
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
                Spacer(Modifier.width(5.dp))
                Text(
                    text = if (isFound) "Trouvé" else "Marquer trouvé",
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
