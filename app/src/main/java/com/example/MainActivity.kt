package com.example

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.DirectionsCar
import androidx.compose.material.icons.outlined.Flag
import androidx.compose.material.icons.outlined.Map
import androidx.compose.material.icons.rounded.DirectionsCar
import androidx.compose.material.icons.rounded.Flag
import androidx.compose.material.icons.rounded.Map
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.ProgressRepository
import com.example.ui.screens.InteractiveMissionScreen
import com.example.ui.screens.LeonidaMapScreen
import com.example.ui.screens.MissionsJournalScreen
import com.example.ui.screens.VehiclesCatalogScreen
import com.example.ui.theme.LeonidaTheme
import com.example.viewmodel.AppTab
import com.example.viewmodel.LeonidaViewModel
import com.example.viewmodel.LeonidaViewModelFactory
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(Color.TRANSPARENT)
        )
        setContent {
            LeonidaTheme {
                LeonidaAppRoot()
            }
        }
    }
}

@Composable
fun LeonidaAppRoot() {
    val context = LocalContext.current
    val repository = remember(context) { ProgressRepository(context.applicationContext) }
    val viewModel: LeonidaViewModel = viewModel(factory = LeonidaViewModelFactory(repository))

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val progress by viewModel.progress.collectAsStateWithLifecycle()

    LaunchedEffect(uiState.bannerNotification) {
        if (uiState.bannerNotification != null) {
            delay(2600)
            viewModel.dismissBannerNotification()
        }
    }

    val scheme = MaterialTheme.colorScheme

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(scheme.background)
    ) {
        val useNavRail = maxWidth >= 700.dp

        val navItems = listOf(
            Triple(AppTab.MAP, stringResource(R.string.nav_map), Icons.Rounded.Map to Icons.Outlined.Map),
            Triple(AppTab.VEHICLES, stringResource(R.string.nav_vehicles), Icons.Rounded.DirectionsCar to Icons.Outlined.DirectionsCar),
            Triple(AppTab.MISSIONS, stringResource(R.string.nav_missions), Icons.Rounded.Flag to Icons.Outlined.Flag)
        )

        if (useNavRail) {
            Row(modifier = Modifier.fillMaxSize()) {
                NavigationRail(
                    containerColor = scheme.surface,
                    contentColor = scheme.onSurface,
                    modifier = Modifier.fillMaxHeight()
                ) {
                    navItems.forEach { (tab, label, icons) ->
                        val selected = uiState.currentTab == tab
                        NavigationRailItem(
                            selected = selected,
                            onClick = { viewModel.selectTab(tab) },
                            icon = {
                                Icon(
                                    imageVector = if (selected) icons.first else icons.second,
                                    contentDescription = label
                                )
                            },
                            label = { Text(label) },
                            colors = NavigationRailItemDefaults.colors(
                                selectedIconColor = scheme.primary,
                                selectedTextColor = scheme.primary,
                                indicatorColor = scheme.primaryContainer,
                                unselectedIconColor = scheme.onSurfaceVariant,
                                unselectedTextColor = scheme.onSurfaceVariant
                            ),
                            modifier = Modifier.testTag("nav_tab_${tab.name.lowercase()}")
                        )
                    }
                }
                Box(modifier = Modifier.weight(1f)) {
                    LeonidaTabContent(
                        uiState = uiState,
                        progress = progress,
                        viewModel = viewModel
                    )
                }
            }
        } else {
            Scaffold(
                containerColor = scheme.background,
                contentWindowInsets = WindowInsets(0, 0, 0, 0),
                bottomBar = {
                    NavigationBar(
                        containerColor = scheme.surface,
                        tonalElevation = 8.dp
                    ) {
                        navItems.forEach { (tab, label, icons) ->
                            val selected = uiState.currentTab == tab
                            NavigationBarItem(
                                selected = selected,
                                onClick = { viewModel.selectTab(tab) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) icons.first else icons.second,
                                        contentDescription = label
                                    )
                                },
                                label = { Text(label) },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = scheme.primary,
                                    selectedTextColor = scheme.primary,
                                    indicatorColor = scheme.primaryContainer,
                                    unselectedIconColor = scheme.onSurfaceVariant,
                                    unselectedTextColor = scheme.onSurfaceVariant
                                ),
                                modifier = Modifier.testTag("nav_tab_${tab.name.lowercase()}")
                            )
                        }
                    }
                }
            ) { innerPadding ->
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    LeonidaTabContent(
                        uiState = uiState,
                        progress = progress,
                        viewModel = viewModel
                    )
                }
            }
        }

        // Full-screen Playable Interactive Side Mission Terminal Overlay
        AnimatedVisibility(
            visible = uiState.activeMissionRun != null,
            enter = slideInVertically(initialOffsetY = { it / 2 }) + fadeIn(),
            exit = slideOutVertically(targetOffsetY = { it / 2 }) + fadeOut(),
            modifier = Modifier.fillMaxSize()
        ) {
            val activeRun = uiState.activeMissionRun
            if (activeRun != null) {
                InteractiveMissionScreen(
                    run = activeRun,
                    onChallengeSolved = { viewModel.markCurrentChallengeSolved() },
                    onSelectChoice = { choice -> viewModel.chooseMissionOption(choice) },
                    onRetry = { viewModel.retryActiveMission() },
                    onClose = { viewModel.closeMissionRun() },
                    onLocateVehicle = { vehicleId ->
                        viewModel.closeMissionRun()
                        viewModel.focusPoiOnMap(vehicleId)
                    }
                )
            }
        }

        // Subtle Floating Toast Notification Banner
        AnimatedVisibility(
            visible = uiState.bannerNotification != null,
            enter = slideInVertically(initialOffsetY = { -it }) + fadeIn(),
            exit = slideOutVertically(targetOffsetY = { -it }) + fadeOut(),
            modifier = Modifier
                .align(Alignment.TopCenter)
                .statusBarsPadding()
                .padding(top = 64.dp, start = 20.dp, end = 20.dp)
        ) {
            val message = uiState.bannerNotification
            if (message != null) {
                Surface(
                    shape = RoundedCornerShape(50),
                    color = scheme.surfaceContainerHigh,
                    tonalElevation = 10.dp,
                    modifier = Modifier.border(
                        1.dp,
                        scheme.secondary.copy(alpha = 0.65f),
                        RoundedCornerShape(50)
                    )
                ) {
                    Text(
                        text = message,
                        style = MaterialTheme.typography.labelLarge,
                        color = scheme.onSurface,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 9.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun LeonidaTabContent(
    uiState: com.example.viewmodel.LeonidaUiState,
    progress: com.example.model.ExplorerProgress,
    viewModel: LeonidaViewModel
) {
    when (uiState.currentTab) {
        AppTab.MAP -> {
            LeonidaMapScreen(
                uiState = uiState,
                progress = progress,
                onSelectFilter = viewModel::selectFilter,
                onSelectDistrict = viewModel::selectDistrict,
                onUpdateSearch = viewModel::updateMapSearch,
                onSelectPoi = viewModel::selectPoi,
                onToggleWaypoint = viewModel::toggleWaypoint,
                onToggleVehicleFound = viewModel::toggleVehicleDiscovered,
                onLaunchMission = viewModel::startInteractiveMission,
                onToggleLabels = viewModel::toggleDistrictLabels,
                onConsumeFocusRequest = viewModel::consumeMapFocusRequest
            )
        }

        AppTab.VEHICLES -> {
            VehiclesCatalogScreen(
                searchQuery = uiState.vehicleSearchQuery,
                selectedRarity = uiState.selectedRarity,
                progress = progress,
                onSearchChange = viewModel::updateVehicleSearch,
                onSelectRarity = viewModel::selectRarity,
                onLocateOnMap = viewModel::focusPoiOnMap,
                onToggleDiscovered = viewModel::toggleVehicleDiscovered
            )
        }

        AppTab.MISSIONS -> {
            MissionsJournalScreen(
                searchQuery = uiState.missionSearchQuery,
                progress = progress,
                onSearchChange = viewModel::updateMissionSearch,
                onLocateOnMap = viewModel::focusPoiOnMap,
                onLaunchMission = viewModel::startInteractiveMission,
                onResetProgress = viewModel::resetProgress
            )
        }
    }
}
