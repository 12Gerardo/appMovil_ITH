package com.example.appmovil.modelos

data class Usuario(
    val id_usuario: Int,
    val nombre: String,
    val apellidos: String,
    val matricula: String,
    val email: String,
    val nombre_usuario: String,
    val rol: String,
    val id_carrera: Int,
    val carrera_nombre: String
)