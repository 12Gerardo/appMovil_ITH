package com.example.appmovil.modelos

import android.content.Context
import com.example.appmovil.util.SharedPrefManager
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class ProductosModelo(private val context: Context) {
    private val gson = Gson()

    fun obtenerProductos(callback: (List<Producto>?) -> Unit) {
<<<<<<< HEAD
        
=======
        // Datos de ejemplo para fallback
>>>>>>> 218c30587a8796e917c7662cff8392c1298ea632
        val productosEjemplo = listOf(
            Producto(
                id_producto = 1,
                nombre = "Café Americano",
<<<<<<< HEAD
                precio_venta = 15.00,
                descripcion = "Café americano 300ml",
                id_categoria = 1,
                Imagen = "cafe",
                stock = 50,
                estado = 1 // ✅ Agregado
=======
                descripcion = "Café americano 300ml",
                precio_venta = 15.00,
                stock = 50,
                imagen_url = null,
                disponible = "si",
                id_categoria = 1,
                categoria_nombre = "Bebidas Calientes"
>>>>>>> 218c30587a8796e917c7662cff8392c1298ea632
            ),
            Producto(
                id_producto = 2,
                nombre = "Torta de Jamón",
<<<<<<< HEAD
                precio_venta = 35.00,
                descripcion = "Torta con jamón y queso",
                id_categoria = 4,
                Imagen = "torta",
                stock = 20,
                estado = 1 // ✅ Agregado
=======
                descripcion = "Torta con jamón y queso",
                precio_venta = 35.00,
                stock = 20,
                imagen_url = null,
                disponible = "si",
                id_categoria = 4,
                categoria_nombre = "Desayunos"
>>>>>>> 218c30587a8796e917c7662cff8392c1298ea632
            )
        )

        callback(productosEjemplo)
    }

    fun guardarEnCarrito(producto: Producto, cantidad: Int) {
        SharedPrefManager.addToCart(context, producto, cantidad)
    }

    // Opcional: Guardar productos en cache
    fun guardarProductosCache(productos: List<Producto>) {
        val sharedPref = context.getSharedPreferences("productos_cache", Context.MODE_PRIVATE)
        val json = gson.toJson(productos)
        sharedPref.edit().putString("cached_products", json).apply()
    }

    // Opcional: Obtener productos del cache
    fun obtenerProductosCache(): List<Producto>? {
        val sharedPref = context.getSharedPreferences("productos_cache", Context.MODE_PRIVATE)
        val json = sharedPref.getString("cached_products", null)
        return if (json != null) {
            val type = object : TypeToken<List<Producto>>() {}.type
            gson.fromJson(json, type)
        } else {
            null
        }
    }
}