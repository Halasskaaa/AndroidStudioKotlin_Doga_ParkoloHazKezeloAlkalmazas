package com.example.androidstudiokotlin_doga_parkolohazkezeloalkalmazas

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class ParkingDatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, "parking.db", null, 1) {

        override fun onCreate(db: SQLiteDatabase) {
            db.execSQL(
                """
                    CREATE TABLE parking(
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    plate TEXT NOT NULL,
                    arrival_time INTEGER NOT NULL,
                    departure_time INTEGER NOT NULL,
                    fee INTEGER NOT NULL
                    )
                """.trimIndent()
            )
        }

        override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
            db.execSQL("DROP TABLE IF EXISTS parking")
            onCreate(db)
        }

    fun addCars(plate: String) {
        val values = ContentValues().apply {
            put("plate",plate)
        }

        writableDatabase.insert(
            "parking",
            null,
            values
        )
    }

    fun getAllParking() : List<Parking> {
        val cars = mutableListOf<Parking>()

        val cursor = readableDatabase.rawQuery(
            "SELECT * FROM parking",
            null
        )
        cursor.use {
            while (it.moveToNext()) {
                val parking = Parking(
                    id = it.getInt(it.getColumnIndexOrThrow("id")),
                    plate = it.getString(it.getColumnIndexOrThrow("plate")),
                    arrival_time = it.getInt(it.getColumnIndexOrThrow("arrival_time")),
                    departure_time = it.getInt(it.getColumnIndexOrThrow("departure_time")),
                    fee = it.getInt(it.getColumnIndexOrThrow("fee")),
                )
                cars.add(parking)
            }
        }
        return cars;
    }

    fun deleteParking(id: Int) {
        writableDatabase.delete(
            "parking",
            "if = ?",
            arrayOf(id.toString())
        )
    }

}
