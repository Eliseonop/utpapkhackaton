package com.utp.hackaton.core.map

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.utp.hackaton.data.api.ServiceManager
import com.utp.hackaton.data.db.entity.LocationEntity
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import org.osmdroid.util.GeoPoint
import javax.inject.Inject

@HiltViewModel
class MapViewModel @Inject constructor(
    private val serviceManager: ServiceManager
) : ViewModel() {

    private val _locations = MutableStateFlow(MapDataCache.allLocations)
    val locations: StateFlow<List<LocationEntity>> get() = _locations

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> get() = _isLoading

    private val _isNearestLoading = MutableStateFlow(false)
    val isNearestLoading: StateFlow<Boolean> get() = _isNearestLoading

    init {
        if (MapDataCache.allLocations.isEmpty()) {
            getLocations()
        }
    }

    fun getLocations() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val data = serviceManager.fetchLocations()
                _locations.value = data
                MapDataCache.allLocations = data
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun setNearestLoading(value: Boolean) {
        _isNearestLoading.value = value
    }

    fun getNearest(from: GeoPoint, count: Int): List<LocationEntity> {
        val nearest = _locations.value
            .map { it to it.distanceTo(from.latitude, from.longitude) }
            .sortedBy { it.second }
            .take(count)
            .map { it.first }

        MapDataCache.nearestLocations = nearest
        MapDataCache.userLocation = from
        return nearest
    }

    fun cacheUserLocation(location: GeoPoint) {
        MapDataCache.userLocation = location
    }

    fun getCachedNearest() = MapDataCache.nearestLocations
    fun getCachedUserLocation() = MapDataCache.userLocation
}