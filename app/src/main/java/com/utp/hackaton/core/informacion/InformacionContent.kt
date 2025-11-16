//package com.utp.hackaton.core.informacion
//
//import androidx.compose.material.icons.Icons
//import androidx.compose.material.icons.filled.Home
//import androidx.compose.material3.Icon
//import androidx.compose.runtime.Composable
//import androidx.navigation.NavHostController
//import com.utp.hackaton.core.AppRoute
//import com.utp.hackaton.core.informacion.informacion.MultasScreen
//import com.utp.hackaton.core.informacion.partidos.PartidosScreen
//import com.utp.hackaton.core.utils.NavigableRoute
//import com.utp.hackaton.core.utils.NavigableScreen
//
//@Composable
//fun InformacionContent(
//    navController: NavHostController
//) {
//    NavigableScreen(
//        headerTitle = "Informacion",
//        routes = listOf(
//            NavigableRoute(
//                route = AppRoute.InfoPartidosRoute.route,
//                name = "Partidos",
//                content = { nav -> PartidosScreen(nav) },
//                icon = { Icon(Icons.Default.Home, contentDescription = "Principal") }
//            ),
//            NavigableRoute(
//                route = AppRoute.InfoMultasRoute.route,
//                name = "Tengo Multas?",
//                content = { nav -> MultasScreen(nav) },
//                icon = { Icon(Icons.Default.Home, contentDescription = "Principal") }
//            ),
////            NavigableRoute(
////                route = AppRoute.HomeDetailRoute.route,
////                name = "Detalle",
////                content = { nav -> HomeDetailScreen(nav) },
////                icon = { androidx.compose.material3.Icon(Icons.Default.Info, contentDescription = "Detalle") }
////            ),
////            NavigableRoute(
////                route = AppRoute.HomeProfileRoute.route,
////                name = "Perfil",
////                content = { nav -> HomeProfileScreen(nav) },
////                icon = { androidx.compose.material3.Icon(Icons.Default.Person, contentDescription = "Perfil") }
////            )
//        ),
//        startRoute = AppRoute.InfoPartidosRoute.route,
//    )
//}