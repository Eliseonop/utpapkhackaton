package com.utp.hackaton.core.map


import com.utp.hackaton.data.db.entity.LocationEntity
import org.osmdroid.util.GeoPoint

object MapDataCache {
    var nearestLocations: List<LocationEntity> = emptyList()
    var userLocation: GeoPoint? = null
    var allLocations: List<LocationEntity> = emptyList()

    fun clear() {
        nearestLocations = emptyList()
        userLocation = null
    }
}