package com.utp.hackaton.core.home

import android.content.Context
import android.content.res.AssetFileDescriptor
import android.util.Log
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class VideoRepository @Inject constructor(
    @ApplicationContext private val context: Context
) {
    suspend fun getVideoDescriptor(): AssetFileDescriptor? = withContext(Dispatchers.IO) {
        Log.d("VideoRepo", "=== INICIO CARGA VIDEO ===")
        try {
            val assetManager = context.assets
            Log.d("VideoRepo", "AssetManager obtenido")

            val assetList = assetManager.list("") ?: emptyArray()
            Log.d("VideoRepo", "Archivos en assets raíz (${assetList.size}): ${assetList.joinToString()}")

            val videoExists = assetList.contains("vota.mp4")
            Log.d("VideoRepo", "¿vota.mp4 existe? $videoExists")

            if (!videoExists) {
                Log.e("VideoRepo", "ERROR: vota.mp4 NO encontrado en assets")
                return@withContext null
            }

            val descriptor = assetManager.openFd("vota.mp4")
            Log.d("VideoRepo", "✓ Video cargado - Length: ${descriptor.length}, StartOffset: ${descriptor.startOffset}")
            descriptor
        } catch (e: Exception) {
            Log.e("VideoRepo", "ERROR al cargar video: ${e.message}", e)
            e.printStackTrace()
            null
        }
    }

    fun getVideoUri(): String {
        val uri = "asset:///vota.mp4"
        Log.d("VideoRepo", "URI del video: $uri")
        return uri
    }
}