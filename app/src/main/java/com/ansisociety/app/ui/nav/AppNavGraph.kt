package com.ansisociety.app.ui.nav

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.ansisociety.app.ui.admin.AdminHomeScreen
import com.ansisociety.app.ui.admin.AdminManagePostsScreen
import com.ansisociety.app.ui.admin.AdminReportsScreen
import com.ansisociety.app.ui.admin.AdminUploadMediaScreen
import com.ansisociety.app.ui.auth.LoginScreen
import com.ansisociety.app.ui.auth.RegisterScreen
import com.ansisociety.app.ui.diary.DiaryEntryScreen
import com.ansisociety.app.ui.diary.DiaryScreen
import com.ansisociety.app.ui.forum.ForumPostScreen
import com.ansisociety.app.ui.forum.ForumScreen
import com.ansisociety.app.ui.forum.NewPostScreen
import com.ansisociety.app.ui.gad7.Gad7HistoryScreen
import com.ansisociety.app.ui.gad7.Gad7ResultScreen
import com.ansisociety.app.ui.gad7.Gad7Screen
import com.ansisociety.app.ui.home.HomeScreen
import com.ansisociety.app.ui.media.BreathingScreen
import com.ansisociety.app.ui.media.MediaScreen
import com.ansisociety.app.ui.media.VideoPlayerScreen
import com.ansisociety.app.ui.profile.AchievementsScreen
import com.ansisociety.app.ui.profile.ProfileScreen

@Composable
fun AppNavGraph(
    navController: NavHostController,
    startDestination: String = NavRoutes.Login.route
) {
    MainScaffold(navController = navController) { paddingModifier ->

        NavHost(
            navController    = navController,
            startDestination = startDestination,
            modifier         = paddingModifier
        ) {

            // ── Auth ──
            composable(NavRoutes.Login.route) {
                LoginScreen(navController = navController)
            }
            composable(NavRoutes.Register.route) {
                RegisterScreen(navController = navController)
            }

            // ── Usuario ──
            composable(NavRoutes.Home.route) {
                HomeScreen(navController = navController)
            }
            composable(NavRoutes.Gad7.route) {
                Gad7Screen(navController = navController)
            }
            composable(NavRoutes.Gad7Result.route) {
                Gad7ResultScreen(navController = navController)
            }
            composable(NavRoutes.Gad7History.route) {
                Gad7HistoryScreen(navController = navController)
            }
            composable(NavRoutes.Diary.route) {
                DiaryScreen(navController = navController)
            }
            composable(NavRoutes.DiaryEntry.route) {
                DiaryEntryScreen(navController = navController)
            }
            composable(NavRoutes.Forum.route) {
                ForumScreen(navController = navController)
            }
            composable(NavRoutes.ForumPost.route) {
                ForumPostScreen(navController = navController)
            }
            composable(NavRoutes.NewPost.route) {
                NewPostScreen(navController = navController)
            }
            composable(NavRoutes.Media.route) {
                MediaScreen(navController = navController)
            }
            composable(NavRoutes.VideoPlayer.route) {
                VideoPlayerScreen(navController = navController)
            }
            composable(NavRoutes.Breathing.route) {
                BreathingScreen(navController = navController)
            }
            composable(NavRoutes.Profile.route) {
                ProfileScreen(navController = navController)
            }
            composable(NavRoutes.Achievements.route) {
                AchievementsScreen(navController = navController)
            }

            // ── Administrador ──
            composable(NavRoutes.AdminHome.route) {
                AdminHomeScreen(navController = navController)
            }
            composable(NavRoutes.AdminUploadMedia.route) {
                AdminUploadMediaScreen(navController = navController)
            }
            composable(NavRoutes.AdminManagePosts.route) {
                AdminManagePostsScreen(navController = navController)
            }
            composable(NavRoutes.AdminReports.route) {
                AdminReportsScreen(navController = navController)
            }
        }
    }
}