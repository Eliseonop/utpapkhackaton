package com.utp.hackaton.core.informacion
//
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ReportProblem
import androidx.compose.material.icons.filled.Upcoming
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.utp.hackaton.core.AppRoute
import com.utp.hackaton.core.home.QuickAccessCard
import com.utp.hackaton.core.home.QuickAccessItem
import com.utp.hackaton.core.informacion.partidos.PartidosScreen
import com.utp.hackaton.ui.theme.AppColors

@Composable
fun InformacionContent(
    navController: NavHostController
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        AccessSection(navController)
        PartidosScreen(navController)
    }
}

@Composable
fun AccessSection(nav: NavHostController) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = "Info Rápida",
            style = MaterialTheme.typography.titleLarge.copy(
                fontWeight = FontWeight.Bold,
                color = AppColors.textPrimary
            ),
            modifier = Modifier.padding(bottom = 12.dp)
        )

        val quickAccessItems = listOf(
            QuickAccessItem("Avanzado", Icons.Default.Upcoming) {
                nav.navigate(AppRoute.InfoAvanzadoRoute.route) {
                    launchSingleTop = true
                    restoreState = true
                }
            },
            QuickAccessItem("Multas Electorales", Icons.Default.ReportProblem) {
                nav.navigate(AppRoute.InfoMultasRoute.route) {
                    launchSingleTop = true
                    restoreState = true
                }
            },
//            QuickAccessItem("Avanzado", Icons.Default.Upcoming) {
//                nav.navigate(AppRoute.InfoAvanzadoRoute.route) {
//                    launchSingleTop = true
//                    restoreState = true
//                }
//            },
//            QuickAccessItem("Planes", Icons.Default.Description) {
//                nav.navigate(AppRoute.PlanesRoute.route) {
//                    launchSingleTop = true
//                    restoreState = true
//                }
//            }
        )

        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            quickAccessItems.chunked(2).forEach { rowItems ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    rowItems.forEach { item ->
                        QuickAccessCard(
                            item = item,
                            modifier = Modifier.weight(1f),
                            onClick = item.onClick
                        )
                    }
                }
            }
        }
    }
}