package com.ansisociety.app.ui.nav

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Article
import androidx.compose.material.icons.outlined.Book
import androidx.compose.material.icons.outlined.Forum
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.ui.graphics.vector.ImageVector

sealed class BottomNavItem(
    val route: String,
    val label: String,
    val icon:  ImageVector
) {
    data object Home    : BottomNavItem(NavRoutes.Home.route,  "Inicio",   Icons.Outlined.Home)
    data object Gad7    : BottomNavItem(NavRoutes.Gad7.route,  "Test",     Icons.Outlined.Article)
    data object Diary   : BottomNavItem(NavRoutes.Diary.route, "Diario",   Icons.Outlined.Book)
    data object Forum   : BottomNavItem(NavRoutes.Forum.route, "Foro",     Icons.Outlined.Forum)
    data object Profile : BottomNavItem(NavRoutes.Profile.route,"Perfil",  Icons.Outlined.Person)
}