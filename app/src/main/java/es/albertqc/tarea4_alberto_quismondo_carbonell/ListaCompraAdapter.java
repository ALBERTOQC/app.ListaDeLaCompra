package es.albertqc.tarea4_alberto_quismondo_carbonell;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class ListaCompraAdapter extends RecyclerView.Adapter<ListaCompraAdapter.ListaCompraViewHolder> {

    private List<Producto> productos;
    private Producto selectedProduct;

    // Modificación del constructor para aceptar una lista de productos
    public ListaCompraAdapter(List<Producto> productos) {
        this.productos = productos;
    }

    @NonNull
    @Override
    public ListaCompraViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_producto, parent, false);
        return new ListaCompraViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ListaCompraViewHolder holder, int position) {
        Producto producto = productos.get(position);
        holder.tvNombre.setText(producto.getNombre());
        holder.edtCantidadProducto.setText(String.valueOf(producto.getCantidad())); // Muestra la cantidad

        holder.itemView.setOnClickListener(v -> selectedProduct = producto); // Seleccionar el producto al hacer click
    }

    @Override
    public int getItemCount() {
        return productos.size();
    }

    // Método para obtener el producto seleccionado
    public Producto getSelectedProduct() {
        return selectedProduct;
    }

    // Método para actualizar los datos en el adaptador
    public void updateData(List<Producto> newProductos) {
        this.productos = newProductos;
        notifyDataSetChanged();
    }

    public static class ListaCompraViewHolder extends RecyclerView.ViewHolder {
        TextView tvNombre;
        EditText edtCantidadProducto;

        public ListaCompraViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNombre = itemView.findViewById(R.id.tvNombre);
            edtCantidadProducto = itemView.findViewById(R.id.edtCantidadProducto);
        }
    }
}


