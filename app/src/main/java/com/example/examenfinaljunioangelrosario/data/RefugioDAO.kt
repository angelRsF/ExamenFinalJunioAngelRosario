package com.example.examenfinaljunioangelrosario.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.examenfinaljunioangelrosario.Model.Refugio

@Dao
interface RefugioDAO {
    @Insert
    fun insertRefugio(refugio: Refugio)

    @Update
    fun updateRefugio(refugio:Refugio)

    @Query("DELETE FROM Refugio WHERE id=:Id ")
    suspend fun deleteRefugio(Id:Int)

    @Query("SELECT * FROM Refugio ORDER BY nombre DESC")
    fun getAllRefugios():List<Refugio>

    @Query("SELECT * FROM Refugio WHERE id=:Id")
    fun getRefugioById(Id: Int): Refugio?


}