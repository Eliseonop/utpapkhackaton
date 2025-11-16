package com.utp.hackaton.data.db.dao


import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.utp.hackaton.data.db.entity.LogoEntity

@Dao
interface LogoDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(logos: List<LogoEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(logo: LogoEntity)

    @Query("SELECT * FROM logos WHERE fileName = :fileName LIMIT 1")
    suspend fun getLogo(fileName: String): LogoEntity?

    @Query("SELECT * FROM logos")
    suspend fun getAll(): List<LogoEntity>
}
