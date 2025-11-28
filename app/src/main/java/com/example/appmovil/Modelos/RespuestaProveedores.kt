package com.example.appmovil.modelos

data class RespuestaProveedores(
    val success: Boolean,
    val message: String,
    val data: DataProveedores?
)

data class DataProveedores(
    val proveedores: List<Proveedor2>,
    val total: Int
)

data class Proveedor(
    val id_proveedor: Int,
    val nombre_empresa: String,
    val nombre_contacto: String,
    val telefono: String,
    val email: String,
    val direccion: String?,
    val ciudad: String?,
    val estado_proveedor: String,
    val fecha_registro: String
)