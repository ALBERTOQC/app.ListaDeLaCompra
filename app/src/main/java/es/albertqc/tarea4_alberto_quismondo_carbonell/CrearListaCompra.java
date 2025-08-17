package es.albertqc.tarea4_alberto_quismondo_carbonell;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class CrearListaCompra extends AppCompatActivity {

    private DatosListas datosListas;
    private TextView tvListaTitulo;
    private RecyclerView recyclerViewProductos;
    private ProductoAdapter productoAdapter;
    private List<Producto> productos;
    private Button botonInsertar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_crear_lista_compra);

        datosListas = new DatosListas(this); // Inicialización de la base de datos

        tvListaTitulo = findViewById(R.id.tvTituloLista);
        recyclerViewProductos = findViewById(R.id.recyclerViewProductos);
        recyclerViewProductos.setLayoutManager(new LinearLayoutManager(this));

        botonInsertar = findViewById(R.id.btnInsertar);
        botonInsertar.setOnClickListener(v -> {
            String nombreLista = tvListaTitulo.getText().toString();

            List<Producto> productosSeleccionados = obtenerProductosSeleccionados();
            if (productosSeleccionados.isEmpty()) {
                Toast.makeText(this, "No se seleccionaron productos", Toast.LENGTH_SHORT).show();
                return;
            }

            for (Producto producto : productosSeleccionados) {
                datosListas.insertarArticulo(nombreLista, producto.getNombre(), (double)producto.getCantidad());
            }


            Toast.makeText(this, "Lista guardada con éxito", Toast.LENGTH_SHORT).show();
            finish();
        });

        String tituloLista = getIntent().getStringExtra("tituloLista");
        tvListaTitulo.setText(tituloLista);

        obtenerProductos();
    }

    private List<Producto> obtenerProductosSeleccionados() {
        List<Producto> productosSeleccionados = new ArrayList<>();
        for (int i = 0; i < productoAdapter.getItemCount(); i++) {
            Producto producto = productoAdapter.getProductoAt(i);
            if (producto.getCantidad() > 0) {
                productosSeleccionados.add(producto);
            }
        }
        return productosSeleccionados;
    }

    private void obtenerProductos() {
        productos = parsearJson();

        productoAdapter = new ProductoAdapter(productos);
        recyclerViewProductos.setAdapter(productoAdapter);

    }






    private List<Producto> parsearJson() {
        List<Producto> productos = new ArrayList<>();
        productos.add(new Producto("Pan", "Barra de pan", "pan01.png", 0.8));
        productos.add(new Producto("Pimiento rojo", "Pimiento rojo grande", "pimientorojo02.png", 1.5));
        productos.add(new Producto("Yogures", "Yogur natural desnatado sin azúcar", "yogures03.png", 1.5));
        productos.add(new Producto("Huevos", "Huevos de gallina clase A", "huevos04.png", 1.2));
        productos.add(new Producto("Cebollas", "Cebolla chalota de gran calidad", "cebollas05.png", 3));
        productos.add(new Producto("Salmón", "Salmón noruego del mar del norte", "salmon06.png", 17));
        productos.add(new Producto("Atún", "Lata de atún calvo", "atun07.png", 23));
        return productos;
    }
}
