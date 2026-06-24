package com.example.examenfinaljunioangelrosario.Model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "Refugio")
data class Refugio (
    @PrimaryKey(autoGenerate = true)
    var id: Int = 0,
    @ColumnInfo(name = "nombre")
    var nombre: String = "",
    @ColumnInfo(name = "direccion")
    var direccion: String = "",
    @ColumnInfo(name="tipo", defaultValue = "Interior")
    var tipo: String = "",
    @ColumnInfo(name = "aforoMaximo", )
    var aforoMaximo: Int = 0,
    @ColumnInfo(name = "ocupacionActual", )
    var ocupacionActual: Int = 0,
    @ColumnInfo(name = "abierto", )
    var abierto : Boolean,
    @ColumnInfo(name = "fotoUri", )
    var fotoUri: String?,
    @ColumnInfo(name = "latitud", )
    var latitud: Double?,
    @ColumnInfo(name = "longitud", )
    var longitud: Double?
)