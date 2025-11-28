// CAMBIAR package de:
// package com.example.appmovil.Vistas.adapters

// A:
package com.example.appmovil.Vistas

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.appmovil.R
import com.example.appmovil.modelos.Producto
class ProductosAdapter(
    private var productos: List<Producto>,
    private val onProductoClick: (Producto) -> Unit
) : RecyclerView.Adapter<ProductosAdapter.ViewHolder>() {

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
            // ✅ SOLO usar los IDs que EXISTEN en tu XML
            itemView.findViewById<TextView>(R.id.tv_id_producto).text = producto.id_producto.toString()
            itemView.findViewById<TextView>(R.id.tv_nombre_producto).text = producto.nombre
            itemView.findViewById<TextView>(R.id.tv_codigo_producto).text = "PROD-${producto.id_producto}"
        }
    }
}