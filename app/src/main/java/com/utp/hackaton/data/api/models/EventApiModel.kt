package com.utp.hackaton.data.api.models

import com.utp.hackaton.data.db.entity.EventEntity


data class EventApiModel(
    val id: String,
    val titulo: String,
    val descripcion: String,
    val fecha: String? = null,
    val fecha_inicio: String? = null,
    val tipo: String
) {
    fun toEntity(): EventEntity {
        return EventEntity(
            id = id,
            titulo = titulo,
            descripcion = descripcion,
            fecha = fecha,
            fecha_inicio = fecha_inicio,
            tipo = tipo
        )
    }
}
