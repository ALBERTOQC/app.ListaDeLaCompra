package es.albertqc.tarea4_alberto_quismondo_carbonell.ui.crear_nueva_lista;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import es.albertqc.tarea4_alberto_quismondo_carbonell.databinding.FragmentCrearListaBinding;
import es.albertqc.tarea4_alberto_quismondo_carbonell.ui.consultar_listas.ConsultaListasCompraBD;

/*
*  para crear una nueva lista de la compra.
* Permite ponerle un nombre a la lista y, al hacer clic en el botón "Crear Lista",
* inicia una nueva actividad (ProductoParaNuevaLista) donde se agregarán los productos.
 */
public class CrearListaFragment extends Fragment {

    private FragmentCrearListaBinding binding;

    // en este método onCreateView, se inicializan los componentes y se establece la base de datos.
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        CrearListaViewModel nuevaListaViewModel = new ViewModelProvider(this).get(CrearListaViewModel.class);

        binding = FragmentCrearListaBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        // inicialización de la base de datos
        CrearNuevaListaBD crearNuevaListaBD = new CrearNuevaListaBD(getContext());
        ConsultaListasCompraBD consultaListaBD = new ConsultaListasCompraBD(getContext());
        EditText nombreLista = binding.nombreListaNueva;
        Button crearLista = binding.btnCrearLista;

        // Crear tabla de listas si no existe
        crearNuevaListaBD.crearTablaLista();

        // si la fecha no esta presente la añadi
        if (crearNuevaListaBD.fechAtabla() == false) {
            crearNuevaListaBD.añadirFecha();
        }

        // Cargar los nombres de productos
        String[] nombresParaProductos = crearNuevaListaBD.nombresProductos();

        // Verificar e insertar columnas para listas si no existen
        if (crearNuevaListaBD.comprobarColumnas(nombresParaProductos) == false) {
            crearNuevaListaBD.insertarColumnaLista(nombresParaProductos);
        }

        // Configurar el evento onClick para crear una nueva lista
        crearLista.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                ConsultaListasCompraBD consultaListaBDsegunda = new ConsultaListasCompraBD(getContext());
                String nombre = String.valueOf(nombreLista.getText());


                // validar que el nombre de la lista no esté vacío o ya exista
                if (nombre.equals("")) {
                    Toast.makeText(getActivity(), "NECESITAMOS UN NOMBRE PARA TU LISTA", Toast.LENGTH_LONG).show();
                } else if (crearNuevaListaBD.validarNombreLista(nombre)) {
                    Toast.makeText(getActivity(), "ELIGE OTRO, ESE NOMBRE YA EXISTE", Toast.LENGTH_LONG).show();
                } else {   // Redirigir a la actividad NuevaLista
                    Intent intent = new Intent(getActivity(), ProductosParaNuevaLista.class);
                    intent.putExtra("Nombre", nombre);
                    startActivity(intent);
                }
            }
        });
        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}