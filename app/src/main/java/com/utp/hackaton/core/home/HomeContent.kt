//package com.utp.hackaton.core.home
//
//import androidx.compose.foundation.layout.Arrangement
//import androidx.compose.foundation.layout.Box
//import androidx.compose.foundation.layout.Column
//import androidx.compose.foundation.layout.Row
//import androidx.compose.foundation.layout.Spacer
//import androidx.compose.foundation.layout.fillMaxSize
//import androidx.compose.foundation.layout.fillMaxWidth
//import androidx.compose.foundation.layout.height
//import androidx.compose.foundation.layout.padding
//import androidx.compose.foundation.shape.RoundedCornerShape
//import androidx.compose.material.icons.Icons
//import androidx.compose.material.icons.filled.CalendarMonth
//import androidx.compose.material.icons.filled.Home
//import androidx.compose.material3.Button
//import androidx.compose.material3.ButtonDefaults
//import androidx.compose.material3.Card
//import androidx.compose.material3.CardDefaults
//import androidx.compose.material3.MaterialTheme
//import androidx.compose.material3.Text
//import androidx.compose.runtime.Composable
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.graphics.Color
//import androidx.compose.ui.text.font.FontWeight
//import androidx.compose.ui.unit.dp
//import androidx.navigation.NavHostController
//import com.utp.hackaton.core.utils.NavigableRoute
//import com.utp.hackaton.core.utils.NavigableScreen
//import com.utp.hackaton.ui.theme.AppColors
//
//import androidx.compose.material.icons.filled.Info
//import androidx.compose.material.icons.filled.Person
//import androidx.compose.material3.Icon
//import androidx.compose.ui.Alignment
//import com.utp.hackaton.core.AppRoute
//import com.utp.hackaton.core.calendario.CalendarioScreen
//
//@Composable
//fun HomeContent(
//    nav:NavHostController
//) {
//    val allRoutes = listOf(
//        NavigableRoute(
//            route = AppRoute.HomeMainRoute.route,
//            name = "Inicio",
//            content = { nav -> HomeMainScreen(nav) },
//            icon = { Icon(Icons.Default.Home, contentDescription = "Inicio") }
//        ),
//        NavigableRoute(
//            route = AppRoute.CalendarMainRoute.route,
//            name = "Calendario",
//            content = { nav -> CalendarioScreen(nav) },
//            icon = { Icon(Icons.Default.CalendarMonth, contentDescription = "Calendario") }
//        )
//    )
//
//    NavigableScreen(
//        headerTitle = "Bienvenido Peruano Informado",
//        routes = allRoutes,
//        drawerRoutes = listOf(allRoutes[0]),
//        startRoute = AppRoute.HomeMainRoute.route,
//    )
//}
//
//@Composable
//fun HomeDetailScreen(navController: NavHostController) {
//    Box(
//        modifier = Modifier.fillMaxSize(),
//        contentAlignment = Alignment.Center
//    ) {
//        Column(horizontalAlignment = Alignment.CenterHorizontally) {
//            Text("Pantalla Detalle", style = MaterialTheme.typography.headlineMedium)
//            Spacer(modifier = Modifier.height(16.dp))
//            Button(onClick = { navController.navigate("home_profile") }) {
//                Text("Ir a Perfil")
//            }
//        }
//    }
//}
//
//@Composable
//fun HomeProfileScreen(navController: NavHostController) {
//    Box(
//        modifier = Modifier.fillMaxSize(),
//        contentAlignment = Alignment.Center
//    ) {
//        Column(horizontalAlignment = Alignment.CenterHorizontally) {
//            Text("Pantalla Perfil", style = MaterialTheme.typography.headlineMedium)
//            Spacer(modifier = Modifier.height(16.dp))
//            Button(onClick = { navController.navigate("home_main") }) {
//                Text("Volver a Principal")
//            }
//        }
//    }
//}
//
//
