package com.utp.hackaton.core.informacion.partidos

import android.graphics.drawable.Drawable
import android.widget.ImageView
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.ReportProblem
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.utp.hackaton.core.AppRoute
import com.utp.hackaton.core.home.HomeViewModel
import com.utp.hackaton.core.home.QuickAccessCard
import com.utp.hackaton.core.home.QuickAccessItem
import com.utp.hackaton.ui.theme.AppColors

// -------------------------------------------------------------
// MAIN SCREEN - usa el ViewModel que ya tiene isLoading y partidos
// -------------------------------------------------------------
@Composable
fun PartidosScreen(
    navController: NavHostController,
    viewModel: PartidosViewModel = hiltViewModel()
) {
    val partidos by viewModel.partidos.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    var searchText by remember { mutableStateOf("") }

    Column(

    ) {

        OutlinedTextField(
            value = searchText,
            onValueChange = {
                searchText = it
                viewModel.updateSearch(it)
            },
            label = { Text("Buscar partido", fontSize = 16.sp) },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        if (isLoading) {
            SkeletonList()
        } else {
            val filtered = if (searchText.isBlank()) partidos else partidos.filter {
                it.partido.contains(searchText, ignoreCase = true)
            }

            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(filtered) { partido ->
                    ExpandableCard(partido)
                }
            }
        }
    }
}

@Composable
fun SkeletonList() {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        repeat(6) { SkeletonItem() }
    }
}

@Composable
fun SkeletonItem() {
    Card(
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier
            .fillMaxWidth()
            .height(84.dp),
        colors = CardDefaults.cardColors(containerColor = AppColors.surface)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            // Bloques grises simulando contenido
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(52.dp)
                        .background(AppColors.textTertiary)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Box(
                        modifier = Modifier
                            .width(180.dp)
                            .height(18.dp)
                            .background(AppColors.textTertiary)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Box(
                        modifier = Modifier
                            .width(120.dp)
                            .height(14.dp)
                            .background(AppColors.textTertiary)
                    )
                }
            }
        }
    }
}

@Composable
fun ExpandableCard(partido: PartidoUi) {
    var expanded by remember { mutableStateOf(false) }
    val context = LocalContext.current

    // Extrae solo el nombre del archivo
    val logoFileName = remember(partido.logoFile) {
        partido.logoFile.substringAfterLast("/")
    }

    Card(
        shape = RoundedCornerShape(14.dp),
        modifier = Modifier
            .fillMaxWidth()
            .animateContentSize()
            .clickable { expanded = !expanded },
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            Row(verticalAlignment = Alignment.CenterVertically) {

                // ImageView + assets
                AndroidView(
                    factory = { ctx ->
                        ImageView(ctx).apply {
                            layoutParams = android.view.ViewGroup.LayoutParams(
                                dpToPx(50, ctx),
                                dpToPx(50, ctx)
                            )
                            // inicial
                            loadFromAssets(logoFileName)
                        }
                    },
                    update = { img ->
                        img.loadFromAssets(logoFileName)
                    },
                    modifier = Modifier.size(50.dp)
                )

                Spacer(Modifier.width(12.dp))

                Column {
                    Text(partido.partido, fontSize = 18.sp, color = AppColors.textPrimary)
                    Text(partido.ideologia, fontSize = 14.sp, color = AppColors.textTertiary)
                }
            }

            if (expanded) {
                Spacer(Modifier.height(12.dp))
                Text("Candidato favorito: ${partido.candidatoFavorito}", fontSize = 14.sp)

                Spacer(Modifier.height(8.dp))
                Text("Propuestas principales:")

                partido.propuestas.forEach {
                    Text("- $it", fontSize = 13.sp, color = AppColors.textTertiary)
                }
            }
        }
    }
}


fun dpToPx(dp: Int, context: android.content.Context): Int {
    return (dp * context.resources.displayMetrics.density).toInt()
}

fun ImageView.loadFromAssets(fileName: String) {
    try {
        val input = context.assets.open("logos/$fileName")
        val drawable = Drawable.createFromStream(input, null)
        this.setImageDrawable(drawable)
    } catch (e: Exception) {
        e.printStackTrace()

        try {
            val input = context.assets.open(fileName)
            val drawable = Drawable.createFromStream(input, null)
            this.setImageDrawable(drawable)
        } catch (ignored: Exception) {
            // deja el ImageView vacío
        }
    }
}
@Composable
fun QuickAccessSection(nav: NavHostController, viewModel: HomeViewModel) {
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

            QuickAccessItem("Calendario Electoral", Icons.Default.DateRange) {
                nav.navigate(AppRoute.HomeCalendarRoute.route) {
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
//            QuickAccessItem("Candidatos y Planes", Icons.Default.Person) {
//            },
//            QuickAccessItem("Soy Miembro de Mesa", Icons.Default.Badge) {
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