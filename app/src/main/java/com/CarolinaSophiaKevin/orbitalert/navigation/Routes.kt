package com.CarolinaSophiaKevin.orbitalert.navigation

import kotlinx.serialization.Serializable

@Serializable
object SplashRoute

@Serializable
object IntroRoute

@Serializable
object LoginRoute

@Serializable
data class HomeRoute(
    val email: String
)

@Serializable
object RegiaoListRoute

@Serializable
data class RegiaoDetailRoute(
    val regiaoId: Int
)

@Serializable
data class EstadoDetailRoute(
    val estadoId: Int
)

@Serializable
object AboutRoute