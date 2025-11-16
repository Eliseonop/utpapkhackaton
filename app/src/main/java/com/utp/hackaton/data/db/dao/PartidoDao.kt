package com.utp.hackaton.data.db.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.utp.hackaton.data.db.entity.PartidoEntity

@Dao
interface PartidoDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(partido: PartidoEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(partidos: List<PartidoEntity>)

    @Query("SELECT * FROM partidos")
    suspend fun getAll(): List<PartidoEntity>

    @Query("DELETE FROM partidos")
    suspend fun clear()
}
