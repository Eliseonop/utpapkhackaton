package com.utp.hackaton.data.db.entity


import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "logos")
data class LogoEntity(
    @PrimaryKey val fileName: String,
    val bytes: ByteArray
)
