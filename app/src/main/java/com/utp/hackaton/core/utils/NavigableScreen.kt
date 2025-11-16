package com.utp.hackaton.core.utils

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import kotlinx.coroutines.launch

data class NavigableRoute(
    val route: String,
    val name: String,
    val icon: @Composable () -> Unit,
    val content: @Composable (NavHostController) -> Unit
)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NavigableScreen(
    routes: List<NavigableRoute>,
    drawerRoutes: List<NavigableRoute> = routes,
    startRoute: String,
    headerTitle: String = "App",
    onExternalNavigation: ((String) -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val navHostController = rememberNavController()
    val currentBackStackEntry by navHostController.currentBackStackEntryAsState()
    val currentRoute = currentBackStackEntry?.destination?.route ?: startRoute
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val showNavigation = drawerRoutes.size > 1

    LaunchedEffect(currentRoute) {
        onExternalNavigation?.invoke(currentRoute)
    }

    if (showNavigation) {
        ModalNavigationDrawer(
            drawerState = drawerState,
            gesturesEnabled = false,
            drawerContent = {
                ModalDrawerSheet {
                    Spacer(Modifier.height(16.dp))
                    drawerRoutes.forEach { route ->
                        NavigationDrawerItem(
                            icon = route.icon,
                            label = { Text(route.name) },
                            selected = currentRoute == route.route,
                            onClick = {
                                navHostController.navigate(route.route) {
                                    popUpTo(startRoute) { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                                scope.launch { drawerState.close() }
                            },
                            modifier = Modifier.padding(horizontal = 12.dp)
                        )
                    }
                }
            },
            modifier = modifier
        ) {
            Scaffold(
                topBar = {
                    TopAppBar(
                        title = { Text(headerTitle) },
                        navigationIcon = {
                            IconButton(onClick = { scope.launch { drawerState.open() } }) {
                                Icon(Icons.Default.Menu, contentDescription = "Menú")
                            }
                        }
                    )
                }
            ) { paddingValues ->
                Box(modifier = Modifier.fillMaxSize().padding(paddingValues)) {
                    NavHost(navController = navHostController, startDestination = startRoute) {
                        routes.forEach { route ->
                            composable(route.route) { route.content(navHostController) }
                        }
                    }
                }
            }
        }
    } else {
        Scaffold(
            topBar = { TopAppBar(title = { Text(headerTitle) }) },
            modifier = modifier
        ) { paddingValues ->
            Box(modifier = Modifier.fillMaxSize().padding(paddingValues)) {
                NavHost(navController = navHostController, startDestination = startRoute) {
                    routes.forEach { route ->
                        composable(route.route) { route.content(navHostController) }
                    }
                }
            }
        }
    }
}