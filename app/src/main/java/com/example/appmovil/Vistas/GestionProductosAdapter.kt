package com.example.appmovil.Vistas

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.appmovil.R
import com.example.appmovil.modelos.Producto

class GestionProductosAdapter(
    private var productos: List<Producto>,
    private val onEditarClick: (Producto) -> Unit,
    private val onEliminarClick: (Producto) -> Unit
) : RecyclerView.Adapter<GestionProductosAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        // Usamos el NUEVO layout de admin que acabamos de crear
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_producto_admin, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val producto = productos[position]

        // Cargar datos
        holder.tvNombre.text = producto.nombre
        holder.tvPrecio.text = "$${producto.precio_venta}"
        holder.tvDesc.text = producto.descripcion ?: ""

        // Cargar imagen (igual que en tu otro adapter)
        try {
            val nombreImagen = producto.Imagen?.substringBeforeLast(".") ?: "placeholder"
            val resourceId = holder.itemView.context.resources.getIdentifier(
                nombreImagen, "drawable", holder.itemView.context.packageName
            )
            if (resourceId != 0) holder.imgProducto.setImageResource(resourceId)
            else holder.imgProducto.setImageResource(R.drawable.ic_launcher_foreground) // O tu imagen por defecto
        } catch (e: Exception) {
            holder.imgProducto.setImageResource(R.drawable.ic_launcher_foreground)
        }

        // Clics de los botones
        holder.btnEditar.setOnClickListener { onEditarClick(producto) }
        holder.btnEliminar.setOnClickListener { onEliminarClick(producto) }
    }

    override fun getItemCount() = productos.size

    fun actualizarLista(nuevaLista: List<Producto>) {
        productos = nuevaLista
        notifyDataSetChanged()
    }

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvNombre: TextView = view.findViewById(R.id.tv_nombre_producto)
        val tvPrecio: TextView = view.findViewById(R.id.tv_precio_producto)
        val tvDesc: TextView = view.findViewById(R.id.tv_descripcion_producto)
        val imgProducto: ImageView = view.findViewById(R.id.img_producto)

        // Botones de Admin
        val btnEditar: ImageView = view.findViewById(R.id.btn_editar)
        val btnEliminar: ImageView = view.findViewById(R.id.btn_eliminar)
    }
}