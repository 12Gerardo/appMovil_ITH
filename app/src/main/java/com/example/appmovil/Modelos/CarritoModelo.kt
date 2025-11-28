package com.example.appmovil.modelos

import android.content.Context
import com.example.appmovil.contratos.ContratoCarrito
import com.example.appmovil.util.SharedPrefManager

class CarritoModelo(private val context: Context) : ContratoCarrito.Modelo {

    override fun obtenerCarrito(): List<ProductoCarrito> {
        return SharedPrefManager.getCart(context)
    }

    override fun actualizarProductoCarrito(productoId: Int, nuevaCantidad: Int) {
        SharedPrefManager.updateCartQuantity(context, productoId, nuevaCantidad)
    }

    override fun eliminarProductoCarrito(productoId: Int) {
        SharedPrefManager.removeFromCart(context, productoId)
    }

    override fun limpiarCarrito() {
        SharedPrefManager.clearCart(context)
    }

    // ✅ MÉTODOS ADICIONALES ÚTILES (opcionales)
    fun obtenerTotalCarrito(): Double {
        return SharedPrefManager.getCartTotal(context)
    }

    fun obtenerCantidadTotalProductos(): Int {
        return SharedPrefManager.getCartItemCount(context)
    }

    fun estaVacio(): Boolean {
        return SharedPrefManager.getCart(context).isEmpty()
    }

    fun obtenerProductoPorId(productoId: Int): ProductoCarrito? {
        return SharedPrefManager.getCart(context).find { it.id_producto == productoId }
    }
}