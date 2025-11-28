package com.example.appmovil.Vistas

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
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

        val btnComidas = view.findViewById<Button>(R.id.btn_comidas)
        val btnProductos = view.findViewById<Button>(R.id.btn_productos)
        val btnBebidas = view.findViewById<Button>(R.id.btn_bebidas)
        val btnCarrito = view.findViewById<Button>(R.id.btn_carrito)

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
        }
    }
}