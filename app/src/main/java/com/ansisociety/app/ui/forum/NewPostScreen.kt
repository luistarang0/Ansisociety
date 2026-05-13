package com.ansisociety.app.ui.forum

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.ansisociety.app.ui.nav.NavRoutes

@Composable
fun NewPostScreen(navController: NavController) {
    // El formulario de nueva publicación está integrado en ForumPostScreen
    navController.navigate(NavRoutes.ForumPost.route) {
        popUpTo(NavRoutes.Forum.route)
    }
}