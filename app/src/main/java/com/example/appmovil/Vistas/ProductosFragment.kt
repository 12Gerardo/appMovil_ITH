package com.example.appmovil.Vistas

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
<<<<<<< HEAD
import android.widget.TextView
=======
>>>>>>> 218c30587a8796e917c7662cff8392c1298ea632
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
<<<<<<< HEAD
import com.example.appmovil.R
import com.example.appmovil.contratos.ContratoProductos
import com.example.appmovil.modelos.Producto
import com.example.appmovil.presentadores.ProductosPresentador
=======
import com.example.appmovil.presentadores.ProductosPresentador
import com.example.appmovil.R
import com.example.appmovil.contratos.ContratoProductos
import com.example.appmovil.modelos.Producto
import com.example.appmovil.Vistas.ProductosAdapter
>>>>>>> 218c30587a8796e917c7662cff8392c1298ea632

class ProductosFragment : Fragment(), ContratoProductos.Vista {

    private lateinit var recyclerView: RecyclerView
    private lateinit var presentador: ProductosPresentador
    private lateinit var adapter: ProductosAdapter
<<<<<<< HEAD
    private var categoriaId: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            categoriaId = it.getInt("categoria_id", 0)
        }
    }
=======
>>>>>>> 218c30587a8796e917c7662cff8392c1298ea632

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_productos, container, false)

<<<<<<< HEAD
        // Configurar Título según categoría
        val tvTitulo = view.findViewById<TextView>(R.id.tv_titulo_seccion)
        tvTitulo.text = when(categoriaId) {
            9 -> "🥘 Menú de Comidas"
            1 -> "🥤 Bebidas Frías"
            2 -> "🍪 Snacks y Botanas"
            else -> "Nuestros Productos"
        }

        recyclerView = view.findViewById(R.id.recycler_productos)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        // Inicializar Presentador y Adapter
        presentador = ProductosPresentador(this, requireContext())

        adapter = ProductosAdapter(emptyList()) { producto ->
            presentador.agregarAlCarrito(producto, 1)
        }
        recyclerView.adapter = adapter

        // Pedir productos
        presentador.cargarProductos(categoriaId)
=======
        recyclerView = view.findViewById(R.id.recycler_productos)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        presentador = ProductosPresentador(this, requireContext())
        adapter = ProductosAdapter(emptyList<Producto>()) { producto ->
            presentador.agregarAlCarrito(producto, 1)
        }

        recyclerView.adapter = adapter
        presentador.cargarProductos()
>>>>>>> 218c30587a8796e917c7662cff8392c1298ea632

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
<<<<<<< HEAD

    companion object {
        fun newInstance(categoriaId: Int) = ProductosFragment().apply {
            arguments = Bundle().apply { putInt("categoria_id", categoriaId) }
        }
    }
=======
>>>>>>> 218c30587a8796e917c7662cff8392c1298ea632
}