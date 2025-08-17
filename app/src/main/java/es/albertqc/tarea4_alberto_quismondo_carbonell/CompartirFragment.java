package es.albertqc.tarea4_alberto_quismondo_carbonell;

import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.provider.ContactsContract;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

public class CompartirFragment extends Fragment {

    private ListView listViewListas;
    private FloatingActionButton fab;
    private List<String> listasCompra; // Lista para almacenar las listas de compra
    private String listaSeleccionada; // Variable para guardar la lista seleccionada

    private static final int REQUEST_CONTACT = 1;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_compartir, container, false);

        listViewListas = view.findViewById(R.id.listViewListas);
        fab = view.findViewById(R.id.fab);

        // Cargar listas de la base de datos
        listasCompra = cargarListasDesdeBaseDeDatos();

        if (listasCompra != null && !listasCompra.isEmpty()) {
            ArrayAdapter<String> adapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_list_item_1, listasCompra);
            listViewListas.setAdapter(adapter);

            // Manejar la selección de una lista
            listViewListas.setOnItemClickListener((parent, view1, position, id) ->
                    listaSeleccionada = listasCompra.get(position)
            );
        } else {
            Toast.makeText(getContext(), "No hay listas de compra disponibles.", Toast.LENGTH_SHORT).show();
        }

        // Configurar el FAB para enviar SMS
        fab.setOnClickListener(v -> {
            if (listaSeleccionada == null) {
                Toast.makeText(getContext(), "Selecciona una lista antes de compartir.", Toast.LENGTH_SHORT).show();
            } else {
                abrirContactos();
            }
        });

        return view;
    }

    private List<String> cargarListasDesdeBaseDeDatos() {
        DatosListas dbHelper = new DatosListas(getContext());
        return dbHelper.obtenerListas(); // Método que obtiene las listas de compra
    }

    private void abrirContactos() {
        Intent intent = new Intent(Intent.ACTION_PICK, ContactsContract.Contacts.CONTENT_URI);
        startActivityForResult(intent, REQUEST_CONTACT);
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == REQUEST_CONTACT && data != null && data.getData() != null) {
            Uri contactoUri = data.getData();
            String numeroTelefono = obtenerTelefonoDesdeContacto(contactoUri);

            if (numeroTelefono != null) {
                enviarListaPorSMS(numeroTelefono);
            } else {
                Toast.makeText(getContext(), "No se pudo obtener el número de teléfono.", Toast.LENGTH_SHORT).show();
            }
        } else {
            Toast.makeText(getContext(), "No se seleccionó ningún contacto.", Toast.LENGTH_SHORT).show();
        }
    }

    private String obtenerTelefonoDesdeContacto(Uri contactoUri) {
        String numeroTelefono = null;
        Cursor cursor = null;

        try {
            cursor = getContext().getContentResolver().query(contactoUri, null, null, null, null);
            if (cursor != null && cursor.moveToFirst()) {
                int indiceTelefono = cursor.getColumnIndex(ContactsContract.CommonDataKinds.Phone.NUMBER);
                if (indiceTelefono != -1) {
                    numeroTelefono = cursor.getString(indiceTelefono);
                }
            }
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
        return numeroTelefono;
    }

    private void enviarListaPorSMS(String numeroTelefono) {
        DatosListas datosListas = new DatosListas(getContext());
        List<Producto> productos = datosListas.obtenerProductosDeLista(listaSeleccionada);

        StringBuilder mensaje = new StringBuilder("Aquí tienes la lista de compra:\n");
        for (Producto producto : productos) {
            mensaje.append("- ").append(producto.getNombre()).append(": ")
                    .append(producto.getCantidad()).append("\n");
        }

        Intent intent = new Intent(Intent.ACTION_SENDTO, Uri.parse("smsto:" + numeroTelefono));
        intent.putExtra("sms_body", mensaje.toString());
        startActivity(intent);
    }
}
