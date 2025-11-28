package com.example.appmovil.Vistas

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.appmovil.R
import com.example.appmovil.contratos.ContratoCarrito
import com.example.appmovil.modelos.ProductoCarrito
import com.example.appmovil.presentadores.CarritoPresentador

class CarritoFragment : Fragment(), ContratoCarrito.Vista {

    private lateinit var presentador: CarritoPresentador
    private lateinit var recycler: RecyclerView
    private lateinit var adapter: CarritoAdapter
    private lateinit var tvTotal: TextView
    private lateinit var tvSubtotal: TextView
    private lateinit var tvServicio: TextView
    private lateinit var btnConfirmar: View
    private lateinit var txtTituloProductos: TextView

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_carrito, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Inicializar presentador
        presentador = CarritoPresentador(this, requireContext())

        // Inicializar TODAS las vistas del XML
        recycler = view.findViewById(R.id.recycler_carrito)
        recycler.layoutManager = LinearLayoutManager(requireContext())

        tvTotal = view.findViewById(R.id.tv_total_pedido)
        tvSubtotal = view.findViewById(R.id.tv_subtotal)
        tvServicio = view.findViewById(R.id.tv_servicio)
        btnConfirmar = view.findViewById(R.id.btn_confirmar_pedido)
        txtTituloProductos = view.findViewById(R.id.txt_titulo_productos)

        adapter = CarritoAdapter(
            productos = emptyList(),
            onCantidadChanged = { id, cantidad ->
                presentador.actualizarCantidad(id, cantidad)
            },
            onEliminar = { id ->
                presentador.eliminarProducto(id)
            }
        )

        recycler.adapter = adapter

        btnConfirmar.setOnClickListener {
            presentador.realizarPedido()
        }

        presentador.cargarCarrito()
    }

    override fun cargarCarrito(productos: List<ProductoCarrito>) {
        adapter.actualizarProductos(productos)

        // Actualizar título según cantidad de productos
        if (productos.isEmpty()) {
            txtTituloProductos.text = "📦 Carrito vacío"
        } else {
            txtTituloProductos.text = "📦 Productos (${productos.size})"
        }
    }

    override fun actualizarTotal(total: Double) {
        val subtotal = total
        val servicio = total * 0.10 // 10% de servicio
        val totalConServicio = total + servicio

        tvSubtotal.text = "$${"%.2f".format(subtotal)}"
        tvServicio.text = "$${"%.2f".format(servicio)}"
        tvTotal.text = "$${"%.2f".format(totalConServicio)}"
    }

    override fun mostrarMensaje(mensaje: String) {
        Toast.makeText(requireContext(), mensaje, Toast.LENGTH_SHORT).show()
    }
}