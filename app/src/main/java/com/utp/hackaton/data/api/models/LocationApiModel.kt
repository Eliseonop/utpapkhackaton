package com.utp.hackaton.data.api.models

import com.utp.hackaton.data.db.entity.LocationEntity

data class LocationApiModel(
    val nombre: String,
    val direccion: String,
    val distrito: String,
    val latitud: Double,
    val longitud: Double
){
   fun toEntity(): LocationEntity {
        return LocationEntity(
            nombre = nombre,
            direccion = direccion,
            distrito = distrito,
            latitud = latitud,
            longitud = longitud
        )
    }
}
