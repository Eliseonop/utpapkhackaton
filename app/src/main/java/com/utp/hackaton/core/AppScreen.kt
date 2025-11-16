package com.utp.hackaton.core

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.utp.hackaton.ui.theme.AppColors

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppScreen(
    navController: NavHostController,
    content: @Composable (PaddingValues) -> Unit
) {
    val currentBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = currentBackStackEntry?.destination?.route ?: ""

    val selectedTab = when {
        currentRoute.startsWith("home") -> 0
        currentRoute.startsWith("info") -> 1
        currentRoute.startsWith("map") -> 2
        currentRoute.startsWith("news") || currentRoute.startsWith("comercio") -> 3
        else -> 0
    }

    val isMainRoute = currentRoute in listOf("home_main", "info_content", "map_main", "news_main")
    val mainRouteForTab = listOf("home_main", "info_content", "map_main", "news_main")

    Scaffold(
        containerColor = Color.Transparent,
        topBar = {
            if (!isMainRoute) {
                TopAppBar(
                    title = { Text(getTitleForRoute(currentRoute)) },
                    navigationIcon = {
                        IconButton(onClick = {
                            navController.navigate(mainRouteForTab[selectedTab]) {
                                popUpTo(mainRouteForTab[selectedTab]) { inclusive = false }
                            }
                        }) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, "Atrás")
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = AppColors.surface
                    )
                )
            }
        },
        bottomBar = {
            NavigationBar(
                containerColor = AppColors.surface,
                contentColor = AppColors.textPrimary,
//                modifier = Modifier.height(70.dp)
            ) {
                listOf(
                    Triple(0, Icons.Default.Home, "Home"),
                    Triple(1, Icons.Default.Search, "Información"),
                    Triple(2, Icons.Default.Map, "Mapa"),
                    Triple(3, Icons.Default.Newspaper, "Noticias")
                ).forEach { (index, icon, label) ->
                    NavigationBarItem(
                        selected = selectedTab == index,
                        onClick = {
                            navController.navigate(mainRouteForTab[index]) {
                                popUpTo("home_main") { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = {
                            Icon(
                                icon,
                                contentDescription = label,
                                tint = if (selectedTab == index) AppColors.primary else AppColors.iconSecondary,
                                modifier = Modifier.size(if (selectedTab == index) 28.dp else 24.dp)
                            )
                        },
                        label = {
                            Text(
                                label,
                                color = if (selectedTab == index) AppColors.primary else AppColors.textTertiary,
                                fontSize = 12.sp,
                                fontWeight = if (selectedTab == index) FontWeight.Bold else FontWeight.Normal
                            )
                        },
                        colors = NavigationBarItemDefaults.colors(
                            indicatorColor = AppColors.surfaceVariant
                        )
                    )
                }
            }
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(AppColors.atmosphericGradient)
                .padding(paddingValues)
        ) {
            content(paddingValues)
        }
    }
}

private fun getTitleForRoute(route: String): String = when(route) {
    "home_calendar" -> "Calendario"
    "home_legal" -> "Politicas de Sufragio"
    "map_local" -> "Elegir Local de Votación"
    "info_avanzado" -> "Busqueda Avanzada"
    "info_multas" -> "Mis Multas"
    "comercio" -> "Comercio"
    else -> "Detalles"
}