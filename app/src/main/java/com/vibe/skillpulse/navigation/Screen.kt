package com.vibe.skillpulse.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Login : Screen("login")
    object Onboarding : Screen("onboarding")
    object Home : Screen("home")
    object LearningRecommendations : Screen("learning_recommendations")
    object CourseDetail : Screen("course_detail/{courseId}") {
        fun createRoute(courseId: String) = "course_detail/$courseId"
    }
    object Gamification : Screen("gamification")
    object Leaderboard : Screen("leaderboard")
    object ProgressTracking : Screen("progress_tracking")
    object Profile : Screen("profile")
    object AiChat : Screen("ai_chat")
}

