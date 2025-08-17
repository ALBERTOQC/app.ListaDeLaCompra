package es.albertqc.tarea4_alberto_quismondo_carbonell.ui.compartir_lista;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import es.albertqc.tarea4_alberto_quismondo_carbonell.R;
/*
 * diálogo que muestra un RecyclerView con las listas disponibles para seleccionar una y enviarla.
 * Es previo al envío y muestra las opciones.
 */
public class DialogoSeleccionarListaCompartir extends DialogFragment {

    String numeroContacto;
    String nombreContacto;

    // Constructor que recibe el número y nombre del contacto
    public DialogoSeleccionarListaCompartir(String numeroContacto, String nombreContacto) {
        this.numeroContacto = numeroContacto;
        this.nombreContacto = nombreContacto;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        // Inflamos el layout del diálogo
        View rootView = inflater.inflate(R.layout.dialogo_seleccionar_lista_compartir, container, false);

        // Configuramos el RecyclerView
        RecyclerView recyclerSeleccionar = rootView.findViewById(R.id.recyclerListComp);
        Button botonAtras = rootView.findViewById(R.id.btnVolver);

        // Configuramos el layout manager para el RecyclerView
        LinearLayoutManager layoutManager = new LinearLayoutManager(getContext());
        recyclerSeleccionar.setLayoutManager(layoutManager);

        // Creamos y asignamos el adaptador para mostrar las listas
        SeleccionaListaAdapter adaptadorSeleccionar = new SeleccionaListaAdapter(getContext(), numeroContacto, nombreContacto);
        recyclerSeleccionar.setAdapter(adaptadorSeleccionar);

        // Configuramos el botón para cerrar el diálogo
        botonAtras.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismiss();  // Cierra el diálogo cuando se presiona "Atras"
            }
        });
        return  rootView; // Retornamos la vista inflada
    }

}
