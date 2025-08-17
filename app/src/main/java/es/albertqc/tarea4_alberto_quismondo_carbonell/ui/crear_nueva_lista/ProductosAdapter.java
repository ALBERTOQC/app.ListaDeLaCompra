package es.albertqc.tarea4_alberto_quismondo_carbonell.ui.crear_nueva_lista;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import es.albertqc.tarea4_alberto_quismondo_carbonell.R;
import java.util.ArrayList;
import java.util.Collections;

/*
* Esta clase se utiliza para mostrar los productos en el RecyclerView. Para cada producto,
* permite mostrar la imagen, nombre, descripción, precio y un campo de unidades editable.
 */
public class ProductosAdapter extends RecyclerView.Adapter<ProductosAdapter.ViewHolder>{

    private ArrayList<Productos> lista;
    LayoutInflater inflater;
    Context context;
    CrearNuevaListaBD crearNuevaListaBD;
    private ArrayList listaeditad;
    ArrayList listaNombres;

    public ProductosAdapter(Context context) {
        this.context = context;
        this.inflater = LayoutInflater.from(context);
        this.crearNuevaListaBD = new CrearNuevaListaBD(context.getApplicationContext());
        this.lista = crearNuevaListaBD.consultarDatosTabla();
        this.listaeditad = new ArrayList<>(Collections.nCopies(lista.size(), ""));
        this.listaNombres = new ArrayList<>();
    }

    public ProductosAdapter() {
    }

    // para crear la vista de cada ítem del RecyclerView
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = inflater.inflate(R.layout.item_crear_lista, parent, false);
        return new ViewHolder(view);
    }

    // para vincular los datos con la vista de cada ítem
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Productos producto = lista.get(position);

        String nombre = lista.get(position).getNombre();
        listaNombres.add(nombre);

        byte[] imagenBytes = lista.get(position).getImagen();
        if (imagenBytes != null) {
            Bitmap imagen = BitmapFactory.decodeByteArray(imagenBytes, 0, imagenBytes.length);
            holder.imgProducto.setImageBitmap(imagen);
        }

      // asignar los valores de los productos a las vistas
        holder.txtNombre.setText(producto.getNombre());
        holder.descripcionProducto.setText(producto.getDescripcion());
        holder.precioProducto.setText(String.valueOf(producto.getPrecio()+" Euros"));
        holder.unidadesProducto.setTag(position);

        // aqui se establece un TextWatcher para que detecte cambios en las cantidades de los products
        holder.unidadesProducto.removeTextChangedListener(holder.textWatcher);

        holder.textWatcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}

            @Override
            public void afterTextChanged(Editable s) {
                int posicionAdaptador = (int) holder.unidadesProducto.getTag();
                listaeditad.set(posicionAdaptador, s.toString());
            }
        };

        holder.unidadesProducto.addTextChangedListener(holder.textWatcher);
    }

    // método para obtener la cantidad de ítems
    @Override
    public int getItemCount() {
        return lista.size();
    }

    // métodos para obtener los datos editados y los nombres de los productos
    public ArrayList<String> getListaEdit() {
        return listaeditad;
    }

    public ArrayList getListaNombres() {
        return listaNombres;
    }

    // ViewHolder que representa la vista de cada ítem
    public class ViewHolder extends RecyclerView.ViewHolder {

        ImageView imgProducto;
        EditText unidadesProducto;
        TextWatcher textWatcher;
        TextView descripcionProducto;
        TextView precioProducto;
        TextView txtNombre;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            imgProducto = itemView.findViewById(R.id.imagenProducto);
            unidadesProducto = itemView.findViewById(R.id.unidades);
            descripcionProducto = itemView.findViewById(R.id.etiquetaDescripcion);
            precioProducto = itemView.findViewById(R.id.precio);
            txtNombre = itemView.findViewById(R.id.etiquetaNombre);
            textWatcher = null;
        }
    }
}
