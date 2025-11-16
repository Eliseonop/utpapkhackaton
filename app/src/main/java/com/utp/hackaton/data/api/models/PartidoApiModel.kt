package com.utp.hackaton.data.api.models

import com.utp.hackaton.data.db.entity.PartidoEntity


data class PartidoApiModel(
    val partido: String,
    val candidato_favorito: String,
    val ideologia: String,
    val propuestas_principales: List<String>,
    val logo: String
) {
    fun toEntity(): PartidoEntity {
        return PartidoEntity(
            partido = partido,
            candidato_favorito = candidato_favorito,
            ideologia = ideologia,
            propuestas_principales = propuestas_principales,
            logo = logo
        )
    }
}
