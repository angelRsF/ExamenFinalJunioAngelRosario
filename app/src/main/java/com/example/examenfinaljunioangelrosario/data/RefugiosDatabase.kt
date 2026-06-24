package com.example.examenfinaljunioangelrosario.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.examenfinaljunioangelrosario.Model.Movimiento
import com.example.examenfinaljunioangelrosario.Model.Refugio

@Database(entities = [Refugio::class, Movimiento::class], version = 1, exportSchema = false)
abstract class RefugiosDatabase : RoomDatabase() {

    abstract fun RefugioDAO(): RefugioDAO
    abstract fun MovimientoDAO(): MovimientoDAO

    companion object {
        private var INSTANCE: RefugiosDatabase? = null
        fun getDatabase(context: Context): RefugiosDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    RefugiosDatabase::class.java,
                    "refugios_db"
                ).allowMainThreadQueries()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }

}