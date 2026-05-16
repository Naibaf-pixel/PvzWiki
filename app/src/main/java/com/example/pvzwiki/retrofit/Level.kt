package com.example.pvzwiki.retrofit

data class Level(
    val id: Int,
    val nombre: String,
    val descripcion: String,
    val latitud: Double,
    val longitud: Double,
    val foto: String
)
