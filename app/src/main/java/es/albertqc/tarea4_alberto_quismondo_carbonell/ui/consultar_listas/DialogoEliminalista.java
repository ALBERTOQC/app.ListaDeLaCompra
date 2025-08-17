package es.albertqc.tarea4_alberto_quismondo_carbonell.ui.consultar_listas;

import android.app.Dialog;
import android.os.Bundle;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;

//diálgo pra eliminar listas registradas
public class DialogoEliminalista extends DialogFragment {

    private String nombre;
    private Runnable eliminarListasListener;

    public void setEliminarListasListener(Runnable eliminarListasListener) {
        this.eliminarListasListener = eliminarListasListener;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        builder.setTitle("Eliminar Lista Seleccionada");
        builder.setMessage("¿Confirma que desea eliminar la lista marcada?");
        builder.setPositiveButton("Eliminar", (dialog, which) -> {
            if (eliminarListasListener != null) {
                eliminarListasListener.run(); // Ejecuta la acción de eliminar
            }
        });
        builder.setNegativeButton("Cancelar", (dialog, which) -> dialog.dismiss());

        return builder.create();
    }
}

