package es.albertqc.tarea4_alberto_quismondo_carbonell;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ProductoAdapter extends RecyclerView.Adapter<ProductoAdapter.ProductoViewHolder> {

    private List<Producto> productos;

    public ProductoAdapter(List<Producto> productos) {
        this.productos = productos;
    }

    @NonNull
    @Override
    public ProductoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_producto, parent, false);
        return new ProductoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProductoViewHolder holder, int position) {
        Producto producto = productos.get(position);

        holder.tvNombre.setText(producto.getNombre());
        holder.etCantidad.setText(String.valueOf(producto.getCantidad()));

        holder.etCantidad.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}

            @Override
            public void afterTextChanged(Editable s) {
                try {
                    int cantidad = Integer.parseInt(s.toString());
                    producto.setCantidad(cantidad);
                } catch (NumberFormatException e) {
                    producto.setCantidad(0); // Si no es un número válido, lo dejamos en 0
                }
            }
        });
    }

    @Override
    public int getItemCount() {
        return productos.size();
    }

    public Producto getProductoAt(int position) {
        return productos.get(position);
    }

    public static class ProductoViewHolder extends RecyclerView.ViewHolder {
        TextView tvNombre;
        EditText etCantidad;

        public ProductoViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNombre = itemView.findViewById(R.id.tvNombre);
            etCantidad = itemView.findViewById(R.id.edtCantidadProducto);
        }
    }
}



