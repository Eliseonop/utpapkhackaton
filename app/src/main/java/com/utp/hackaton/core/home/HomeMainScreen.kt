package com.utp.hackaton.core.home

import android.view.ViewGroup
import android.widget.FrameLayout
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView
import androidx.navigation.NavHostController
import com.utp.hackaton.R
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
fun HomeMainScreen(
    nav: NavHostController,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        item { ElectionHeaderCard() }
        item { QuickAccessSection(nav, viewModel) }
        item { ElectoralNewsSection(nav, viewModel) }
    }

    if (uiState.showVideoDialog && uiState.videoDescriptor != null) {
        VideoDialog(
            videoPath = "vota.mp4",
            title = "Cómo Votar",
            onDismiss = { viewModel.hideVideoDialog() }
        )
    }

    if (uiState.showCedulaDialog) {
        VideoDialog(
            videoPath = "cedula.mp4",
            title = "Cédula de Votación",
            onDismiss = { viewModel.hideCedulaVideoDialog() }
        )
    }
}

@Composable
fun ElectionHeaderCard() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(150.dp),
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
            QuickAccessItem("Políticas de Seguridad", Icons.Default.Security) {
                nav.navigate(AppRoute.HomeLegalRoute.route) {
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

@Composable
fun ElectoralNewsSection(nav: NavHostController, viewModel: HomeViewModel) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Información Electoral",
            style = MaterialTheme.typography.titleLarge.copy(
                fontWeight = FontWeight.Bold,
                color = AppColors.textPrimary
            )
        )

//        VideoCard(
//            title = "Multas Electorales",
//            onClick = {
//                nav.navigate(AppRoute.HomeMultasRoute.route) {
//                    launchSingleTop = true
//                    restoreState = true
//                }
//            }
//        )

        VideoCard(
            title = "Cómo Votar",
            onClick = { viewModel.showVideoDialog() }
        )

        ImageCard(
            imageRes = R.drawable.voto_valido,
            title = "Voto Válido",
            onClick = { }
        )

        VideoCard(
            title = "Cédula de Votación",
            onClick = { viewModel.showCedulaVideoDialog() }
        )
    }
}

@Composable
fun ImageCard(imageRes: Int, title: String, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = AppColors.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Image(
                painter = painterResource(id = imageRes),
                contentDescription = title,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 200.dp), // altura mínima para que no quede aplastada
                contentScale = ContentScale.FillWidth
            )

//            Text(
//                text = title,
//                style = MaterialTheme.typography.titleMedium.copy(
//                    fontWeight = FontWeight.SemiBold,
//                    color = AppColors.textPrimary
//                ),
//                modifier = Modifier.padding(16.dp)
//            )
        }
    }
}

@Composable
fun VideoCard(title: String, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = AppColors.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.PlayCircle,
                contentDescription = "Reproducir",
                tint = AppColors.primary,
                modifier = Modifier.size(48.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.SemiBold,
                    color = AppColors.textPrimary
                )
            )
        }
    }
}

@Composable
fun VideoDialog(
    videoPath: String,
    title: String,
    onDismiss: () -> Unit
) {
    val context = LocalContext.current
    val exoPlayer = remember {
        ExoPlayer.Builder(context).build().apply {
            setMediaItem(MediaItem.fromUri("asset:///$videoPath"))
            prepare()
            playWhenReady = true
            repeatMode = Player.REPEAT_MODE_OFF
            setPlaybackSpeed(0.95f)
        }
    }

    DisposableEffect(Unit) {
        onDispose { exoPlayer.release() }
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth(0.95f)
                .fillMaxHeight(0.7f),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.Black)
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleLarge.copy(
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        ),
                        modifier = Modifier.padding(start = 8.dp)
                    )
                    IconButton(onClick = onDismiss) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Cerrar",
                            tint = Color.White
                        )
                    }
                }

                AndroidView(
                    factory = { ctx ->
                        PlayerView(ctx).apply {
                            player = exoPlayer
                            useController = true
                            layoutParams = FrameLayout.LayoutParams(
                                ViewGroup.LayoutParams.MATCH_PARENT,
                                ViewGroup.LayoutParams.MATCH_PARENT
                            )
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                )
            }
        }
    }
}