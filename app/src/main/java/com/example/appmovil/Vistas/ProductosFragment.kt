package com.example.appmovil.Vistas

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.appmovil.presentadores.ProductosPresentador
import com.example.appmovil.R
import com.example.appmovil.contratos.ContratoProductos
import com.example.appmovil.modelos.Producto
import com.example.appmovil.Vistas.ProductosAdapter

class ProductosFragment : Fragment(), ContratoProductos.Vista {

    private lateinit var recyclerView: RecyclerView
    private lateinit var presentador: ProductosPresentador
    private lateinit var adapter: ProductosAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_productos, container, false)

        recyclerView = view.findViewById(R.id.recycler_productos)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        presentador = ProductosPresentador(this, requireContext())
        adapter = ProductosAdapter(emptyList<Producto>()) { producto ->
            presentador.agregarAlCarrito(producto, 1)
        }

        recyclerView.adapter = adapter
        presentador.cargarProductos()

        return view
    }

    override fun cargarProductos(productos: List<Producto>) {
        adapter.actualizarProductos(productos)
    }

    override fun mostrarError(mensaje: String) {
        Toast.makeText(requireContext(), mensaje, Toast.LENGTH_SHORT).show()
    }

    override fun mostrarProductoAgregado(producto: Producto) {
        Toast.makeText(requireContext(), "${producto.nombre} agregado al carrito", Toast.LENGTH_SHORT).show()
    }
}