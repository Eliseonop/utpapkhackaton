package com.utp.hackaton.data.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.utp.hackaton.data.db.Converters

@Entity(tableName = "partidos")
data class PartidoEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val partido: String,
    val candidato_favorito: String,
    val ideologia: String,

    @TypeConverters(Converters::class)
    val propuestas_principales: List<String>,

    val logo: String // nombre del logo en assets
)
