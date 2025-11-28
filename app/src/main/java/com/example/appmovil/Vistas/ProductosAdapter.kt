package com.example.appmovil.Vistas

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.appmovil.R
import com.example.appmovil.modelos.Producto

class ProductosAdapter(
    private var productos: List<Producto>,
    private val onProductoClick: (Producto) -> Unit
) : RecyclerView.Adapter<ProductosAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        // ✅ CAMBIO AQUÍ: Usamos 'item_producto' en lugar de 'item_producto_admin'
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_producto, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val producto = productos[position]
        holder.bind(producto)

        // Buscamos el botón verde (puede ser Button o ImageButton según tu XML)
        val btnAgregar = holder.itemView.findViewById<View>(R.id.btn_agregar_carrito)

        if (btnAgregar != null) {
            btnAgregar.setOnClickListener {
                onProductoClick(producto)
            }
        }
    }

    override fun getItemCount(): Int = productos.size

    fun actualizarProductos(nuevosProductos: List<Producto>) {
        productos = nuevosProductos
        notifyDataSetChanged()
    }

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        // Asegúrate que estos IDs existan en item_producto.xml
        val tvNombre = itemView.findViewById<TextView>(R.id.tv_nombre_producto)
        val tvPrecio = itemView.findViewById<TextView>(R.id.tv_precio_producto)
        val imgProducto = itemView.findViewById<ImageView>(R.id.img_producto)
        // Opcional: Descripción si existe en el XML
         val tvDesc = itemView.findViewById<TextView>(R.id.tv_descripcion_producto)

        fun bind(producto: Producto) {
            tvNombre.text = producto.nombre
            tvPrecio.text = "$${producto.precio_venta}"

             tvDesc?.text = producto.descripcion ?: ""

            // Cargar imagen local
            try {
                val nombreImagen = producto.Imagen?.substringBeforeLast(".") ?: "placeholder"
                val resourceId = itemView.context.resources.getIdentifier(
                    nombreImagen, "drawable", itemView.context.packageName
                )
                if (resourceId != 0) imgProducto.setImageResource(resourceId)
                else imgProducto.setImageResource(R.drawable.ic_launcher_foreground)
            } catch (e: Exception) {
                imgProducto.setImageResource(R.drawable.ic_launcher_foreground)
            }
        }
    }
}