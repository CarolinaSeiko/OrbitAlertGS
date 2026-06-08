package com.CarolinaSophiaKevin.orbitalert.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.CarolinaSophiaKevin.orbitalert.ui.screens.AboutScreen
import com.CarolinaSophiaKevin.orbitalert.ui.screens.EstadoDetailScreen
import com.CarolinaSophiaKevin.orbitalert.ui.screens.HomeScreen
import com.CarolinaSophiaKevin.orbitalert.ui.screens.IntroScreen
import com.CarolinaSophiaKevin.orbitalert.ui.screens.LoginScreen
import com.CarolinaSophiaKevin.orbitalert.ui.screens.RegiaoDetailScreen
import com.CarolinaSophiaKevin.orbitalert.ui.screens.RegiaoListScreen
import com.CarolinaSophiaKevin.orbitalert.ui.screens.SplashScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = SplashRoute
    ) {
        composable<SplashRoute> {
            SplashScreen(
                onNavigateToIntro = {
                    navController.navigate(IntroRoute) {
                        popUpTo(SplashRoute) {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable<IntroRoute> {
            IntroScreen(
                onBackClick = {
                    navController.popBackStack()
                },
                onFinishClick = {
                    navController.navigate(LoginRoute)
                }
            )
        }

        composable<LoginRoute> {
            LoginScreen(
                onLoginClick = { email ->
                    navController.navigate(HomeRoute(email = email)) {
                        popUpTo(LoginRoute) {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable<HomeRoute> { backStackEntry ->
            val args = backStackEntry.toRoute<HomeRoute>()

            HomeScreen(
                email = args.email,
                onRegioesClick = {
                    navController.navigate(RegiaoListRoute)
                },
                onAboutClick = {
                    navController.navigate(AboutRoute)
                }
            )
        }

        composable<RegiaoListRoute> {
            RegiaoListScreen(
                onBackClick = {
                    navController.popBackStack()
                },
                onRegiaoClick = { regiao ->
                    navController.navigate(
                        RegiaoDetailRoute(regiaoId = regiao.id)
                    )
                }
            )
        }

        composable<RegiaoDetailRoute> { backStackEntry ->
            val args = backStackEntry.toRoute<RegiaoDetailRoute>()

            RegiaoDetailScreen(
                regiaoId = args.regiaoId,
                onBackClick = {
                    navController.popBackStack()
                },
                onEstadoClick = { estado ->
                    navController.navigate(
                        EstadoDetailRoute(estadoId = estado.id)
                    )
                }
            )
        }

        composable<EstadoDetailRoute> { backStackEntry ->
            val args = backStackEntry.toRoute<EstadoDetailRoute>()

            EstadoDetailScreen(
                estadoId = args.estadoId,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable<AboutRoute> {
            AboutScreen(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}