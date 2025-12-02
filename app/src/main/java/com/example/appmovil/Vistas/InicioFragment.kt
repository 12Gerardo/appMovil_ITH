package com.example.appmovil.Vistas

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
<<<<<<< HEAD
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.appmovil.MainActivity // Importamos el Main
=======
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
>>>>>>> 218c30587a8796e917c7662cff8392c1298ea632
import com.example.appmovil.R

class InicioFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_inicio, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

<<<<<<< HEAD
        // Referencias a los botones del XML
=======
>>>>>>> 218c30587a8796e917c7662cff8392c1298ea632
        val btnComidas = view.findViewById<Button>(R.id.btn_comidas)
        val btnProductos = view.findViewById<Button>(R.id.btn_productos)
        val btnBebidas = view.findViewById<Button>(R.id.btn_bebidas)
        val btnCarrito = view.findViewById<Button>(R.id.btn_carrito)

<<<<<<< HEAD
        // Obtenemos referencia al MainActivity para navegar
        val mainActivity = activity as? MainActivity

        if (mainActivity == null) {
            Toast.makeText(context, "Error de navegación", Toast.LENGTH_SHORT).show()
            return
        }

        // --- CONFIGURACIÓN DE BOTONES CON FILTROS ---

        // 1. COMIDAS -> ID 9 (Según tu base de datos)
        // Esto mostrará Tacos, Burritos, Chilaquiles, etc.
        btnComidas.setOnClickListener {
            mainActivity.cambiarPantalla(ProductosFragment.newInstance(9), R.id.nav_productos)
        }

        // 2. BEBIDAS -> ID 1 (Refrescos)
        // Nota: Si quieres ver también Aguas (8) y Cafés (5), necesitaríamos un ajuste extra.
        // Por ahora te mostrará las Coca-Colas y refrescos.
        btnBebidas.setOnClickListener {
            mainActivity.cambiarPantalla(ProductosFragment.newInstance(1), R.id.nav_productos)
        }

        // 3. PRODUCTOS (VER TODO) -> ID 0
        // Muestra la lista completa sin filtrar
        btnProductos.setOnClickListener {
            mainActivity.cambiarPantalla(ProductosFragment.newInstance(0), R.id.nav_productos)
        }

        // 4. CARRITO
        // Lleva a la pantalla de resumen de compra
        btnCarrito.setOnClickListener {
            mainActivity.cambiarPantalla(CarritoFragment(), R.id.nav_carrito)
=======
        btnComidas.setOnClickListener {
            findNavController().navigate(R.id.menuFragment)
        }

        btnProductos.setOnClickListener {
            findNavController().navigate(R.id.productosFragment)
        }

        btnBebidas.setOnClickListener {
            findNavController().navigate(R.id.bebidasFragment)
        }

        btnCarrito.setOnClickListener {
            findNavController().navigate(R.id.carritoFragment)
>>>>>>> 218c30587a8796e917c7662cff8392c1298ea632
        }
    }
}