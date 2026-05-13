package com.ansisociety.app.ui.nav

sealed class NavRoutes(val route: String) {

    // ── Auth ──
    data object Login    : NavRoutes("login")
    data object Register : NavRoutes("register")

    // ── Usuario ──
    data object Home        : NavRoutes("home")
    data object Gad7        : NavRoutes("gad7")
    data object Gad7Result  : NavRoutes("gad7_result")
    data object Gad7History : NavRoutes("gad7_history")
    data object Diary       : NavRoutes("diary")
    data object DiaryEntry  : NavRoutes("diary_entry")
    data object Forum       : NavRoutes("forum")
    data object ForumPost   : NavRoutes("forum_post")
    data object NewPost     : NavRoutes("new_post")
    data object Media       : NavRoutes("media")
    data object VideoPlayer : NavRoutes("video_player")
    data object Breathing   : NavRoutes("breathing")
    data object Profile     : NavRoutes("profile")
    data object Achievements: NavRoutes("achievements")

    // ── Administrador ──
    data object AdminHome       : NavRoutes("admin_home")
    data object AdminUploadMedia: NavRoutes("admin_upload_media")
    data object AdminManagePosts: NavRoutes("admin_manage_posts")
    data object AdminReports    : NavRoutes("admin_reports")
}