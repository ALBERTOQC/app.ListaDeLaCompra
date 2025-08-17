package es.albertqc.tarea4_alberto_quismondo_carbonell.ui.compartir_lista;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import es.albertqc.tarea4_alberto_quismondo_carbonell.R;
import java.util.ArrayList;

/*
 * Muestra contactos con número de teléfono.
 * Cada contacto tiene un botón para abrir un DialogoSeleccionarListaCompartir.
 */
public class ContactosAdapter extends RecyclerView.Adapter<ContactosAdapter.ViewHolder> {

    ArrayList<Contactos> listaContactos; // Lista con los contactos a mostrar.
    Context context;  // Contexto de la aplicación, necesario para inflar vistas.
    FragmentManager fragmentManager;    // Permite mostrar el diálogo desde el adaptador.

    // Constructor que recibe la lista de contactos, el contexto y el fragmentManager.
    public ContactosAdapter(ArrayList<Contactos> listaContactos, Context context, FragmentManager fragmentManager) {
        this.listaContactos = listaContactos;
        this.context = context;
        this.fragmentManager = fragmentManager;
    }

    // Infla el layout del ítem (item_contacto.xml) y devuelve un nuevo ViewHolder.
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_contacto, parent, false);
        return new ViewHolder(view);
    }

    // Asocia los datos del contacto con el ViewHolder (nombre, número y comportamiento del botón).
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        // Obtenemos el contacto actual
        Contactos contacto = listaContactos.get(position);
        String nombreContacto = contacto.getNombre();
        String numeroContacto = contacto.getNumeroContacto();

        // Mostramos el nombre y el número en sus respectivos TextViews.
        holder.nombreContacto.setText(contacto.getNombre());
        holder.telefonoContacto.setText(contacto.getNumeroContacto());

        holder.botonCompartir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                DialogoSeleccionarListaCompartir dialogoSeleccionarLista = new DialogoSeleccionarListaCompartir(numeroContacto, nombreContacto);
                dialogoSeleccionarLista.show(fragmentManager, "DialogoSeleccionarListaCompartir");
            }
        });

    }

    // Devuelve el número de elementos de la lista de contactos.
    @Override
    public int getItemCount() {
        return listaContactos.size();
    }

    // referencias a los elementos del layout de cada ítem.
    public class ViewHolder extends RecyclerView.ViewHolder {

        TextView nombreContacto; //Vista para mostrar nombre
        TextView telefonoContacto; // Vista para mostrarnúmero.
        ImageButton botonCompartir;  // Botón para compartir el contacto (abre un diálogo).

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            nombreContacto = itemView.findViewById(R.id.contactNomb);
            telefonoContacto = itemView.findViewById(R.id.numeroContact);
            botonCompartir = itemView.findViewById(R.id.btnCompartLista);
        }
    }
}
