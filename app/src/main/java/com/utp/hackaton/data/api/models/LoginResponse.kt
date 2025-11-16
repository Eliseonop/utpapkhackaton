package com.utp.hackaton.data.api.models

import com.utp.hackaton.data.db.entity.UserRole
import com.utp.hackaton.data.db.entity.UsuarioEntity

data class LoginResponse(
    val message: String,
    val usuario: UsuarioRemoto
)

data class UsuarioRemoto(
    val _id: String,
    val name: String,
    val email: String,
    val password: String,
    val role: String
) {
    fun toEntity(): UsuarioEntity {
        return UsuarioEntity(
            id = 0,
            name = name,
            role = UserRole.valueOf(role),
            email = email,
            password = password
        )
    }
}

