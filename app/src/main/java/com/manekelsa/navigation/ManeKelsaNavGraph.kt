package com.manekelsa.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.NavType
import androidx.navigation.navArgument
import com.manekelsa.ui.screens.AdminScreen
import com.manekelsa.ui.screens.HomeScreen
import com.manekelsa.ui.screens.LoginScreen
import com.manekelsa.ui.screens.OnboardingScreen
import com.manekelsa.ui.screens.ProfileScreen
import com.manekelsa.ui.screens.SplashScreen
import com.manekelsa.ui.screens.WorkerDetailsScreen
import com.manekelsa.ui.screens.WorkerRegistrationScreen
import com.manekelsa.viewmodel.AuthViewModel

@Composable
fun ManeKelsaNavGraph() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Route.Home.path) {
        composable(Route.Splash.path) {
            val authViewModel: AuthViewModel = hiltViewModel()
            SplashScreen(
                authViewModel = authViewModel,
                onLoggedIn = {
                    navController.navigate(Route.Home.path) { popUpTo(Route.Splash.path) { inclusive = true } }
                },
                onLoggedOut = {
                    navController.navigate(Route.Login.path) { popUpTo(Route.Splash.path) { inclusive = true } }
                }
            )
        }
        composable(Route.Login.path) {
            val authViewModel: AuthViewModel = hiltViewModel()
            LoginScreen(
                viewModel = authViewModel,
                onLoggedIn = {
                    navController.navigate(Route.Onboarding.path) { popUpTo(Route.Login.path) { inclusive = true } }
                }
            )
        }
        composable(Route.Onboarding.path) {
            OnboardingScreen(
                onFindWorkers = { navController.navigate(Route.Home.path) },
                onRegisterWorker = { navController.navigate(Route.RegisterWorker.create()) }
            )
        }
        composable(Route.Home.path) {
            HomeScreen(
                onWorkerClick = { navController.navigate(Route.Details.create(it)) },
                onRegisterWorker = { navController.navigate(Route.RegisterWorker.create()) },
                onProfile = { navController.navigate(Route.Profile.path) }
            )
        }
        composable(
            route = Route.RegisterWorker.path,
            arguments = listOf(navArgument("workerId") { type = NavType.StringType; nullable = true; defaultValue = null })
        ) {
            WorkerRegistrationScreen(onDone = { navController.navigate(Route.Home.path) })
        }
        composable(Route.Details.path) {
            WorkerDetailsScreen(
                onBack = { navController.popBackStack() },
                onEdit = { navController.navigate(Route.RegisterWorker.create(it)) },
                onDeleted = { navController.navigate(Route.Home.path) { popUpTo(Route.Home.path) { inclusive = true } } }
            )
        }
        composable(Route.Profile.path) {
            ProfileScreen(
                onLogout = { navController.navigate(Route.Login.path) { popUpTo(0) } },
                onAdmin = { navController.navigate(Route.Admin.path) },
                onRegisterWorker = { navController.navigate(Route.RegisterWorker.create()) }
            )
        }
        composable(Route.Admin.path) {
            AdminScreen(onBack = { navController.popBackStack() })
        }
    }
}

