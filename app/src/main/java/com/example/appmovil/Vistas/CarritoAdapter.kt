package com.example.appmovil.Vistas

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton // O Button, según tu XML
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.appmovil.R
import com.example.appmovil.modelos.ProductoCarrito

class CarritoAdapter(
    private var items: List<ProductoCarrito>,
    private val onMasClick: (ProductoCarrito) -> Unit,
    private val onMenosClick: (ProductoCarrito) -> Unit,
    private val onEliminarClick: (ProductoCarrito) -> Unit
) : RecyclerView.Adapter<CarritoAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        // Asegúrate que tu XML se llame 'item_carrito'
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_carrito, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]
        holder.bind(item)

        // Listeners de los botones
        holder.btnMas.setOnClickListener { onMasClick(item) }
        holder.btnMenos.setOnClickListener { onMenosClick(item) }
        holder.btnEliminar.setOnClickListener { onEliminarClick(item) }
    }

    override fun getItemCount(): Int = items.size

    fun actualizarCarrito(nuevosItems: List<ProductoCarrito>) {
        items = nuevosItems
        notifyDataSetChanged()
    }

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        // REVISA QUE ESTOS IDs EXISTAN EN TU item_carrito.xml
        val tvNombre = itemView.findViewById<TextView>(R.id.tv_nombre_producto_carrito)
        val tvPrecio = itemView.findViewById<TextView>(R.id.tv_precio_carrito)
        val tvCantidad = itemView.findViewById<TextView>(R.id.tv_cantidad)
        val imgProducto = itemView.findViewById<ImageView>(R.id.img_producto_carrito)

        // Botones (Si en tu XML son Button, cambia ImageButton por Button aquí)
        val btnMas = itemView.findViewById<View>(R.id.btn_aumentar)
        val btnMenos = itemView.findViewById<View>(R.id.btn_disminuir)
        val btnEliminar = itemView.findViewById<View>(R.id.btn_eliminar_item)

        fun bind(item: ProductoCarrito) {
            tvNombre.text = item.nombre
            tvPrecio.text = "$${item.subtotal}"
            tvCantidad.text = item.cantidad.toString()

            // ✅ LÓGICA PARA MOSTRAR LA IMAGEN LOCAL
            try {
                // 1. Limpiamos el nombre (quitamos carpetas y extensión)
                // Ej: "uploads/productos/taco.png" -> "taco"
                val nombreImagen = item.imagen_url
                    ?.substringAfterLast("/")
                    ?.substringBeforeLast(".")
                    ?: "placeholder"

                // 2. Buscamos en drawable
                val resourceId = itemView.context.resources.getIdentifier(
                    nombreImagen,
                    "drawable",
                    itemView.context.packageName
                )

                // 3. Mostramos
                if (resourceId != 0) {
                    imgProducto.setImageResource(resourceId)
                } else {
                    imgProducto.setImageResource(R.drawable.ic_launcher_foreground)
                }
            } catch (e: Exception) {
                imgProducto.setImageResource(R.drawable.ic_launcher_foreground)
            }
        }
    }
}