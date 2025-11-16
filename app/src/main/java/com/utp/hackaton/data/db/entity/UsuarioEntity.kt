package com.utp.hackaton.data.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "usuarios")
data class UsuarioEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val role: UserRole,
    val email: String,
    val password: String
)

enum class UserRole {
    CLIENTE,
    EMPRESA,
    ADMIN
}