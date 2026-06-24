package com.example.examenfinaljunioangelrosario.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.examenfinaljunioangelrosario.Model.Movimiento
import com.example.examenfinaljunioangelrosario.Model.Refugio

@Dao
interface MovimientoDAO {
    @Insert
    fun insertMovimiento(movimiento: Movimiento)

    @Query("SELECT * FROM Movimiento WHERE  refugioId = :refugioId")
    fun getMovimientoByRefugio(refugioId: String): Movimiento?
}