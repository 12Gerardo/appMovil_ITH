package com.example.appmovil.modelos

data class RespuestaLogin(
    val success: Boolean,
    val message: String? = null,
    val alias: String? = null,
    val nombre_completo: String? = null,
    val rol: String? = null,
    val id_usuario: Int? = null,
    val email : String? = null
)