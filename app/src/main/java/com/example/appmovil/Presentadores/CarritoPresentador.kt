package com.example.appmovil.presentadores

import android.content.Context
import com.example.appmovil.contratos.ContratoCarrito
import com.example.appmovil.modelos.CarritoModelo
<<<<<<< HEAD
=======
import com.google.gson.Gson
>>>>>>> 218c30587a8796e917c7662cff8392c1298ea632

class CarritoPresentador(
    private val vista: ContratoCarrito.Vista,
    private val context: Context
) : ContratoCarrito.Presentador {

    private val modelo: ContratoCarrito.Modelo = CarritoModelo(context)
<<<<<<< HEAD

    override fun cargarCarrito() {
        // 1. Obtenemos datos del modelo
        val listaProductos = modelo.obtenerCarrito()

        // 2. Se los mandamos a la vista (¡OJO: Es mostrarCarrito, no cargarCarrito!)
        vista.mostrarCarrito(listaProductos)

        // 3. Calculamos el total y actualizamos la vista
=======
    private val gson = Gson()

    override fun cargarCarrito() {
        val list = modelo.obtenerCarrito()
        vista.cargarCarrito(list)
>>>>>>> 218c30587a8796e917c7662cff8392c1298ea632
        calcularTotal()
    }

    override fun actualizarCantidad(productoId: Int, nuevaCantidad: Int) {
        modelo.actualizarProductoCarrito(productoId, nuevaCantidad)
<<<<<<< HEAD
        // Recargamos para ver los cambios de precio/cantidad
        cargarCarrito()
=======
        cargarCarrito()
        vista.mostrarMensaje("Cantidad actualizada")
>>>>>>> 218c30587a8796e917c7662cff8392c1298ea632
    }

    override fun eliminarProducto(productoId: Int) {
        modelo.eliminarProductoCarrito(productoId)
        cargarCarrito()
        vista.mostrarMensaje("Producto eliminado")
    }

<<<<<<< HEAD
=======
    override fun calcularTotal() {
        val list = modelo.obtenerCarrito()
        val total = list.sumOf { it.subtotal }
        vista.actualizarTotal(total)
    }

>>>>>>> 218c30587a8796e917c7662cff8392c1298ea632
    override fun realizarPedido() {
        val productos = modelo.obtenerCarrito()

        if (productos.isEmpty()) {
<<<<<<< HEAD
            vista.mostrarError("El carrito está vacío")
            return
        }

        // Aquí iría tu lógica de enviar a BD (API)
        // Por ahora simulamos éxito:

        modelo.limpiarCarrito() // Borramos datos
        vista.mostrarPedidoRealizado() // Avisamos a la vista
    }

    // ❌ QUITE EL 'override' PORQUE ESTO ES INTERNO, NO DEL CONTRATO
    private fun calcularTotal() {
        val lista = modelo.obtenerCarrito()
        val total = lista.sumOf { it.subtotal }
        vista.actualizarTotal(total)
=======
            vista.mostrarMensaje("El carrito está vacío")
            return
        }

        // Por ahora solo limpiamos el carrito (simulación)
        modelo.limpiarCarrito()
        vista.cargarCarrito(emptyList())
        vista.actualizarTotal(0.0)
        vista.mostrarMensaje("Pedido realizado correctamente")
>>>>>>> 218c30587a8796e917c7662cff8392c1298ea632
    }
}