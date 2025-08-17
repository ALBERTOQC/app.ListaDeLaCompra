package es.albertqc.tarea4_alberto_quismondo_carbonell.ui.consultar_listas;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import es.albertqc.tarea4_alberto_quismondo_carbonell.R;
import java.util.ArrayList;
/*
 * Muestra las listas registradas.
 * Cada item nombre, boton eliminar y boton editar
 * Cuando se pulsa eliminar se lanza DialogoEliminalista. Si se confirma, elimina la lista de las BD y del Recycler.
 * Cuando se pulsa editar se lanza DialogoEditalista, muestra los productos y cantidades de la lista y permite modificar los datos y guardarlos.
 */
public class ListasCreadasAdapter extends RecyclerView.Adapter<ListasCreadasAdapter.ViewHolder> {
    Context context;
    ConsultaListasCompraBD consultaListasCompraBD;
    ArrayList<Listas> datosRecientes;
    LayoutInflater inflater;

    public ListasCreadasAdapter(Context context) {
        this.context = context;
        this.consultaListasCompraBD = new ConsultaListasCompraBD(context.getApplicationContext());
        this.datosRecientes = consultaListasCompraBD.listasYaRegistradas(); // Obtiene listas registradas
        this.inflater = LayoutInflater.from(context);
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = inflater.inflate(R.layout.item_listas, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Listas listasRecientes = datosRecientes.get(position);
        String nombre = listasRecientes.getNombreLista();

        holder.nombre.setText(nombre);

        // Botón de eliminar
        holder.botonEliminar.setOnClickListener(v -> {
            DialogoEliminalista dialogoEliminalista = new DialogoEliminalista();
            dialogoEliminalista.setNombre(nombre);
            dialogoEliminalista.setEliminarListasListener(() -> {
                // Elimina la lista
                consultaListasCompraBD.eliminarLista(nombre);
                datosRecientes.remove(holder.getAdapterPosition());
                notifyDataSetChanged(); // Refresca el Recycler
            });
            dialogoEliminalista.show(((AppCompatActivity) context).getSupportFragmentManager(), "DialogoEliminar");
        });

        // Botón de editar
        holder.botonEditar.setOnClickListener(v -> {
            ArrayList<String> listaCampos = consultaListasCompraBD.obtenerProductos();
            ArrayList<String> datosFila = consultaListasCompraBD.consultarFila(nombre);

            DialogoEditalista dialogoEditalista = new DialogoEditalista();
            dialogoEditalista.mandarDatos(listaCampos, datosFila);
            dialogoEditalista.show(((AppCompatActivity) context).getSupportFragmentManager(), "DialogoEditar");
        });
    }

    @Override
    public int getItemCount() {
        return Math.min(datosRecientes.size(), 10); // limito a 10 el número de listas
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView nombre;
        ImageButton botonEditar;
        ImageButton botonEliminar;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            nombre = itemView.findViewById(R.id.nombreList);
            botonEditar = itemView.findViewById(R.id.imgButEditList);
            botonEliminar = itemView.findViewById(R.id.imagButElimList);
        }
    }
}
