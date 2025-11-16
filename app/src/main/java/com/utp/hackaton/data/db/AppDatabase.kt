package com.utp.hackaton.data.db

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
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

@Database(
    entities = [
        UsuarioEntity::class,
        EventEntity::class,
        LocationEntity::class,
        PartidoEntity::class,
        LogoEntity::class
    ],
    version = 4,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun usuarioDao(): UsuarioDao
    abstract fun eventDao(): EventDao
    abstract fun locationDao(): LocationDao
    abstract fun partidoDao(): PartidoDao
    abstract fun logoDao(): LogoDao
}
