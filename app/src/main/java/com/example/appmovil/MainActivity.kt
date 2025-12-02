package com.example.appmovil

<<<<<<< HEAD
import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.fragment.app.Fragment
import com.example.appmovil.databinding.ActivityMainBinding
import com.example.appmovil.util.SharedPrefManager
import com.google.android.material.navigation.NavigationView

// 👇 Importa tus fragmentos
import com.example.appmovil.Vistas.* class MainActivity : AppCompatActivity(), NavigationView.OnNavigationItemSelectedListener {

    private lateinit var binding: ActivityMainBinding
    private var userRol: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 1. Configurar Toolbar
        setSupportActionBar(binding.appBarMain.toolbar)
        supportActionBar?.setDisplayShowTitleEnabled(false)

        // 2. Configurar Drawer
        val toggle = ActionBarDrawerToggle(
            this, binding.drawerLayout, binding.appBarMain.toolbar,
            R.string.navigation_drawer_open, R.string.navigation_drawer_close
        )
        binding.drawerLayout.addDrawerListener(toggle)
        toggle.syncState()

        binding.navView.setNavigationItemSelectedListener(this)

        // ====================================================
        // 🧠 LÓGICA DE ROLES
        // ====================================================

        // Leemos el rol. Si viene nulo, asumimos vacío.
        userRol = SharedPrefManager.getUserRol(this).lowercase().trim()

        // Limpiamos menú previo
        binding.navView.menu.clear()

        // 👉 AQUÍ ESTÁ EL CAMBIO CLAVE: Aceptamos "2" (Tu ID de Admin en SQL)
        if (userRol == "admin" || userRol == "administrador" || userRol == "2") {
            // --- ES ADMIN ---
            binding.navView.inflateMenu(R.menu.activity_main_drawer_admin)

            // Si apenas arranca la app, ir al Dashboard
            if (savedInstanceState == null) {
                cambiarPantalla(DashboardFragment(), R.id.nav_dashboard)
            }
        } else {
            // --- ES CLIENTE / INVITADO ---
            binding.navView.inflateMenu(R.menu.main_drawer_menu)

            // Si apenas arranca la app, ir al Inicio
            if (savedInstanceState == null) {
                cambiarPantalla(InicioFragment(), R.id.nav_inicio)
            }
        }

        // Actualizamos nombres y ocultamos botones
        actualizarMenuLateral()
    }

    override fun onNavigationItemSelected(item: MenuItem): Boolean {
        var fragment: Fragment? = null

        when (item.itemId) {
            // --- ZONA CLIENTE ---
            R.id.nav_inicio -> fragment = InicioFragment()
            R.id.nav_productos -> fragment = ProductosFragment.newInstance(0)
            R.id.nav_carrito -> fragment = CarritoFragment()
            R.id.nav_perfil -> fragment = PerfilFragment()
            R.id.nav_accesibilidad -> fragment = AccesibilidadFragment()

            R.id.nav_login -> {
                // Ir al Login (Asumiendo que es un Fragmento)
                fragment = LoginFragment()
            }

            // --- ZONA ADMIN ---
            R.id.nav_dashboard -> fragment = DashboardFragment()
            R.id.nav_gestion_productos -> fragment = GestionProductosFragment()
            R.id.nav_gestion_categorias -> fragment = GestionCategoriasFragment()
            R.id.nav_gestion_inventario -> fragment = GestionInventarioFragment()
            R.id.nav_gestion_proveedores -> fragment = GestionProveedoresFragment()
            R.id.nav_gestion_usuarios -> fragment = GestionUsuariosFragment()

            // --- SALIR ---
            R.id.nav_cerrar_sesion -> {
                SharedPrefManager.logout(this)
                Toast.makeText(this, "Sesión cerrada", Toast.LENGTH_SHORT).show()

                // Reiniciar la App por completo
                val intent = Intent(this, MainActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                startActivity(intent)
                finish()
                return true
            }
        }

        if (fragment != null) {
            cambiarPantalla(fragment, item.itemId)
        }

        binding.drawerLayout.closeDrawer(GravityCompat.START)
        return true
    }

    fun cambiarPantalla(fragment: Fragment, navItemId: Int? = null) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .addToBackStack(null)
            .commit()

        if (navItemId != null) {
            try {
                binding.navView.setCheckedItem(navItemId)
            } catch (e: Exception) {}
        }
    }

    // ✅ AQUÍ OCULTAMOS EL BOTÓN "INICIAR SESIÓN"
    fun actualizarMenuLateral() {
        val headerView = binding.navView.getHeaderView(0)
        val txtNombre = headerView.findViewById<TextView>(R.id.tv_nombre_usuario_header)
        val txtCorreo = headerView.findViewById<TextView>(R.id.tv_correo_usuario_header)

        val isLoggedIn = SharedPrefManager.getUserId(this) != 0

        if (isLoggedIn) {
            // -- USUARIO LOGUEADO --
            txtNombre.text = SharedPrefManager.getUserName(this)
            txtCorreo.text = SharedPrefManager.getUserEmail(this)
            txtCorreo.visibility = View.VISIBLE

            // OCULTAR "Iniciar Sesión" y MOSTRAR "Cerrar Sesión"
            val menu = binding.navView.menu
            menu.findItem(R.id.nav_login)?.isVisible = false
            menu.findItem(R.id.nav_cerrar_sesion)?.isVisible = true

        } else {
            // -- INVITADO --
            txtNombre.text = "Invitado"
            txtCorreo.visibility = View.GONE

            // MOSTRAR "Iniciar Sesión" y OCULTAR "Cerrar Sesión"
            val menu = binding.navView.menu
            menu.findItem(R.id.nav_login)?.isVisible = true
            menu.findItem(R.id.nav_cerrar_sesion)?.isVisible = false
        }
    }
    fun recargarMenuLateral() {
        // 1. Obtenemos el rol actual (recién guardado)
        userRol = SharedPrefManager.getUserRol(this).lowercase().trim()

        // 2. BORRAMOS el menú viejo
        binding.navView.menu.clear()

        // 3. CARGAMOS el menú nuevo según el rol
        if (userRol == "admin" || userRol == "administrador" || userRol == "2") {
            binding.navView.inflateMenu(R.menu.activity_main_drawer_admin)
        } else {
            binding.navView.inflateMenu(R.menu.main_drawer_menu)
        }

        // 4. Actualizamos Foto y Nombre en el encabezado
        val headerView = binding.navView.getHeaderView(0)
        val txtNombre = headerView.findViewById<TextView>(R.id.tv_nombre_usuario_header)
        val txtCorreo = headerView.findViewById<TextView>(R.id.tv_correo_usuario_header)

        val isLoggedIn = SharedPrefManager.getUserId(this) != 0

        if (isLoggedIn) {
            txtNombre.text = SharedPrefManager.getUserName(this)
            txtCorreo.text = SharedPrefManager.getUserEmail(this)
            txtCorreo.visibility = View.VISIBLE

            // Si el menú tiene opción de cerrar sesión o login, ajustamos visibilidad
            // (Aunque al re-inflar el menú correcto, esto suele ser automático,
            // aseguramos que 'nav_login' no aparezca si existe en el XML)
            binding.navView.menu.findItem(R.id.nav_login)?.isVisible = false
        } else {
            txtNombre.text = "Invitado"
            txtCorreo.visibility = View.GONE
        }
    }

    override fun onBackPressed() {
        if (binding.drawerLayout.isDrawerOpen(GravityCompat.START)) {
            binding.drawerLayout.closeDrawer(GravityCompat.START)
        } else {
            super.onBackPressed()
        }
=======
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
>>>>>>> 218c30587a8796e917c7662cff8392c1298ea632
    }
}