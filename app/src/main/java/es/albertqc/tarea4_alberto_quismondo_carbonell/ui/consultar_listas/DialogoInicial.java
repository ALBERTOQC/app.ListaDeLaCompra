package es.albertqc.tarea4_alberto_quismondo_carbonell.ui.consultar_listas;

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
* diálogo que muestra un RecyclerView con las listas creadas.
* Usa el adaptador ListasCreadasAdapeer.
* Tiene un botón para cerrar el diálogo.
* Pasa un listener a ListasCreadasAdapter para saber si se elimina algo.
 */
public class DialogoInicial extends DialogFragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        // inflar el diseño XML en la vista
        View rootView = inflater.inflate(R.layout.dialogo_listas_grabadas, container, false);

        RecyclerView recyclerRecientes = rootView.findViewById(R.id.recyclerList);
        LinearLayoutManager layoutManager = new LinearLayoutManager(getContext());
        recyclerRecientes.setLayoutManager(layoutManager);

        ListasCreadasAdapter listasCreadasAdapter = new ListasCreadasAdapter(getContext());
        recyclerRecientes.setAdapter(listasCreadasAdapter);

        Button botonAtras = rootView.findViewById(R.id.btnAtras);
        botonAtras.setOnClickListener(v -> dismiss()); // Cierra el diálogo

        return rootView;
    }
}