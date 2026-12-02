package com.example.androidstudiokotlin_doga_parkolohazkezeloalkalmazas

data class Parking(
    val id: Int,
    val plate: String,
    val arrival_time: Int,
    val departure_time: Int,
    val fee: Int
)
