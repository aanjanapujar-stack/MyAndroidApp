package com.manekelsa.navigation

sealed class Route(val path: String) {
    data object Splash : Route("splash")
    data object Login : Route("login")
    data object Onboarding : Route("onboarding")
    data object Home : Route("home")
    data object RegisterWorker : Route("register_worker?workerId={workerId}") {
        fun create(workerId: String? = null) = if (workerId == null) "register_worker" else "register_worker?workerId=$workerId"
    }
    data object Details : Route("details/{workerId}") {
        fun create(workerId: String) = "details/$workerId"
    }
    data object Profile : Route("profile")
    data object Admin : Route("admin")
}
