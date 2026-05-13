package com.ansisociety.app.ui.nav

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.currentBackStackEntryAsState
import com.ansisociety.app.ui.theme.TealBright
import com.ansisociety.app.ui.theme.TealDark
import com.ansisociety.app.ui.theme.TextSecondary

@Composable
fun MainScaffold(
    navController: NavController,
    content: @Composable (Modifier) -> Unit
) {
    val items = listOf(
        BottomNavItem.Home,
        BottomNavItem.Gad7,
        BottomNavItem.Diary,
        BottomNavItem.Forum,
        BottomNavItem.Profile
    )

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    // Rutas donde NO aparece la barra inferior
    val routesWithoutBar = listOf(
        NavRoutes.Login.route,
        NavRoutes.Register.route,
        NavRoutes.AdminHome.route,
        NavRoutes.AdminUploadMedia.route,
        NavRoutes.AdminManagePosts.route,
        NavRoutes.AdminReports.route,
        NavRoutes.VideoPlayer.route,
        NavRoutes.Breathing.route
    )

    val showBottomBar = currentDestination?.route !in routesWithoutBar

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar(
                    containerColor = TealDark,
                    tonalElevation = 0.dp
                ) {
                    items.forEach { item ->
                        val selected = currentDestination
                            ?.hierarchy
                            ?.any { it.route == item.route } == true

                        NavigationBarItem(
                            selected = selected,
                            onClick  = {
                                navController.navigate(item.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState    = true
                                }
                            },
                            icon = {
                                Icon(
                                    imageVector        = item.icon,
                                    contentDescription = item.label
                                )
                            },
                            label = {
                                Text(
                                    text  = item.label,
                                    style = MaterialTheme.typography.labelMedium
                                )
                            },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor   = TealDark,
                                selectedTextColor   = TealBright,
                                unselectedIconColor = TealBright.copy(alpha = 0.6f),
                                unselectedTextColor = TealBright.copy(alpha = 0.6f),
                                indicatorColor      = TealBright
                            )
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        content(Modifier.padding(innerPadding))
    }
}