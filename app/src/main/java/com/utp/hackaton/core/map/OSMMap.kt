package com.utp.hackaton.core.map

import android.Manifest
import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.drawable.BitmapDrawable
import androidx.compose.foundation.layout.Box
import androidx.core.content.ContextCompat
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.rememberMultiplePermissionsState
import com.utp.hackaton.R
import org.osmdroid.config.Configuration
import org.osmdroid.util.BoundingBox
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Marker
import org.osmdroid.views.overlay.mylocation.GpsMyLocationProvider
import org.osmdroid.views.overlay.mylocation.MyLocationNewOverlay

@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun OSMMap(
    modifier: Modifier = Modifier,
    triggerNearestLocations: Boolean = false,
    onLocationShown: () -> Unit = {},
    viewModel: MapViewModel
) {
    val context = LocalContext.current
    var currentMarker by remember { mutableStateOf<Marker?>(null) }
    var votingMarkers by remember { mutableStateOf<List<Marker>>(emptyList()) }

    val locationPermissions = rememberMultiplePermissionsState(
        permissions = listOf(
            Manifest.permission.ACCESS_FINE_LOCATION,
            Manifest.permission.ACCESS_COARSE_LOCATION
        )
    )

    DisposableEffect(Unit) {
        Configuration.getInstance().userAgentValue = context.packageName
        onDispose { }
    }

    val mapView = remember {
        MapView(context).apply {
            setMultiTouchControls(true)
            controller.setZoom(15.0)
            controller.setCenter(GeoPoint(-12.0464, -77.0428))
            minZoomLevel = 8.0
            maxZoomLevel = 19.0
            setUseDataConnection(true)
        }
    }

    val locationOverlay = remember {
        MyLocationNewOverlay(GpsMyLocationProvider(context), mapView).apply {
            enableMyLocation()
        }
    }

    DisposableEffect(locationOverlay) {
        onDispose {
            locationOverlay.disableMyLocation()
        }
    }

    LaunchedEffect(Unit) {
        if (!locationPermissions.allPermissionsGranted) {
            locationPermissions.launchMultiplePermissionRequest()
        }
    }

    LaunchedEffect(locationPermissions.allPermissionsGranted) {
        if (locationPermissions.allPermissionsGranted) {
            locationOverlay.enableMyLocation()

            var attempts = 0
            while (locationOverlay.myLocation == null && attempts < 30) {
                kotlinx.coroutines.delay(300)
                attempts++
            }

            locationOverlay.myLocation?.let { myLocation ->
                mapView.controller.animateTo(myLocation, 17.0, 1000)

                currentMarker?.let { mapView.overlays.remove(it) }

                val marker = Marker(mapView).apply {
                    position = myLocation
                    setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
                    title = "Mi ubicación"
                    icon = BitmapDrawable(
                        context.resources,
                        resizeDrawable(context, R.drawable.dibujo, 90, 90)
                    )
                }
                mapView.overlays.add(marker)
                currentMarker = marker
                mapView.invalidate()

                viewModel.cacheUserLocation(myLocation)
            }
        }
    }

    LaunchedEffect(Unit) {
        val cached = viewModel.getCachedNearest()
        val cachedLocation = viewModel.getCachedUserLocation()

        if (cached.isNotEmpty() && cachedLocation != null) {
            currentMarker?.let { mapView.overlays.remove(it) }
            votingMarkers.forEach { mapView.overlays.remove(it) }

            val marker = Marker(mapView).apply {
                position = cachedLocation
                setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
                title = "Mi ubicación"
                icon = BitmapDrawable(
                    context.resources,
                    resizeDrawable(context, R.drawable.dibujo, 90, 90)
                )
            }
            mapView.overlays.add(marker)
            currentMarker = marker

            val newMarkers = cached.mapIndexed { index, local ->
                Marker(mapView).apply {
                    position = GeoPoint(local.latitud, local.longitud)
                    setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
                    title = "${index + 1}. ${local.nombre}"
                    snippet = "${local.direccion}\n${local.distrito}"
                    icon = BitmapDrawable(
                        context.resources,
                        resizeDrawable(context, R.drawable.urna, 80, 80)
                    )
                }
            }

            newMarkers.forEach { mapView.overlays.add(it) }
            votingMarkers = newMarkers

            val allPoints = listOf(cachedLocation) + cached.map { GeoPoint(it.latitud, it.longitud) }
            if (allPoints.size >= 2) {
                val boundingBox = BoundingBox.fromGeoPoints(allPoints)
                mapView.zoomToBoundingBox(boundingBox, true, 200)
            }
            mapView.invalidate()
        }
    }

    LaunchedEffect(triggerNearestLocations, locationPermissions.allPermissionsGranted) {
        if (triggerNearestLocations && locationPermissions.allPermissionsGranted) {
            viewModel.setNearestLoading(true)
            locationOverlay.enableMyLocation()

            var attempts = 0
            while (locationOverlay.myLocation == null && attempts < 30) {
                kotlinx.coroutines.delay(300)
                attempts++
            }

            val myLocation = locationOverlay.myLocation
            if (myLocation == null) {
                viewModel.setNearestLoading(false)
                onLocationShown()
                return@LaunchedEffect
            }

            currentMarker?.let { mapView.overlays.remove(it) }
            votingMarkers.forEach { mapView.overlays.remove(it) }

            val marker = Marker(mapView).apply {
                position = myLocation
                setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
                title = "Mi ubicación"
                icon = BitmapDrawable(
                    context.resources,
                    resizeDrawable(context, R.drawable.dibujo, 90, 90)
                )
            }
            mapView.overlays.add(marker)
            currentMarker = marker

            val nearest = viewModel.getNearest(myLocation, 5)

            if (nearest.isEmpty()) {
                viewModel.setNearestLoading(false)
                onLocationShown()
                return@LaunchedEffect
            }

            val newMarkers = nearest.mapIndexed { index, local ->
                Marker(mapView).apply {
                    position = GeoPoint(local.latitud, local.longitud)
                    setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
                    title = "${index + 1}. ${local.nombre}"
                    snippet = "${local.direccion}\n${local.distrito}"
                    icon = BitmapDrawable(
                        context.resources,
                        resizeDrawable(context, R.drawable.urna, 80, 80)
                    )
                }
            }

            newMarkers.forEach { mapView.overlays.add(it) }
            votingMarkers = newMarkers

            val allPoints = listOf(myLocation) + nearest.map { GeoPoint(it.latitud, it.longitud) }
            if (allPoints.size >= 2) {
                val boundingBox = BoundingBox.fromGeoPoints(allPoints)
                mapView.zoomToBoundingBox(boundingBox, true, 200)
            }

            mapView.invalidate()
            viewModel.setNearestLoading(false)
            onLocationShown()
        } else if (triggerNearestLocations && !locationPermissions.allPermissionsGranted) {
            locationPermissions.launchMultiplePermissionRequest()
        }
    }

    Box(modifier = modifier.fillMaxSize()) {
        AndroidView(
            factory = { mapView },
            modifier = Modifier.fillMaxSize()
        )

        FloatingActionButton(
            onClick = {
                if (locationPermissions.allPermissionsGranted) {
                    locationOverlay.myLocation?.let { loc ->
                        mapView.controller.animateTo(loc, 17.0, 1000)
                    }
                } else {
                    locationPermissions.launchMultiplePermissionRequest()
                }
            },
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
        ) {
            Icon(Icons.Default.MyLocation, contentDescription = "Mi ubicación")
        }
    }
}

fun resizeDrawable(context: Context, drawableRes: Int, width: Int, height: Int): Bitmap {
    val drawable = ContextCompat.getDrawable(context, drawableRes)!!
    val bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
    val canvas = Canvas(bitmap)
    drawable.setBounds(0, 0, canvas.width, canvas.height)
    drawable.draw(canvas)
    return bitmap
}