package es.albertqc.tarea4_alberto_quismondo_carbonell.ui.home;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import android.database.sqlite.SQLiteDatabase;


import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

import es.albertqc.tarea4_alberto_quismondo_carbonell.CrearListaCompra;
import es.albertqc.tarea4_alberto_quismondo_carbonell.DatosListas;
import es.albertqc.tarea4_alberto_quismondo_carbonell.JsonDescarga;
import es.albertqc.tarea4_alberto_quismondo_carbonell.Producto;
import es.albertqc.tarea4_alberto_quismondo_carbonell.databinding.FragmentHomeBinding;

// HomeFragment.java
public class HomeFragment extends Fragment {

    private FragmentHomeBinding binding;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        // Inflamos el layout utilizando el binding
        binding = FragmentHomeBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        // Configuramos el botón para crear una nueva lista
        binding.btnCrearLista.setOnClickListener(v -> {
            String listaTitulo = binding.edtListaTitulo.getText().toString();
            Intent intent = new Intent(getActivity(), CrearListaCompra.class);
            intent.putExtra("tituloLista", listaTitulo);
            startActivity(intent);
        });

        // Configuramos el botón para listar los datos de la base de datos
        binding.btnListar.setOnClickListener(v -> {
            listarDatos();
        });

        return root;
    }

    private void listarDatos() {
        // Instancia de la clase DatosListas para interactuar con la base de datos
        DatosListas datosListas = new DatosListas(getContext());

        // Obtener las listas desde la base de datos
        List<String> listas = datosListas.obtenerListas();

        // Mostrar las listas en el TextView
        StringBuilder listado = new StringBuilder();
        for (String lista : listas) {
            listado.append(lista).append("\n");
        }

        // Establecer el texto en el TextView de listado
        binding.tvListado.setText(listado.toString());
    }

    @Override
    public void onResume() {
        super.onResume();
        // Limpiar el campo de texto al volver
        if (binding != null) {
            binding.edtListaTitulo.setText("");
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null; // Limpiamos el binding cuando la vista se destruye
    }
}





