package com.example.appmovil.modelos

// ✅ ESTA ES LA LÍNEA QUE TE FALTABA PARA QUE NO SALGA ERROR:
import com.google.gson.annotations.SerializedName

data class Producto(
    // 🟢 IZQUIERDA: Nombre en tu PHP (Base de Datos) -> DERECHA: Nombre en tu App (Kotlin)

    @SerializedName("idProducto")   // PHP manda "idProducto"
    val id_producto: Int,           // Kotlin usa "id_producto"

    @SerializedName("Nombre")       // PHP manda "Nombre"
    val nombre: String,

    @SerializedName("PrecioVenta")  // PHP manda "PrecioVenta"
    val precio_venta: Double,

    @SerializedName("Descripcion")  // PHP manda "Descripcion"
    val descripcion: String?,

    @SerializedName("idCategoria")  // PHP manda "idCategoria"
    val id_categoria: Int,

    @SerializedName("Imagen")   // PHP manda "RutaImagen"
    val Imagen: String?,            // Kotlin usa "Imagen" (Para que coincida con tu Adapter)

    @SerializedName("Stock")        // PHP manda "Stock"
    val stock: Int?,
    @SerializedName("Estado")
    val estado: Int?


)