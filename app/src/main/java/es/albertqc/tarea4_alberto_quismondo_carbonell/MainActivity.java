package es.albertqc.tarea4_alberto_quismondo_carbonell;

import android.os.Bundle;
import android.view.Menu;
import androidx.appcompat.app.AppCompatActivity;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;
import es.albertqc.tarea4_alberto_quismondo_carbonell.ui.crear_nueva_lista.CrearNuevaListaBD;
import es.albertqc.tarea4_alberto_quismondo_carbonell.databinding.ActivityMainBinding;
import es.albertqc.tarea4_alberto_quismondo_carbonell.ui.crear_nueva_lista.ListaProductosManager;
import com.google.android.material.navigation.NavigationView;

/*
 * Se encarga de preparar los datos necesarios para la lista de la compra,
 * como descargar los productos desde una URL (JSON) y las imágenes asociadas.
 */
public class MainActivity extends AppCompatActivity {

    private AppBarConfiguration mAppBarConfiguration; // configuración para gestionar el NavigationDrawer
    private ActivityMainBinding binding; // ViewBinding para acceder a las vistas de activity_main.xml


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // crea una instancia del asistente de base de datos para comprobar si hay productos
        CrearNuevaListaBD crearNuevaListaBD = new CrearNuevaListaBD(getApplicationContext());
        boolean tieneDatos = crearNuevaListaBD.verificaContenido();  // devuelve true si ya hay datos

        // si NO hay datos, carga los productos desde el JSON en internet
        if (tieneDatos == false ) {
            ListaProductosManager listaProductosManager = new ListaProductosManager(getApplicationContext());
            listaProductosManager.crearTablaConDatos(); // método que crea la tabla con datoos de productos y la rellena con los datos del JSON

        }

        // inicializa el ViewBinding para acceder a la vista principal
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // establece la Toolbar como barra superior de la aplicación
        setSupportActionBar(binding.appBarMain.toolbar);

        // referencias al Drawer y al menú de navegación lateral
        DrawerLayout drawer = binding.drawerLayout;
        NavigationView navigationView = binding.navView;

        // define las opciones de menú disponibles en el NavigationDrawer
        mAppBarConfiguration = new AppBarConfiguration.Builder(
                R.id.crearNuevaLista, R.id.consultarListasCompra, R.id.crearNuevoArtículo, R.id.compartirLista)
                .setOpenableLayout(drawer) // Asocia el Drawer con esta configuración
                .build();

        // Configura la navegación entre fragments
        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_main);
        NavigationUI.setupActionBarWithNavController(this, navController, mAppBarConfiguration); // Vincula la toolbar
        NavigationUI.setupWithNavController(navigationView, navController); // Vincula el menú lateral
    }

    // se innfla el menú de opciones (definido en res/menu/main.xml)
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main, menu);
        return true;
    }

    // se gestiona la navegación cuando el usuario pulsa el botón "Up" de la Toolbar
    @Override
    public boolean onSupportNavigateUp() {
        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_main);
        return NavigationUI.navigateUp(navController, mAppBarConfiguration)
                || super.onSupportNavigateUp();
    }
}
