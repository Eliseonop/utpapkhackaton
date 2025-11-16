package com.utp.hackaton.core.map

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.utp.hackaton.core.AppRoute

@Composable
fun MapScreen(
    nav: NavHostController,
    viewModel: MapViewModel = hiltViewModel()
) {
    var showNearestLocations by remember { mutableStateOf(false) }
    val isLoading by viewModel.isLoading.collectAsState()
    val isNearestLoading by viewModel.isNearestLoading.collectAsState()

    Surface {
        Box(Modifier.fillMaxSize()) {
            Column {
                OSMMap(
                    modifier = Modifier.weight(1f),
                    triggerNearestLocations = showNearestLocations,
                    onLocationShown = { showNearestLocations = false },
                    viewModel = viewModel
                )

                Row(
                    Modifier
                        .height(180.dp)
                        .padding(16.dp)
                ) {
                    ActionCard(
                        icon = Icons.Default.LocationOn,
                        title = "Cercanos",
                        description = "Punto más cercano",
                        modifier = Modifier.weight(1f)
                    ) {
                        showNearestLocations = true
                    }

                    Spacer(Modifier.width(16.dp))

                    ActionCard(
                        icon = Icons.Default.CheckCircle,
                        title = "Elegir Local",
                        description = "Selecciona tu punto",
                        modifier = Modifier.weight(1f)
                    ) {
                        nav.navigate(AppRoute.MapLocalRoute.route)
                    }
                }
            }

            if (isLoading) {
                MinimalLoader(text = "Cargando locaciones")
            }

            if (isNearestLoading) {
                MinimalLoader(text = "Buscando cercanos")
            }
        }
    }
}

@Composable
fun MinimalLoader(text: String) {
    val infiniteTransition = rememberInfiniteTransition(label = "loader")
    val scale by infiniteTransition.animateFloat(
        initialValue = 0.8f,
        targetValue = 1.2f,
        animationSpec = infiniteRepeatable(
            animation = tween(800, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "scale"
    )

    Box(
        Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.3f)),
        Alignment.Center
    ) {
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(8.dp)
        ) {
            Row(
                Modifier.padding(horizontal = 24.dp, vertical = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    Modifier
                        .size(12.dp)
                        .scale(scale)
                        .background(MaterialTheme.colorScheme.primary, CircleShape)
                )
                Spacer(Modifier.width(12.dp))
                Text(
                    text,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color.Black
                )
            }
        }
    }
}

@Composable
fun ActionCard(
    icon: ImageVector,
    title: String,
    description: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {
    Card(
        modifier = modifier
            .height(120.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                modifier = Modifier.size(40.dp),
                tint = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = title,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = description,
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}