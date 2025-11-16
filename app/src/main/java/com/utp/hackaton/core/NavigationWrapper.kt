package com.utp.hackaton.core

import androidx.activity.ComponentActivity
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.utp.hackaton.core.informacion.informacion.MultasScreen
//import com.utp.hackaton.core.home.HomeDetailScreen
import com.utp.hackaton.core.home.HomeMainScreen
//import com.utp.hackaton.core.home.HomeProfileScreen
//import com.utp.hackaton.core.map.MapContent
import com.utp.hackaton.core.map.ElegirLocalDeVotacionScreen
import com.utp.hackaton.core.noticias.ComercioScreen
import com.utp.hackaton.core.login.LoginScreen
//import com.utp.hackaton.core.informacion.InformacionContent
import com.utp.hackaton.core.calendario.CalendarioScreen
import com.utp.hackaton.core.informacion.partidos.PartidosScreen
import com.utp.hackaton.core.map.MapScreen
import kotlinx.serialization.Serializable

@Composable
fun NavigationWrapper(activity: ComponentActivity) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = AppRoute.HomeMainRoute.route) {
        composable(AppRoute.LoginRoute.route) {
            LoginScreen(navController = navController)
        }
        //HOME
        composable(AppRoute.HomeMainRoute.route) {
            AppScreen(navController = navController) { _ ->
                HomeMainScreen(navController)
            }
        }
        composable(AppRoute.CalendarMainRoute.route) {
            AppScreen(navController = navController) { _ ->
                CalendarioScreen(navController)
            }
        }
//        composable(AppRoute.HomeDetailRoute.route) {
//            AppScreen(navController = navController) { _ ->
////                HomeDetailScreen(navController)
//            }
//        }
//        composable(AppRoute.HomeProfileRoute.route) {
//            AppScreen(navController = navController) { _ ->
////                HomeProfileScreen(navController)
//            }
//        }

//        composable(AppRoute.InfoMainRoute.route) {
//            AppScreen(navController = navController) { _ ->
//                InformacionContent(navController)
//            }
//        }
        //INFORMACION
        composable(AppRoute.InfoMultasRoute.route) {
            AppScreen(navController = navController) { _ ->
                MultasScreen(navController)
            }
        }

        composable(AppRoute.InfoPartidosRoute.route) {
            AppScreen(navController = navController) { _ ->
                PartidosScreen(navController)
            }
        }
        //MAPA
        composable(AppRoute.MapMainRoute.route) {
            AppScreen(navController = navController) { _ ->
                MapScreen(navController)
            }
        }
        composable(AppRoute.MapLocalRoute.route) {
            AppScreen(navController = navController) { _ ->
                ElegirLocalDeVotacionScreen(navController)
            }
        }

        //NOTICIAS
        composable(AppRoute.ComercioRoute.route) {
            AppScreen(navController = navController) { _ ->
                ComercioScreen(navController)
            }
        }
    }
}

@Serializable
sealed class AppRoute(val route: String) {
    @Serializable
    object LoginRoute : AppRoute("login")

    @Serializable
    object HomeMainRoute : AppRoute("home_main")

    @Serializable
    object HomeDetailRoute : AppRoute("home_detail")

    @Serializable
    object HomeProfileRoute : AppRoute("home_profile")

    @Serializable
    object MapMainRoute : AppRoute("map_main")

    @Serializable
    object MapLocalRoute : AppRoute("map_local")

    @Serializable
    object CalendarMainRoute : AppRoute("home_calendar")

    //    @Serializable object InfoMainRoute : AppRoute("info_main")
    @Serializable
    object InfoPartidosRoute : AppRoute("info_partidos")

    @Serializable
    object InfoMultasRoute : AppRoute("info_multas")

    @Serializable
    object ComercioRoute : AppRoute("news_main")
}