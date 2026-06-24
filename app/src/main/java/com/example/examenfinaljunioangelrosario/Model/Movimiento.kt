package com.example.examenfinaljunioangelrosario.Model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(tableName = "Movimiento", foreignKeys = [
    ForeignKey(
        entity = Refugio::class,
        parentColumns = ["id"],
        childColumns = ["refugioId"],
        onDelete = ForeignKey.CASCADE,
        onUpdate = ForeignKey.CASCADE
    )])
data class Movimiento(
    @PrimaryKey(autoGenerate = true)
    var id: Int = 0,
    @ColumnInfo(name = "fechaHOra")
    var fechaHora: Long = 0,
    @ColumnInfo(name="tipo", defaultValue = "ENTRADA")
    var tipo: String = "",
    @ColumnInfo(name = "numerpoPersonas")
    var numeroPersonas: Int = 0,
    @ColumnInfo(name = "refugioId")
    var refugioId: Long = 0,

)