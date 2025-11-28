package com.example.appmovil

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.setupActionBarWithNavController
import androidx.navigation.ui.setupWithNavController
import com.example.appmovil.databinding.ActivityMainBinding
import com.example.appmovil.util.SharedPrefManager

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var appBarConfiguration: AppBarConfiguration

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // ✅ AGREGAR ESTA LÍNEA: Configurar ActionBar
        setSupportActionBar(binding.toolbar) // Asegúrate de tener un Toolbar en tu XML

        // Configurar navegación
        val navController = findNavController(R.id.fragment_container)

        // Verificar si ya está logueado
        val userId = SharedPrefManager.getUserId(this)
        if (userId > 0) {
            // Si ya está logueado, ir a inicio
            navController.navigate(R.id.inicioFragment)
        }
        // Si no está logueado, se queda en login (startDestination)

        // Configurar el botón del menú
        binding.menuIcon.setOnClickListener {
            if (binding.drawerLayout.isDrawerOpen(binding.navView)) {
                binding.drawerLayout.closeDrawer(binding.navView)
            } else {
                binding.drawerLayout.openDrawer(binding.navView)
            }
        }

        // Configurar navegación del drawer
        appBarConfiguration = AppBarConfiguration(
            setOf(
                R.id.inicioFragment,
                R.id.productosFragment,
                R.id.carritoFragment,
                R.id.perfilFragment,
                R.id.opcionesFragment,
                R.id.accesibilidadFragment
            ),
            binding.drawerLayout
        )

        setupActionBarWithNavController(navController, appBarConfiguration)
        binding.navView.setupWithNavController(navController)
    }

    override fun onSupportNavigateUp(): Boolean {
        val navController = findNavController(R.id.fragment_container)
        return navController.navigateUp() || super.onSupportNavigateUp()
    }
}