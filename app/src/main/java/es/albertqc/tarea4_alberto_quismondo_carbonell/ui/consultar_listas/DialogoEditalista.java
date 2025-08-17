package es.albertqc.tarea4_alberto_quismondo_carbonell.ui.consultar_listas;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.GridLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import es.albertqc.tarea4_alberto_quismondo_carbonell.R;
import java.util.ArrayList;
/*
 * Crea dinámicamente una rejilla (GridLayout) con los productos y sus cantidades.
 * Al guardar, actualiza la base de datos con los nuevos valores.
 * Notifica al listener (EditarListener) para recargar la vista.
 */
public class DialogoEditalista extends DialogFragment {
    private ArrayList<String> listaCampos;
    private ArrayList<String> datosFila;
    private ArrayList<String> valoresModificados;

    private EditText editxtEditar;

    public void mandarDatos(ArrayList<String> listaCampos, ArrayList<String> datosFila) {
        this.listaCampos = new ArrayList<>(listaCampos);
        this.datosFila = new ArrayList<>(datosFila);
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.dialogo_editalista, container, false);
        GridLayout gridEditalista = (GridLayout) view.findViewById(R.id.gridEditalist);
        gridEditalista.setColumnCount(2);
        gridEditalista.setRowCount(listaCampos.size() + 2);

        valoresModificados = new ArrayList<>();

        // Título del diálogo
        TextView etiquetaTitulo = new TextView(getContext());
        etiquetaTitulo.setText("Edita tu lista y pulsa Aceptar");
        etiquetaTitulo.setTextSize(20);
        GridLayout.LayoutParams parametrosTitulo = new GridLayout.LayoutParams();
        parametrosTitulo.columnSpec = GridLayout.spec(0, 2);
        etiquetaTitulo.setLayoutParams(parametrosTitulo);
        gridEditalista.addView(etiquetaTitulo);

        // Rellenar el gridEditaLista con campos de producto + cantidad
        for (int i = 2; i < listaCampos.size(); i++) {
            int indiceActual = i;
            if (i < datosFila.size()) {
                TextView etiquetaCampos = new TextView(getContext());
                etiquetaCampos.setTextSize(20);
                etiquetaCampos.setText((CharSequence) listaCampos.get(i));
                gridEditalista.addView(etiquetaCampos);

                editxtEditar = new EditText(getContext());
                editxtEditar.setTextSize(20);

                // Verificar si el índice está dentro de los límites de datosFila
                if (i < datosFila.size()) {
                    editxtEditar.setText((CharSequence) datosFila.get(i));
                    valoresModificados.add(editxtEditar.getText().toString());
                }

                editxtEditar.addTextChangedListener(new TextWatcher() {
                    @Override
                    public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

                    @Override
                    public void onTextChanged(CharSequence s, int start, int before, int count) {
                        valoresModificados.set(indiceActual - 2, s.toString());
                    }

                    @Override
                    public void afterTextChanged(Editable s) {}
                });

                gridEditalista.addView(editxtEditar);
            }
        }

        // Botón cerrar
        Button salir = new Button(getContext());
        salir.setText("Cerrar");
        salir.setOnClickListener(v -> dismiss());
        gridEditalista.addView(salir);

        // Botón aceptar
        Button guardar = new Button(getContext());
        guardar.setText("Aceptar");
        guardar.setOnClickListener(v -> {
            ConsultaListasCompraBD asistenteDos = new ConsultaListasCompraBD(getContext());
            String nombre = (String) datosFila.get(0);
            String fecha = datosFila.get(1);
            asistenteDos.actualizarLista(nombre, fecha, valoresModificados);
            dismiss();
        });

        gridEditalista.addView(guardar);

        return view;
    }

}
