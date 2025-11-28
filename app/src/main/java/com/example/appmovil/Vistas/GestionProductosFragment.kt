package com.example.appmovil.Vistas

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.appmovil.R
import com.example.appmovil.contratos.ContratoGestionProductos
import com.example.appmovil.modelos.Producto
import com.example.appmovil.presentadores.GestionProductosPresentador

class GestionProductosFragment : Fragment(), ContratoGestionProductos.Vista {

    private lateinit var presentador: GestionProductosPresentador
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: ProductosAdminAdapter // ✅ CAMBIADO EL NOMBRE
    private lateinit var tvTotalProductos: TextView
    private lateinit var tvProductosActivos: TextView
    private lateinit var tvStockBajo: TextView
    private lateinit var tvSinStock: TextView
    private lateinit var btnAgregarProducto: Button

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_gestion_productos, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        presentador = GestionProductosPresentador(this)

        // Inicializar vistas
        tvTotalProductos = view.findViewById(R.id.tv_total_productos)
        tvProductosActivos = view.findViewById(R.id.tv_productos_activos)
        tvStockBajo = view.findViewById(R.id.tv_stock_bajo)
        tvSinStock = view.findViewById(R.id.tv_sin_stock)
        btnAgregarProducto = view.findViewById(R.id.btn_agregar_producto)
        recyclerView = view.findViewById(R.id.recycler_productos_admin)

        // Configurar RecyclerView
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        adapter = ProductosAdminAdapter(emptyList()) { producto -> // ✅ CAMBIADO EL NOMBRE
            // Manejar clic en producto (editar)
            mostrarDialogoEditarProducto(producto)
        }
        recyclerView.adapter = adapter

        // Configurar listeners
        btnAgregarProducto.setOnClickListener {
            mostrarDialogoAgregarProducto()
        }

        // Cargar datos
        presentador.cargarProductos()
        presentador.cargarEstadisticas()
    }

    override fun mostrarProductos(productos: List<Producto>) {
        adapter.actualizarProductos(productos)
    }

    override fun mostrarEstadisticas(total: Int, activos: Int, stockBajo: Int, sinStock: Int) {
        tvTotalProductos.text = total.toString()
        tvProductosActivos.text = activos.toString()
        tvStockBajo.text = stockBajo.toString()
        tvSinStock.text = sinStock.toString()
    }

    override fun mostrarError(mensaje: String) {
        Toast.makeText(requireContext(), mensaje, Toast.LENGTH_SHORT).show()
    }

    override fun mostrarProductoAgregado() {
        Toast.makeText(requireContext(), "Producto agregado correctamente", Toast.LENGTH_SHORT).show()
        presentador.cargarProductos()
        presentador.cargarEstadisticas()
    }

    override fun mostrarProductoActualizado() {
        Toast.makeText(requireContext(), "Producto actualizado correctamente", Toast.LENGTH_SHORT).show()
        presentador.cargarProductos()
        presentador.cargarEstadisticas()
    }

    override fun mostrarProductoEliminado() {
        Toast.makeText(requireContext(), "Producto eliminado correctamente", Toast.LENGTH_SHORT).show()
        presentador.cargarProductos()
        presentador.cargarEstadisticas()
    }

    private fun mostrarDialogoAgregarProducto() {
        // TODO: Implementar diálogo para agregar producto
        Toast.makeText(requireContext(), "Funcionalidad: Agregar producto", Toast.LENGTH_SHORT).show()
    }

    private fun mostrarDialogoEditarProducto(producto: Producto) {
        // TODO: Implementar diálogo para editar producto
        Toast.makeText(requireContext(), "Editar: ${producto.nombre}", Toast.LENGTH_SHORT).show()
    }
}

// ✅ ADAPTER RENOMBRADO para evitar conflicto
class ProductosAdminAdapter(
    private var productos: List<Producto>,
    private val onProductoClick: (Producto) -> Unit
) : RecyclerView.Adapter<ProductosAdminAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_producto_admin, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val producto = productos[position]
        holder.bind(producto)
        holder.itemView.setOnClickListener { onProductoClick(producto) }
    }

    override fun getItemCount(): Int = productos.size

    fun actualizarProductos(nuevosProductos: List<Producto>) {
        productos = nuevosProductos
        notifyDataSetChanged()
    }

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        fun bind(producto: Producto) {
            itemView.findViewById<TextView>(R.id.tv_id_producto).text = producto.id_producto.toString()
            itemView.findViewById<TextView>(R.id.tv_nombre_producto).text = producto.nombre
            itemView.findViewById<TextView>(R.id.tv_codigo_producto).text = "PROD-${producto.id_producto}"
        }
    }
}