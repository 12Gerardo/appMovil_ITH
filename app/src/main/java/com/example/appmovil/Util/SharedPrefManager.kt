package com.example.appmovil.util

import android.content.Context
import com.example.appmovil.modelos.Producto
import com.example.appmovil.modelos.ProductoCarrito
import com.example.appmovil.modelos.UsuarioData
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

object SharedPrefManager {
    private const val PREF_NAME = "appmovil_prefs"

    // Llaves de Usuario
    private const val KEY_USER_ID = "key_user_id"
    private const val KEY_USER_NAME = "key_user_name"
    private const val KEY_USER_EMAIL = "key_user_email"
    private const val KEY_USER_ROL = "key_user_rol"
    private const val KEY_USER_CARRERA = "key_user_carrera"
    private const val KEY_USER_MATRICULA = "key_user_matricula"

    // Llaves de Carrito
    private const val KEY_CART = "key_cart"

    // ==========================================
    // 👤 SECCIÓN DE USUARIO (SESIÓN)
    // ==========================================

    fun saveUser(context: Context, user: UsuarioData) {
        val sharedPref = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        val editor = sharedPref.edit()
        editor.putInt(KEY_USER_ID, user.id_usuario)
        editor.putString(KEY_USER_NAME, user.nombre_completo)
        editor.putString(KEY_USER_EMAIL, user.email)
        editor.putString(KEY_USER_ROL, user.rol)
        editor.putString(KEY_USER_CARRERA, user.carrera)
        editor.putString(KEY_USER_MATRICULA, user.matricula)
        editor.apply()
    }

    fun getUserId(context: Context): Int {
        return context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE).getInt(KEY_USER_ID, 0)
    }

    fun getUserName(context: Context): String {
        return context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE).getString(KEY_USER_NAME, "Invitado") ?: "Invitado"
    }

    fun getUserEmail(context: Context): String {
        return context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE).getString(KEY_USER_EMAIL, "----") ?: "----"
    }

    fun getUserRol(context: Context): String {
        return context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE).getString(KEY_USER_ROL, "estudiante") ?: "estudiante"
    }

    fun getUserCarrera(context: Context): String {
        return context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE).getString(KEY_USER_CARRERA, "General") ?: "General"
    }

    fun getUserMatricula(context: Context): String {
        return context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE).getString(KEY_USER_MATRICULA, "----") ?: "----"
    }

    fun logout(context: Context) {
        val sharedPref = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        val editor = sharedPref.edit()
        editor.clear() // Borra todo (usuario y carrito)
        editor.apply()
    }

    // ==========================================
    // 🛒 SECCIÓN DE CARRITO (LO QUE FALTABA)
    // ==========================================

    fun getCart(context: Context): List<ProductoCarrito> {
        val json = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE).getString(KEY_CART, "[]")
        val type = object : TypeToken<List<ProductoCarrito>>() {}.type
        return Gson().fromJson(json, type) ?: emptyList()
    }

    fun addToCart(context: Context, producto: Producto, cantidad: Int) {
        val carrito = getCart(context).toMutableList()
        val index = carrito.indexOfFirst { it.id_producto == producto.id_producto }

        // 1. PRECIO SEGURO (Evita errores si viene 0 o null)
        val precioSeguro = if (producto.precio_venta > 0) producto.precio_venta else 0.0

        // 2. IMAGEN SEGURA (Evita guardar null en el carrito)
        val imagenSegura = producto.Imagen ?: "placeholder"

        if (index != -1) {
            // EL PRODUCTO YA EXISTE -> Actualizamos cantidad e imagen
            val item = carrito[index]
            val nuevaCantidad = item.cantidad + cantidad

            carrito[index] = item.copy(
                cantidad = nuevaCantidad,
                subtotal = item.precio * nuevaCantidad,
                imagen_url = imagenSegura // ✅ Actualizamos la foto por si cambió
            )
        } else {
            // PRODUCTO NUEVO -> Lo creamos
            carrito.add(
                ProductoCarrito(
                    id_producto = producto.id_producto,
                    nombre = producto.nombre,
                    precio = precioSeguro,
                    cantidad = cantidad,
                    imagen_url = imagenSegura, // ✅ Guardamos la foto aquí
                    subtotal = precioSeguro * cantidad
                )
            )
        }
        saveCart(context, carrito)
    }

    // ✅ ESTOS SON LOS MÉTODOS QUE TE DABAN ERROR
    fun updateCartQuantity(context: Context, productoId: Int, nuevaCantidad: Int) {
        val carrito = getCart(context).toMutableList()
        val index = carrito.indexOfFirst { it.id_producto == productoId }

        if (index != -1) {
            if (nuevaCantidad > 0) {
                val item = carrito[index]
                carrito[index] = item.copy(
                    cantidad = nuevaCantidad,
                    subtotal = item.precio * nuevaCantidad
                )
            } else {
                carrito.removeAt(index)
            }
            saveCart(context, carrito)
        }
    }

    fun removeFromCart(context: Context, productoId: Int) {
        val carrito = getCart(context).toMutableList()
        carrito.removeAll { it.id_producto == productoId }
        saveCart(context, carrito)
    }

    fun clearCart(context: Context) {
        context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
            .edit()
            .remove(KEY_CART)
            .apply()
    }

    fun getCartTotal(context: Context): Double {
        return getCart(context).sumOf { it.subtotal }
    }

    fun getCartItemCount(context: Context): Int {
        return getCart(context).sumOf { it.cantidad }
    }

    private fun saveCart(context: Context, carrito: List<ProductoCarrito>) {
        val json = Gson().toJson(carrito)
        context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
            .edit()
            .putString(KEY_CART, json)
            .apply()
    }
}