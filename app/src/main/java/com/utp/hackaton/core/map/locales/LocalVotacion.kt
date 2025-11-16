//package com.utp.hackaton.core.map.locales
//
//
//import kotlinx.serialization.Serializable
//
//@Serializable
//data class LocalVotacion(
//    val nombre: String,
//    val direccion: String,
//    val distrito: String,
//    val latitud: Double,
//    val longitud: Double
//) {
//    fun distanceTo(lat: Double, lon: Double): Double {
//        val earthRadius = 6371.0
//        val dLat = Math.toRadians(lat - latitud)
//        val dLon = Math.toRadians(lon - longitud)
//        val a =
//            Math.sin(dLat / 2) * Math.sin(dLat / 2) + Math.cos(Math.toRadians(latitud)) * Math.cos(
//                Math.toRadians(lat)
//            ) * Math.sin(dLon / 2) * Math.sin(dLon / 2)
//        val c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a))
//        return earthRadius * c
//    }
//}
//
