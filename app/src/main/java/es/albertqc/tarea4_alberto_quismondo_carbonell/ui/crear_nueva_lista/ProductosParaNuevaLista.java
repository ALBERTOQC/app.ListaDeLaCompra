package es.albertqc.tarea4_alberto_quismondo_carbonell.ui.crear_nueva_lista;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import es.albertqc.tarea4_alberto_quismondo_carbonell.R;
import java.util.ArrayList;
/*
* Esta actividad se lanza desde el CrearListaFragment para agregar productos a la lista.
* Muestra un RecyclerView con los productos disponibles y permite elegir la cantidad para cada uno.
 */
public class ProductosParaNuevaLista extends AppCompatActivity {
    String nombreLista = "";
    Button aceptar;
    TextView titulo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_productos_para_nueva_lista);

        CrearNuevaListaBD crearNuevaListaBD = new CrearNuevaListaBD(getApplicationContext());
        aceptar = findViewById(R.id.btnaceptar);
        titulo = findViewById(R.id.titulo);
        String tituloLista = "Lista de compra: ";

        nombreLista += getIntent().getStringExtra("Nombre");

        titulo.setText(tituloLista + nombreLista);
        aceptar.setText("ACEPTAR");

        // se configura el RecyclerView
        RecyclerView recyclerView = findViewById(R.id.recycler);
        LinearLayoutManager layoutManager = new LinearLayoutManager(this);
        recyclerView.setLayoutManager(layoutManager);

        ProductosAdapter adaptador = new ProductosAdapter(this);
        recyclerView.setAdapter(adaptador);

        aceptar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                ArrayList listaNombres = new ArrayList<>();
                listaNombres = adaptador.getListaNombres();

                ArrayList<String> datosEditados = adaptador.getListaEdit();
                crearNuevaListaBD.introducirDatosALista(nombreLista, listaNombres, datosEditados);

                finish();
            }
        });
    }
}