package com.example.appmovil.Vistas

import android.app.AlertDialog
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
import com.google.android.material.textfield.TextInputEditText

class GestionProductosFragment : Fragment(), ContratoGestionProductos.Vista {

    private lateinit var presentador: GestionProductosPresentador
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: GestionProductosAdapter

    // Referencias UI Estadísticas
    private lateinit var tvTotal: TextView
    private lateinit var tvActivos: TextView
    private lateinit var tvStockBajo: TextView
    private lateinit var tvSinStock: TextView
    private lateinit var btnAgregar: Button

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_gestion_productos, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 1. Vincular Vistas
        recyclerView = view.findViewById(R.id.recycler_productos_admin)
        btnAgregar = view.findViewById(R.id.btn_agregar_producto)

        tvTotal = view.findViewById(R.id.tv_total_productos)
        tvActivos = view.findViewById(R.id.tv_productos_activos)
        tvStockBajo = view.findViewById(R.id.tv_stock_bajo)
        tvSinStock = view.findViewById(R.id.tv_sin_stock)

        // 2. Configurar RecyclerView con los clicks de Editar y Eliminar
        recyclerView.layoutManager = LinearLayoutManager(context)

        // ✅ Aquí usamos la clase que ya tienes en GestionProductosAdapter.kt
        adapter = GestionProductosAdapter(emptyList(),
            onEditarClick = { producto ->
                mostrarDialogoProducto(producto) // Abre ventana llena para editar
            },
            onEliminarClick = { producto ->
                confirmarEliminacion(producto) // Abre alerta para borrar
            }
        )
        recyclerView.adapter = adapter

        // 3. Inicializar Presentador y cargar datos
        presentador = GestionProductosPresentador(this)
        presentador.cargarProductos()
        presentador.cargarEstadisticas()

        // 4. Botón Agregar (Abre ventana vacía)
        btnAgregar.setOnClickListener {
            mostrarDialogoProducto(null)
        }
    }

    // ==========================================
    //  FUNCIONES DE LÓGICA (Diálogos)
    // ==========================================

    private fun mostrarDialogoProducto(producto: Producto?) {
        val builder = AlertDialog.Builder(requireContext())

        // Inflamos el diseño del diálogo
        val viewDialog = layoutInflater.inflate(R.layout.dialog_producto, null)

        // Referencias a los campos del diálogo
        val etNombre = viewDialog.findViewById<TextInputEditText>(R.id.et_nombre)
        val etDesc = viewDialog.findViewById<TextInputEditText>(R.id.et_descripcion)
        val etPrecio = viewDialog.findViewById<TextInputEditText>(R.id.et_precio)
        val etStock = viewDialog.findViewById<TextInputEditText>(R.id.et_stock)
        val etCategoria = viewDialog.findViewById<TextInputEditText>(R.id.et_categoria)
        val etImagen = viewDialog.findViewById<TextInputEditText>(R.id.et_imagen)
        val tvTitulo = viewDialog.findViewById<TextView>(R.id.tv_titulo_dialogo)

        // SI ES EDICIÓN: Llenamos los campos con los datos actuales
        if (producto != null) {
            tvTitulo.text = "Editar Producto"
            etNombre.setText(producto.nombre)
            etDesc.setText(producto.descripcion)
            etPrecio.setText(producto.precio_venta.toString())
            etStock.setText((producto.stock ?: 0).toString())
            etCategoria.setText(producto.id_categoria.toString())
            etImagen.setText(producto.Imagen)
        } else {
            tvTitulo.text = "Nuevo Producto"
        }

        builder.setView(viewDialog)
            .setPositiveButton("Guardar") { _, _ ->
                // Recoger datos
                val nombre = etNombre.text.toString()
                val precio = etPrecio.text.toString().toDoubleOrNull() ?: 0.0
                val stock = etStock.text.toString().toIntOrNull() ?: 0
                val categoria = etCategoria.text.toString().toIntOrNull() ?: 1
                val desc = etDesc.text.toString()
                val imagen = etImagen.text.toString()

                if (nombre.isNotEmpty()) {
                    // Creamos objeto Producto
                    val nuevoProducto = Producto(
                        id_producto = producto?.id_producto ?: 0,
                        nombre = nombre,
                        precio_venta = precio,
                        descripcion = desc,
                        id_categoria = categoria,
                        Imagen = imagen,
                        stock = stock,
                        estado = 1
                    )

                    // Enviamos al presentador
                    if (producto == null) {
                        presentador.agregarProducto(nuevoProducto)
                    } else {
                        presentador.actualizarProducto(nuevoProducto)
                    }
                } else {
                    mostrarError("El nombre es obligatorio")
                }
            }
            .setNegativeButton("Cancelar", null)
            .create()
            .show()
    }

    private fun confirmarEliminacion(producto: Producto) {
        AlertDialog.Builder(requireContext())
            .setTitle("Eliminar Producto")
            .setMessage("¿Estás seguro de eliminar '${producto.nombre}'?")
            .setPositiveButton("Sí, eliminar") { _, _ ->
                presentador.eliminarProducto(producto.id_producto)
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }

    // ==========================================
    //  MÉTODOS DE LA VISTA (Actualizar UI)
    // ==========================================

    override fun mostrarProductos(productos: List<Producto>) {
        adapter.actualizarLista(productos)
    }

    override fun mostrarEstadisticas(total: Int, activos: Int, stockBajo: Int, sinStock: Int) {
        tvTotal.text = total.toString()
        tvActivos.text = activos.toString()
        tvStockBajo.text = stockBajo.toString()
        tvSinStock.text = sinStock.toString()
    }

    override fun mostrarError(mensaje: String) {
        Toast.makeText(context, mensaje, Toast.LENGTH_SHORT).show()
    }

    override fun mostrarProductoAgregado() {
        Toast.makeText(context, "Producto guardado correctamente", Toast.LENGTH_SHORT).show()
    }

    override fun mostrarProductoActualizado() {
        Toast.makeText(context, "Producto actualizado correctamente", Toast.LENGTH_SHORT).show()
    }

    override fun mostrarProductoEliminado() {
        Toast.makeText(context, "Producto eliminado", Toast.LENGTH_SHORT).show()
    }
}