package com.example.appmovil.util

import android.content.Context
<<<<<<< HEAD
import com.example.appmovil.modelos.Producto
import com.example.appmovil.modelos.ProductoCarrito
import com.example.appmovil.modelos.UsuarioData
=======
import android.content.SharedPreferences
import com.example.appmovil.modelos.Producto
import com.example.appmovil.modelos.ProductoCarrito
>>>>>>> 218c30587a8796e917c7662cff8392c1298ea632
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

object SharedPrefManager {
    private const val PREF_NAME = "appmovil_prefs"
<<<<<<< HEAD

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
=======
    private const val KEY_USER_ID = "key_user_id"
    private const val KEY_USER_NAME = "key_user_name"
    private const val KEY_USER_EMAIL = "key_user_email"
    private const val KEY_USER_ROL = "key_user_rol" // NUEVO: para roles
    private const val KEY_CART = "key_cart"

    // ✅ MÉTODOS PARA USER ID - CORREGIDO
    fun getUserId(context: Context): Int {
        val sharedPref = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        return sharedPref.getInt(KEY_USER_ID, 0) // CAMBIADO: de 1 a 0
    }

    fun saveUserId(context: Context, userId: Int) {
        val sharedPref = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        val editor = sharedPref.edit()
        editor.putInt(KEY_USER_ID, userId)
        editor.apply()
    }

    // ✅ MÉTODOS DE INFORMACIÓN DE USUARIO
    fun getUserName(context: Context): String {
        val sharedPref = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        return sharedPref.getString(KEY_USER_NAME, "Usuario") ?: "Usuario"
    }

    fun getUserEmail(context: Context): String {
        val sharedPref = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        return sharedPref.getString(KEY_USER_EMAIL, "usuario@ith.edu.mx") ?: "usuario@ith.edu.mx"
    }

    // ✅ NUEVO: Método para obtener rol
    fun getUserRol(context: Context): String {
        val sharedPref = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        return sharedPref.getString(KEY_USER_ROL, "cliente") ?: "cliente"
    }

    fun saveUserInfo(context: Context, name: String, email: String, userId: Int, rol: String? = null) {
        val sharedPref = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        val editor = sharedPref.edit()
        editor.putString(KEY_USER_NAME, name)
        editor.putString(KEY_USER_EMAIL, email)
        editor.putInt(KEY_USER_ID, userId)
        rol?.let { editor.putString(KEY_USER_ROL, it) }
        editor.apply()
    }

    // ✅ MÉTODOS COMPLETOS DEL CARRITO (sin cambios)
    fun getCart(context: Context): List<ProductoCarrito> {
        val sharedPref = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        val cartJson = sharedPref.getString(KEY_CART, "[]")
        val type = object : TypeToken<List<ProductoCarrito>>() {}.type
        return Gson().fromJson(cartJson, type) ?: emptyList()
    }

    fun addToCart(context: Context, producto: Producto, cantidad: Int) {
        val carritoActual = getCart(context).toMutableList()

        val productoIndex = carritoActual.indexOfFirst { it.id_producto == producto.id_producto }

        if (productoIndex != -1) {
            val productoExistente = carritoActual[productoIndex]
            val nuevaCantidad = productoExistente.cantidad + cantidad
            val nuevoSubtotal = productoExistente.precio * nuevaCantidad

            val productoActualizado = ProductoCarrito(
                id_producto = productoExistente.id_producto,
                nombre = productoExistente.nombre,
                precio = productoExistente.precio,
                cantidad = nuevaCantidad,
                imagen_url = productoExistente.imagen_url,
                subtotal = nuevoSubtotal
            )

            carritoActual[productoIndex] = productoActualizado
        } else {
            val nuevoProducto = ProductoCarrito(
                id_producto = producto.id_producto,
                nombre = producto.nombre,
                precio = producto.precio_venta,
                cantidad = cantidad,
                imagen_url = producto.imagen_url,
                subtotal = producto.precio_venta * cantidad
            )
            carritoActual.add(nuevoProducto)
        }

        saveCart(context, carritoActual)
    }

    fun updateCartQuantity(context: Context, productoId: Int, nuevaCantidad: Int) {
        val carritoActual = getCart(context).toMutableList()
        val productoIndex = carritoActual.indexOfFirst { it.id_producto == productoId }

        if (productoIndex != -1) {
            if (nuevaCantidad > 0) {
                val producto = carritoActual[productoIndex]
                val productoActualizado = ProductoCarrito(
                    id_producto = producto.id_producto,
                    nombre = producto.nombre,
                    precio = producto.precio,
                    cantidad = nuevaCantidad,
                    imagen_url = producto.imagen_url,
                    subtotal = producto.precio * nuevaCantidad
                )
                carritoActual[productoIndex] = productoActualizado
            } else {
                carritoActual.removeAt(productoIndex)
            }
            saveCart(context, carritoActual)
>>>>>>> 218c30587a8796e917c7662cff8392c1298ea632
        }
    }

    fun removeFromCart(context: Context, productoId: Int) {
<<<<<<< HEAD
        val carrito = getCart(context).toMutableList()
        carrito.removeAll { it.id_producto == productoId }
        saveCart(context, carrito)
    }

    fun clearCart(context: Context) {
        context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
            .edit()
            .remove(KEY_CART)
            .apply()
=======
        val carritoActual = getCart(context).toMutableList()
        carritoActual.removeAll { it.id_producto == productoId }
        saveCart(context, carritoActual)
    }

    fun clearCart(context: Context) {
        val sharedPref = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        val editor = sharedPref.edit()
        editor.remove(KEY_CART)
        editor.apply()
    }

    private fun saveCart(context: Context, carrito: List<ProductoCarrito>) {
        val sharedPref = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        val editor = sharedPref.edit()
        val cartJson = Gson().toJson(carrito)
        editor.putString(KEY_CART, cartJson)
        editor.apply()
>>>>>>> 218c30587a8796e917c7662cff8392c1298ea632
    }

    fun getCartTotal(context: Context): Double {
        return getCart(context).sumOf { it.subtotal }
    }

    fun getCartItemCount(context: Context): Int {
        return getCart(context).sumOf { it.cantidad }
    }

<<<<<<< HEAD
    private fun saveCart(context: Context, carrito: List<ProductoCarrito>) {
        val json = Gson().toJson(carrito)
        context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
            .edit()
            .putString(KEY_CART, json)
            .apply()
=======
    // ✅ MÉTODO LOGOUT
    fun logout(context: Context) {
        val sharedPref = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        val editor = sharedPref.edit()
        editor.clear()
        editor.apply()
>>>>>>> 218c30587a8796e917c7662cff8392c1298ea632
    }
}