package com.example.appmovil.Vistas

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.appmovil.R
import com.example.appmovil.modelos.ProductoCarrito

class CarritoAdapter(
    private var productos: List<ProductoCarrito>,
    private val onCantidadChanged: (Int, Int) -> Unit,
    private val onEliminar: (Int) -> Unit
) : RecyclerView.Adapter<CarritoAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_carrito, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val producto = productos[position]
        holder.bind(producto)
    }

    override fun getItemCount(): Int = productos.size

    fun actualizarProductos(nuevosProductos: List<ProductoCarrito>) {
        productos = nuevosProductos
        notifyDataSetChanged()
    }

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        // IDs DEL XML item_carrito.xml
        private val imgProducto: ImageView = itemView.findViewById(R.id.img_producto)
        private val tvNombre: TextView = itemView.findViewById(R.id.txt_nombre)
        private val tvDescripcion: TextView = itemView.findViewById(R.id.txt_descripcion)
        private val tvPrecio: TextView = itemView.findViewById(R.id.txt_precio)
        private val tvCantidad: TextView = itemView.findViewById(R.id.txt_cantidad)

        private val btnMenos: Button = itemView.findViewById(R.id.btn_restar)
        private val btnMas: Button = itemView.findViewById(R.id.btn_sumar)
        private val btnEliminar: Button = itemView.findViewById(R.id.btn_eliminar)

        fun bind(producto: ProductoCarrito) {

            // Nombre, precio, descripción
            tvNombre.text = producto.nombre
            tvPrecio.text = "$${producto.precio}"
            tvCantidad.text = producto.cantidad.toString()
            tvDescripcion.text = "Producto añadido al carrito"

            // Imagen (si tienes URL, aquí podrías usar Glide/Picasso)
            imgProducto.setImageResource(R.drawable.ic_launcher_foreground)

            // Botón restar cantidad
            btnMenos.setOnClickListener {
                if (producto.cantidad > 1) {
                    onCantidadChanged(producto.id_producto, producto.cantidad - 1)
                }
            }

            // Botón sumar cantidad
            btnMas.setOnClickListener {
                onCantidadChanged(producto.id_producto, producto.cantidad + 1)
            }

            // Botón eliminar
            btnEliminar.setOnClickListener {
                onEliminar(producto.id_producto)
            }
        }
    }
}
