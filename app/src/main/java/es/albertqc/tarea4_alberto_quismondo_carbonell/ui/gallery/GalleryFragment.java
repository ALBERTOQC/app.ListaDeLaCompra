package es.albertqc.tarea4_alberto_quismondo_carbonell.ui.gallery;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import es.albertqc.tarea4_alberto_quismondo_carbonell.DatosListas;
import es.albertqc.tarea4_alberto_quismondo_carbonell.ListaCompraAdapter;
import es.albertqc.tarea4_alberto_quismondo_carbonell.Producto;
import es.albertqc.tarea4_alberto_quismondo_carbonell.R;

import java.util.ArrayList;
import java.util.List;
public class GalleryFragment extends Fragment {

    private DatosListas datosListas;
    private TextView tvNombreLista;
    private RecyclerView recyclerViewProductos;
    private Button btnListas, btnModificar, btnBorrar;
    private ListaCompraAdapter listaCompraAdapter;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {

        View root = inflater.inflate(R.layout.fragment_gallery, container, false);

        // Inicializamos los componentes
        tvNombreLista = root.findViewById(R.id.listNameTextView);
        recyclerViewProductos = root.findViewById(R.id.recyclerView);
        btnListas = root.findViewById(R.id.botonListas);
        btnModificar = root.findViewById(R.id.botonModificar);
        btnBorrar = root.findViewById(R.id.botonBorrar);

        // Configuramos el RecyclerView
        recyclerViewProductos.setLayoutManager(new LinearLayoutManager(getContext()));
        listaCompraAdapter = new ListaCompraAdapter(new ArrayList<>());  // Lista vacía inicialmente
        recyclerViewProductos.setAdapter(listaCompraAdapter);

        // Inicializamos la base de datos
        datosListas = new DatosListas(getContext());

        // Acción del botón para consultar las listas
        btnListas.setOnClickListener(v -> mostrarListas());

        // Acción del botón para modificar
        btnModificar.setOnClickListener(v -> modificarProducto());

        // Acción del botón para borrar
        btnBorrar.setOnClickListener(v -> borrarLista());

        return root;
    }

    // Método que muestra las listas en un diálogo
    private void mostrarListas() {
        // Obtener las listas desde la base de datos
        List<String> listas = datosListas.obtenerListas();

        // Si hay listas disponibles, mostramos el diálogo
        if (!listas.isEmpty()) {
            // Mostrar un diálogo de selección de lista
            AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
            builder.setTitle("Selecciona una Lista");

            // Configurar el diálogo para mostrar las listas
            builder.setItems(listas.toArray(new String[0]), new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                    // Obtener la lista seleccionada
                    String listaSeleccionada = listas.get(which);
                    actualizarEtiquetaYRecyclerView(listaSeleccionada);  // Actualizar UI
                }
            });

            // Botón de aceptar
            builder.setPositiveButton("Aceptar", null);
            builder.show();
        } else {
            Toast.makeText(getContext(), "No hay listas disponibles", Toast.LENGTH_SHORT).show();
        }
    }

    // Actualizar la etiqueta y el RecyclerView con la lista seleccionada
    private void actualizarEtiquetaYRecyclerView(String listaSeleccionada) {
        // Actualizar el nombre de la lista en la TextView
        tvNombreLista.setText(listaSeleccionada);

        // Obtener los productos de la lista seleccionada
        List<Producto> productos = datosListas.obtenerProductosDeLista(listaSeleccionada);

        // Actualizar el RecyclerView con los productos
        listaCompraAdapter.updateData(productos);
    }

    // Método para modificar un producto seleccionado
    private void modificarProducto() {
        Producto selectedProduct = listaCompraAdapter.getSelectedProduct();
        if (selectedProduct != null) {
            // Realizar la lógica de modificación
            Toast.makeText(getContext(), "Modificar producto: " + selectedProduct.getNombre(), Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(getContext(), "Seleccione un producto para modificar", Toast.LENGTH_SHORT).show();
        }
    }


    // Método para borrar una lista completa seleccionada
    private void borrarLista() {
        String nombreLista = tvNombreLista.getText().toString();

        // Verificar si el nombre de la lista está vacío
        if (nombreLista.isEmpty()) {
            Toast.makeText(getContext(), "Por favor, selecciona una lista", Toast.LENGTH_SHORT).show();
            return;
        }

        // Llamar al método borrar lista
        datosListas.borrarLista(nombreLista);

        // Limpiar la interfaz después de borrar
        tvNombreLista.setText("");  // Limpiar la etiqueta de nombre de lista
        listaCompraAdapter.updateData(new ArrayList<>());  // Limpiar el RecyclerView

        // Mostrar mensaje de éxito
        Toast.makeText(getContext(), "Lista eliminada", Toast.LENGTH_SHORT).show();
    }


}



