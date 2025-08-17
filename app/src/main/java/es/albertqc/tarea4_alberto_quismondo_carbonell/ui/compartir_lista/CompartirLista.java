package es.albertqc.tarea4_alberto_quismondo_carbonell.ui.compartir_lista;

import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import es.albertqc.tarea4_alberto_quismondo_carbonell.R;
import java.util.ArrayList;

/*
 * Solicita permiso de lectura de contactos. Muestra el RecyclerView con los contactos.
 * Carga los contactos desde la clase CompartirManager.
 */
public class CompartirLista extends Fragment {

    RecyclerView recyclerContacto;  // RecyclerView para mostrar la lista de contactos
    private static final int codigoSolicitd = 100; // Código de solicitud para permisos

    // Constructor vacío (requiere un constructor sin parámetros para los fragmentos)
    public CompartirLista() {
    }

    // Método estático para crear una nueva instancia del fragmento
    public static CompartirLista newInstance() {
        CompartirLista fragment = new CompartirLista();  // Crear una nueva instancia del fragmento
        Bundle args = new Bundle(); // Crear un Bundle vacío para almacenar argumentos
        fragment.setArguments(args);  // Establecer los argumentos al fragmento
        return fragment; // Retornar la nueva instancia del fragmento
    }

    // Método de ciclo de vida del fragmento: onCreate
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState); // Llamada al método de la clase padre

    }

    // Método para crear la vista del fragmento
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        // Inflar el layout del fragmento
        View view = inflater.inflate(R.layout.compartir_lista, container, false);

        // Inicializar el RecyclerView
        recyclerContacto = view.findViewById(R.id.recyclerAgendContacs);

        // Verificar y solicitar permisos si es necesario
        verificaSolicitaPermisos();

        return view; // Retornar la vista inflada
    }

    // Método para verificar los permisos de lectura de contactos y solicitar si es necesario
    private void verificaSolicitaPermisos() {
        // Verificar si el permiso de lectura de contactos ya ha sido concedido
        if (ContextCompat.checkSelfPermission(requireContext(), android.Manifest.permission.READ_CONTACTS)
                != PackageManager.PERMISSION_GRANTED) {
            // Si el permiso no ha sido concedido, solicitarlo
            ActivityCompat.requestPermissions(requireActivity(),
                    new String[]{android.Manifest.permission.READ_CONTACTS}, codigoSolicitd);
        } else {
            // Si el permiso ya ha sido concedido, cargar los contactos
            cargarContactos();
        }
    }

    // Método para cargar los contactos y mostrarlos en el RecyclerView
    private void cargarContactos() {
        // Establecer el LayoutManager del RecyclerView (en este caso, un LinearLayout)
        LinearLayoutManager layoutManager = new LinearLayoutManager(getContext());
        recyclerContacto.setLayoutManager(layoutManager);

        // Crear una instancia de CompartiManager para obtener los contactos
        CompartirManager managerCompartir = new CompartirManager(requireContext());
        ArrayList<Contactos> listaContactos = managerCompartir.cargarContactos(); // Cargar la lista de contactos

        // Crear el adaptador para el RecyclerView y asociarlo con los contactos obtenidos
        ContactosAdapter adaptadorContactos = new ContactosAdapter(listaContactos, getContext(), getChildFragmentManager());
        recyclerContacto.setAdapter(adaptadorContactos); // Establecer el adaptador al RecyclerView
    }

}