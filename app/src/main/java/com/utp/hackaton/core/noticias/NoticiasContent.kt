//package com.utp.hackaton.core.noticias
//
//import androidx.compose.material.icons.Icons
//import androidx.compose.material.icons.filled.Home
//import androidx.compose.runtime.Composable
//import androidx.navigation.NavHostController
//import com.utp.hackaton.core.AppRoute
//import com.utp.hackaton.core.utils.NavigableRoute
//import com.utp.hackaton.core.utils.NavigableScreen
//
//@Composable
//fun NoticiasContent(
//    navController: NavHostController
//) {
//    NavigableScreen(
//        headerTitle = "Noticias",
//        routes = listOf(
//            NavigableRoute(
//                route = AppRoute.ComercioRoute.route,
//                name = "Principal",
//                content = { nav -> ComercioScreen(nav) },
//                icon = { androidx.compose.material3.Icon(Icons.Default.Home, contentDescription = "Principal") }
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
//        startRoute = AppRoute.ComercioRoute.route
//    )
//}