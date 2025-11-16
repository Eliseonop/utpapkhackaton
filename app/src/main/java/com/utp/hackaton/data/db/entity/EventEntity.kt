package com.utp.hackaton.data.db.entity


import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "events")
data class EventEntity(
    @PrimaryKey val id: String,
    val titulo: String,
    val descripcion: String,
    val fecha: String?,
    val fecha_inicio: String?,
    val tipo: String
)
