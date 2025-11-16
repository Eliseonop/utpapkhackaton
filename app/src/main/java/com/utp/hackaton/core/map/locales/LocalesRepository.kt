//package com.utp.hackaton.core.map.locales
//
//
//import android.content.Context
//import dagger.hilt.android.qualifiers.ApplicationContext
//import kotlinx.coroutines.Dispatchers
//import kotlinx.coroutines.withContext
//import kotlinx.serialization.json.Json
//import javax.inject.Inject
//import javax.inject.Singleton
//
//@Singleton
//class LocalesRepository @Inject constructor(
//    @ApplicationContext private val context: Context
//) {
//    private var cache: List<LocalVotacion>? = null
//
//    suspend fun getLocales(): List<LocalVotacion> {
//        // Si ya se cargó antes → devolver cache
//        cache?.let { return it }
//
//        return withContext(Dispatchers.IO) {
//            val jsonString =
//                context.assets.open("locales_votacion.json").bufferedReader().use { it.readText() }
//
//            val locales =
//                Json { ignoreUnknownKeys = true }.decodeFromString<List<LocalVotacion>>(jsonString)
//
//            cache = locales
//            locales
//        }
//    }
//}
