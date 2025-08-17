package es.albertqc.tarea4_alberto_quismondo_carbonell;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import es.albertqc.tarea4_alberto_quismondo_carbonell.ListaCompraAdapter;
import es.albertqc.tarea4_alberto_quismondo_carbonell.R;
import es.albertqc.tarea4_alberto_quismondo_carbonell.Producto;

public class SelectListDialogFragment extends DialogFragment {

    private List<Producto> listaProductos;
    private ListaCompraAdapter adapter;

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        // Crear el diálogo utilizando un Builder
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());

        // Inflar el layout para el diálogo
        LayoutInflater inflater = getActivity().getLayoutInflater();
        View view = inflater.inflate(R.layout.dialog_select_list, null);

        // Configurar el RecyclerView con la lista de productos
        RecyclerView recyclerView = view.findViewById(R.id.recyclerViewListas);
        recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        adapter = new ListaCompraAdapter(listaProductos);
        recyclerView.setAdapter(adapter);

        // Botón Aceptar
        Button btnAceptar = view.findViewById(R.id.btnAceptar);
        btnAceptar.setOnClickListener(v -> {
            // Aquí puedes obtener el producto seleccionado
            Producto productoSeleccionado = adapter.getSelectedProduct();
            if (productoSeleccionado != null) {
                // Realizar alguna acción con el producto seleccionado, por ejemplo, mostrar un Toast
                Toast.makeText(getActivity(), "Lista seleccionada: " + productoSeleccionado.getNombre(), Toast.LENGTH_SHORT).show();
                // Cerrar el diálogo
                dismiss();
            } else {
                Toast.makeText(getActivity(), "Por favor selecciona una lista", Toast.LENGTH_SHORT).show();
            }
        });

        builder.setView(view);
        return builder.create();
    }

    public void setListaProductos(List<Producto> lista) {
        this.listaProductos = lista;
    }
}
