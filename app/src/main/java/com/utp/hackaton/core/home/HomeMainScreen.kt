package com.utp.hackaton.core.home


import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.utp.hackaton.core.AppRoute
import com.utp.hackaton.ui.theme.AppColors

data class QuickAccessItem(
    val title: String,
    val icon: ImageVector,
    val onClick: () -> Unit
)

data class NewsItem(
    val title: String,
    val description: String,
    val date: String,
    val onClick: () -> Unit
)

@Composable
fun HomeMainScreen(nav: NavHostController) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        item { ElectionHeaderCard() }
        item { QuickAccessSection(nav) }
        item { ElectoralNewsSection(nav) }
    }
}

@Composable
fun ElectionHeaderCard() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(180.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = AppColors.primary),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Elecciones Generales 2026",
                style = MaterialTheme.typography.headlineMedium.copy(
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = "Toda la información que necesitas para ejercer tu derecho al voto",
                style = MaterialTheme.typography.bodyLarge.copy(color = Color.White.copy(alpha = 0.9f))
            )
        }
    }
}
@Composable
fun QuickAccessSection(nav: NavHostController) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = "Acceso Rápido",
            style = MaterialTheme.typography.titleLarge.copy(
                fontWeight = FontWeight.Bold,
                color = AppColors.textPrimary
            ),
            modifier = Modifier.padding(bottom = 12.dp)
        )

        val quickAccessItems = listOf(
            QuickAccessItem("Mi Lugar de Votación", Icons.Default.LocationOn) {
//                nav.navigate("mi_lugar_votacion")
            },
            QuickAccessItem("Calendario Electoral", Icons.Default.DateRange) {
                nav.navigate(AppRoute.CalendarMainRoute.route){
                    launchSingleTop = true
                    restoreState = true
                }
            },
            QuickAccessItem("Candidatos y Planes", Icons.Default.Person) {
//                nav.navigate("candidatos_planes")
            },
            QuickAccessItem("Soy Miembro de Mesa", Icons.Default.Badge) {
//                nav.navigate("miembro_mesa")
            }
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

@Composable
fun QuickAccessCard(
    item: QuickAccessItem,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier
            .height(120.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = AppColors.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = item.icon,
                contentDescription = item.title,
                tint = AppColors.primary,
                modifier = Modifier.size(32.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = item.title,
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontWeight = FontWeight.SemiBold,
                    color = AppColors.textPrimary
                ),
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )
        }
    }
}


@Composable
fun ElectoralNewsSection(nav: NavHostController) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = AppColors.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Noticias Electorales",
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.Bold,
                        color = AppColors.textPrimary
                    )
                )
                TextButton(onClick = { }) {
                    Text("Ver todas", color = AppColors.primary)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            val newsItems = listOf(
                NewsItem(
                    "ONPE anuncia fechas clave",
                    "Se confirman las fechas para el proceso electoral 2026",
                    "Hace 2 horas"
                ) { },
                NewsItem(
                    "Inscripción de organizaciones políticas",
                    "Plazo para inscripción de nuevos partidos políticos",
                    "Hace 5 horas"
                ) { },
                NewsItem(
                    "Capacitación virtual para miembros de mesa",
                    "Inicia programa de capacitación para miembros de mesa",
                    "Hace 1 día"
                ) { }
            )

            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                newsItems.forEach { news ->
                    NewsItemCard(news)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = AppColors.primary,
                    contentColor = Color.White
                ),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text("Más noticias", fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun NewsItemCard(news: NewsItem) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { news.onClick() },
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = AppColors.background),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = news.title,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.SemiBold,
                    color = AppColors.textPrimary
                )
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = news.description,
                style = MaterialTheme.typography.bodyMedium.copy(color = AppColors.textSecondary)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = news.date,
                style = MaterialTheme.typography.bodySmall.copy(color = AppColors.textTertiary)
            )
        }
    }
}