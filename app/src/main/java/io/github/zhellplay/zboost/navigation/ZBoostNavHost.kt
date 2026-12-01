package io.github.zhellplay.zboost.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LibraryBooks
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import io.github.zhellplay.zboost.R
import io.github.zhellplay.zboost.core.designsystem.theme.ZBoostColors
import io.github.zhellplay.zboost.core.designsystem.theme.ZBoostTextStyles
import io.github.zhellplay.zboost.feature.home.HomeScreen
import io.github.zhellplay.zboost.feature.library.LibraryScreen
import io.github.zhellplay.zboost.feature.mey.MeyScreen
import io.github.zhellplay.zboost.ui.onboarding.OnboardingScreen
import io.github.zhellplay.zboost.ui.settings.SettingsScreen
import io.github.zhellplay.zboost.ui.gamedetail.GameDetailScreen

sealed class Screen(val route: String) {
    data object Onboarding : Screen("onboarding")
    data object Home : Screen("home")
    data object Library : Screen("library")
    data object Mey : Screen("mey")
    data object Settings : Screen("settings")
    data object GameDetail : Screen("game_detail/{packageName}") {
        fun createRoute(packageName: String) = "game_detail/$packageName"
    }
    data object AutoKill : Screen("auto_kill")
}

@Composable
fun ZBoostNavHost(
    startDestination: String = Screen.Onboarding.route
) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    val showBottomBar = currentDestination?.route in listOf(
        Screen.Home.route,
        Screen.Library.route,
        Screen.Mey.route
    )

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar(
                    containerColor = ZBoostColors.BgSurface,
                    contentColor = ZBoostColors.TextPrimary,
                    tonalElevation = 0.dp
                ) {
                    val items = listOf(
                        Triple(Screen.Home, Icons.Default.Home, R.string.nav_home),
                        Triple(Screen.Library, Icons.Default.LibraryBooks, R.string.nav_library),
                        Triple(Screen.Mey, Icons.Default.AutoAwesome, R.string.nav_mey)
                    )
                    items.forEach { (screen, icon, labelRes) ->
                        val selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true
                        NavigationBarItem(
                            selected = selected,
                            onClick = {
                                navController.navigate(screen.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = {
                                Icon(
                                    imageVector = icon,
                                    contentDescription = null,
                                    tint = if (selected) ZBoostColors.AccentVolt else ZBoostColors.TextTertiary
                                )
                            },
                            label = {
                                Text(
                                    text = stringResource(labelRes),
                                    style = ZBoostTextStyles.Label,
                                    color = if (selected) ZBoostColors.AccentVolt else ZBoostColors.TextTertiary
                                )
                            },
                            colors = NavigationBarItemDefaults.colors(
                                indicatorColor = ZBoostColors.AccentVoltDim
                            )
                        )
                    }
                }
            }
        },
        containerColor = ZBoostColors.BgBase
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = startDestination,
            modifier = Modifier.padding(padding)
        ) {
            composable(Screen.Onboarding.route) {
                OnboardingScreen(
                    onFinished = {
                        navController.navigate(Screen.Home.route) {
                            popUpTo(Screen.Onboarding.route) { inclusive = true }
                        }
                    }
                )
            }
            composable(Screen.Home.route) {
                HomeScreen(
                    onSettingsClick = { navController.navigate(Screen.Settings.route) },
                    onGameClick = { pkg -> navController.navigate(Screen.GameDetail.createRoute(pkg)) }
                )
            }
            composable(Screen.Library.route) {
                LibraryScreen(
                    onGameClick = { pkg -> navController.navigate(Screen.GameDetail.createRoute(pkg)) }
                )
            }
            composable(Screen.Mey.route) {
                MeyScreen()
            }
            composable(Screen.Settings.route) {
                SettingsScreen(
                    onBack = { navController.popBackStack() },
                    onAutoKillClick = { navController.navigate(Screen.AutoKill.route) }
                )
            }
            composable(Screen.GameDetail.route) { backStackEntry ->
                val packageName = backStackEntry.arguments?.getString("packageName") ?: ""
                GameDetailScreen(
                    packageName = packageName,
                    onBack = { navController.popBackStack() }
                )
            }
            composable(Screen.AutoKill.route) {
                // Placeholder for AutoKill screen - implemented in Settings for now
                SettingsScreen(
                    onBack = { navController.popBackStack() },
                    onAutoKillClick = {}
                )
            }
        }
    }
}
