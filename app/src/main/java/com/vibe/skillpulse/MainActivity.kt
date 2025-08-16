package com.vibe.skillpulse

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.vibe.skillpulse.navigation.Screen
import com.vibe.skillpulse.ui.screens.chat.AiChatScreen
import com.vibe.skillpulse.ui.screens.course.CourseDetailScreen
import com.vibe.skillpulse.ui.screens.gamification.GamificationScreen
import com.vibe.skillpulse.ui.screens.home.HomeScreen
import com.vibe.skillpulse.ui.screens.leaderboard.LeaderboardScreen
import com.vibe.skillpulse.ui.screens.learning.LearningRecommendationsScreen
import com.vibe.skillpulse.ui.screens.login.LoginScreen
import com.vibe.skillpulse.ui.screens.onboarding.OnboardingScreen
import com.vibe.skillpulse.ui.screens.profile.ProfileScreen
import com.vibe.skillpulse.ui.screens.progress.ProgressTrackingScreen
import com.vibe.skillpulse.ui.screens.splash.SplashScreen
import com.vibe.skillpulse.ui.theme.*
import com.vibe.skillpulse.ui.viewmodels.AuthViewModel
import androidx.hilt.navigation.compose.hiltViewModel
import dagger.hilt.android.AndroidEntryPoint
import androidx.compose.runtime.collectAsState
import dagger.hilt.android.EntryPointAccessors
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val themeManager = rememberThemeManager(this)
            val isDarkTheme by themeManager.isDarkTheme.collectAsState(initial = true)
            
            SkillPulseTheme(isDarkTheme = isDarkTheme) {
                ProvideThemeColors(isDarkTheme = isDarkTheme) {
                    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                        SkillPulseApp(
                            modifier = Modifier.padding(innerPadding),
                            themeManager = themeManager,
                            isDarkTheme = isDarkTheme
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun SkillPulseApp(
    modifier: Modifier = Modifier,
    themeManager: ThemeManager,
    isDarkTheme: Boolean,
    authViewModel: AuthViewModel = hiltViewModel()
) {
    val navController = rememberNavController()
    val coroutineScope = rememberCoroutineScope()
    
    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route,
        modifier = modifier
    ) {
        composable(Screen.Splash.route) {
            SplashScreen(
                onNavigateToLogin = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                }
            )
        }
        
        composable(Screen.Login.route) {
            LoginScreen(
                onNavigateToOnboarding = {
                    navController.navigate(Screen.Onboarding.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                },
                onContinueAsGuest = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                }
            )
        }
        
        composable(Screen.Onboarding.route) {
            OnboardingScreen(
                onNavigateToHome = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Onboarding.route) { inclusive = true }
                    }
                }
            )
        }
        
        composable(Screen.Home.route) {
            HomeScreen(
                onNavigateToLearning = {
                    navController.navigate(Screen.LearningRecommendations.route)
                },
                onNavigateToLeaderboard = {
                    navController.navigate(Screen.Leaderboard.route)
                },
                onNavigateToGamification = {
                    navController.navigate(Screen.Gamification.route)
                },
                onNavigateToProfile = {
                    navController.navigate(Screen.Profile.route)
                },
                onNavigateToAiChat = {
                    navController.navigate(Screen.AiChat.route)
                }
            )
        }
        
        composable(Screen.LearningRecommendations.route) {
            LearningRecommendationsScreen(
                onNavigateToCourseDetail = { courseId ->
                    navController.navigate(Screen.CourseDetail.createRoute(courseId))
                },
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
        
        composable(
            route = Screen.CourseDetail.route,
            arguments = listOf(
                navArgument("courseId") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val courseId = backStackEntry.arguments?.getString("courseId") ?: ""
            CourseDetailScreen(
                courseId = courseId,
                onNavigateBack = {
                    navController.popBackStack()
                },
                onStartCourse = { courseId ->
                    // TODO: Navigate to course learning interface
                    navController.popBackStack()
                }
            )
        }
        
        composable(Screen.Leaderboard.route) {
            LeaderboardScreen(
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
        
        composable(Screen.Gamification.route) {
            GamificationScreen(
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
        
        composable(Screen.Profile.route) {
            ProfileScreen(
                onNavigateBack = {
                    navController.popBackStack()
                },
                themeManager = themeManager
            )
        }
        
        composable(Screen.AiChat.route) {
            AiChatScreen(
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
        
        composable(Screen.ProgressTracking.route) {
            ProgressTrackingScreen(
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}