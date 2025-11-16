package com.utp.hackaton.data.api


import android.content.Context
import android.graphics.drawable.Drawable
import android.util.Log
import android.widget.ImageView
import com.utp.hackaton.data.api.models.EventApiModel
import com.utp.hackaton.data.api.models.LocationApiModel
import com.utp.hackaton.data.api.models.LoginRequest
import com.utp.hackaton.data.db.dao.EventDao
import com.utp.hackaton.data.db.dao.LocationDao
import com.utp.hackaton.data.db.dao.LogoDao
import com.utp.hackaton.data.db.dao.PartidoDao
import com.utp.hackaton.data.db.dao.UsuarioDao
import com.utp.hackaton.data.db.entity.EventEntity
import com.utp.hackaton.data.db.entity.LocationEntity
import com.utp.hackaton.data.db.entity.LogoEntity
import com.utp.hackaton.data.db.entity.PartidoEntity
import com.utp.hackaton.data.db.entity.UsuarioEntity
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ServiceManager @Inject constructor(
    @ApplicationContext val context: Context,
    private val api: ServiceApi,
    private val usuarioDao: UsuarioDao,
    private val eventDao: EventDao,
    private val locationDao: LocationDao,
    private val partidoDao: PartidoDao,
    private val logoDao: LogoDao,
) {

    init {

        preloadLogos()
    }

    private fun preloadLogos() {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val assetManager = context.assets
                val files = assetManager.list("logos") ?: emptyArray()

                val logos = files.map { fileName ->
                    val bytes = assetManager.open("logos/$fileName").readBytes()
                    LogoEntity(
                        fileName = fileName,
                        bytes = bytes
                    )
                }
                logoDao.insertAll(logos)
                Log.d("ServiceManager", "Logos cargados: ${logos.size}")
            } catch (e: Exception) {
                Log.e("ServiceManager", "Error precargando logos: $e")
            }
        }
    }

    suspend fun login(email: String, password: String): UsuarioEntity {
        Log.d("ServiceManager", "login: $email, $password")

        val response = api.login(LoginRequest(email, password))
        val entity = response.usuario.toEntity()

        usuarioDao.insert(entity)

        return entity
    }


    suspend fun fetchEvents(): List<EventEntity> {
        return try {
            val apiEvents = api.getEvents()
            val entities = apiEvents.map { it.toEntity() }
            eventDao.insertAll(entities)
            entities
        } catch (e: Exception) {
            Log.e("ServiceManager", "fetchEvents error, BD fallback: $e")
            eventDao.getAll()
        }
    }

    suspend fun getLogoBytes(fileName: String): ByteArray? {
        return logoDao.getLogo(fileName)?.bytes
    }
    suspend fun fetchLocations(): List<LocationEntity> {
        return try {
            val apiLocations = api.getLocations()
            val entities = apiLocations.map { it.toEntity() }

            locationDao.insertAll(entities)
            entities
        } catch (e: Exception) {
            Log.e("ServiceManager", "Error fetchLocations, usando BD local: $e")
            locationDao.getAll()
        }
    }


    fun ImageView.loadFromAssets(fileName: String) {
        val input = context.assets.open("logos/$fileName")
        val drawable = Drawable.createFromStream(input, null)
        this.setImageDrawable(drawable)
    }

    suspend fun fetchPartidos(): List<PartidoEntity> {
        return try {
            val apiPartidos = api.getPartidos()
            val entities = apiPartidos.map { it.toEntity() }

            partidoDao.insertAll(entities)
            entities
        } catch (e: Exception) {
            Log.e("ServiceManager", "fetchPartidos error, BD fallback: $e")
            partidoDao.getAll()
        }
    }

}
