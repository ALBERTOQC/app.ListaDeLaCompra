package es.albertqc.tarea4_alberto_quismondo_carbonell.ui.compartir_lista;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import es.albertqc.tarea4_alberto_quismondo_carbonell.R;
import es.albertqc.tarea4_alberto_quismondo_carbonell.ui.consultar_listas.ConsultaListasCompraBD;
import es.albertqc.tarea4_alberto_quismondo_carbonell.ui.consultar_listas.Listas;
import java.util.ArrayList;
/*
 * Muestra las listas almacenadas.
 * Cada una tiene un botón que lanza el DialogoEnviarLista para elegir cómo enviarla.
 */
public class SeleccionaListaAdapter extends RecyclerView.Adapter<SeleccionaListaAdapter.ViewHolder> {
    Context context;  // Contexto de la aplicación que utiilizamos para inflar vistas y acceder a recursos.
    LayoutInflater inflater; // Inflador de vistas para crear los elementos del RecyclerView.
    ConsultaListasCompraBD consultaListasCompraBD;  // Instancia de la clase que gestiona la base de datos para obtener las listas recientes.
    ArrayList<Listas> datosListas;  // Listas que se mostrarán en el RecyclerView.
    String numeroContacto;  // Número de contacto asociado a la lista.
    String nombreContacto; // Nombre del contacto asociado a la lista.

    // Constructor que inicializa los parámetros para crear el adaptador.
    // Se pasa el contexto, el número de contacto y el nombre de contacto como parámetros.
    public SeleccionaListaAdapter(Context context, String numeroContacto, String nombreContacto) {
        this.context = context; // Guardamos el contexto para usarlo más tarde.
        this.inflater = LayoutInflater.from(context); // Usamos el contexto para obtener el inflador de vistas.
        this.consultaListasCompraBD = new ConsultaListasCompraBD(context); // Instanciamos el asistente de la base de datos.
        this.datosListas = consultaListasCompraBD.listasYaRegistradas();  // Obtenemos las listas recientes desde la base de datos.
        this.numeroContacto = numeroContacto; // Guardamos el número de contacto.
        this.nombreContacto = nombreContacto;  // Guardamos el nombre del contacto.
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = inflater.inflate(R.layout.item_seleccionar, parent, false);
        return  new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        Listas listasRecientes = datosListas.get(position);
        String nombreLista = listasRecientes.getNombreLista();

        holder.nombreSeleccionar.setText(nombreLista);
        holder.compartetuLista.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                DialogoEnviarLista dialogoMandar = new DialogoEnviarLista(numeroContacto, nombreContacto, nombreLista);
                dialogoMandar.show(((FragmentActivity) context).getSupportFragmentManager(), "DialogoEnviarLista");
            }
        });
    }

    @Override
    public int getItemCount() {
        // Devolvemos el tamaño de la lista de datos, para que RecyclerView sepa cuántos elementos tiene que mostrar
        return datosListas.size();
    }

    //se encarga de mantener las vistas de cada item en el RecyclerView
    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView nombreSeleccionar;  // Componentes de texto para mostrar nombre
        ImageButton compartetuLista; // Botón para compartir la lista

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            nombreSeleccionar = itemView.findViewById(R.id.nombreConctac); // Referencia al TextView para el nombre de la lista
            compartetuLista = itemView.findViewById(R.id.compartirList); // Referencia al botón para compartir la lista

        }
    }
}
