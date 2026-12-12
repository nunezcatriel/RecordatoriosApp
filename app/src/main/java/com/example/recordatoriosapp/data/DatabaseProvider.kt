package com.example.recordatoriosapp.data

import android.content.Context
import androidx.room.Room

object DatabaseProvider {

    @Volatile
    private var INSTANCE: RecordatoriosDatabase? = null

    fun getDatabase(context: Context): RecordatoriosDatabase {
        return INSTANCE ?: synchronized(this) {
            val instance = Room.databaseBuilder(
                context.applicationContext,
                RecordatoriosDatabase::class.java,
                "recordatorios_db"
            ).build()

            INSTANCE = instance
            instance
        }
    }
}