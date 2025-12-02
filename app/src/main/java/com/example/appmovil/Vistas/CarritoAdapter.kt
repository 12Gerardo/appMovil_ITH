package com.example.appmovil.Vistas

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
<<<<<<< HEAD
import android.widget.ImageButton // O Button, según tu XML
=======
import android.widget.Button
>>>>>>> 218c30587a8796e917c7662cff8392c1298ea632
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.appmovil.R
import com.example.appmovil.modelos.ProductoCarrito

class CarritoAdapter(
<<<<<<< HEAD
    private var items: List<ProductoCarrito>,
    private val onMasClick: (ProductoCarrito) -> Unit,
    private val onMenosClick: (ProductoCarrito) -> Unit,
    private val onEliminarClick: (ProductoCarrito) -> Unit
) : RecyclerView.Adapter<CarritoAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        // Asegúrate que tu XML se llame 'item_carrito'
=======
    private var productos: List<ProductoCarrito>,
    private val onCantidadChanged: (Int, Int) -> Unit,
    private val onEliminar: (Int) -> Unit
) : RecyclerView.Adapter<CarritoAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
>>>>>>> 218c30587a8796e917c7662cff8392c1298ea632
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_carrito, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
<<<<<<< HEAD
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
=======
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
>>>>>>> 218c30587a8796e917c7662cff8392c1298ea632
