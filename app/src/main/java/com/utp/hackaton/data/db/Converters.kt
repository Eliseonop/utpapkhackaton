package com.utp.hackaton.data.db

import androidx.room.TypeConverter
import com.utp.hackaton.data.db.entity.UserRole

class Converters {
    @TypeConverter
    fun fromRole(role: UserRole): String = role.name

    @TypeConverter
    fun toRole(value: String): UserRole = UserRole.valueOf(value)

    @TypeConverter
    fun fromList(list: List<String>): String {
        return list.joinToString("|")
    }

    @TypeConverter
    fun toList(data: String): List<String> {
        return data.split("|")
    }
}