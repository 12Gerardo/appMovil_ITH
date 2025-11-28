package com.example.appmovil.modelos

import com.google.gson.annotations.SerializedName

// 1. La respuesta general del servidor
data class RespuestaLogin(
    val success: Boolean,
    val message: String,
    val data: UsuarioData? // Aquí usamos la clase nueva
)

// 2. ✅ ESTA ES LA CLASE QUE TE FALTABA
// Sirve para guardar los datos del usuario que llegan del PHP
data class UsuarioData(
    @SerializedName("id_usuario") val id_usuario: Int,
    @SerializedName("nombre_completo") val nombre_completo: String,
    @SerializedName("email") val email: String,
    @SerializedName("rol") val rol: String, // Aquí llegará "2" (Admin) o "3" (Estudiante)
    @SerializedName("carrera") val carrera: String,
    @SerializedName("matricula") val matricula: String
)