package es.albertqc.tarea4_alberto_quismondo_carbonell.ui.slideshow;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.io.IOException;

import es.albertqc.tarea4_alberto_quismondo_carbonell.DatosListas;
import es.albertqc.tarea4_alberto_quismondo_carbonell.R;

public class SlideshowFragment extends Fragment {

    private static final int PICK_IMAGE_REQUEST = 1;
    private ImageView imageViewFoto;
    private EditText editTextNombreArticulo, editTextDescripcion, editTextPrecio;
    private Uri imageUri;

    private DatosListas dbHelper;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_slideshow, container, false);

        dbHelper = new DatosListas(getContext());

        imageViewFoto = root.findViewById(R.id.image_view_foto);
        editTextNombreArticulo = root.findViewById(R.id.edit_text_nombre_articulo);
        editTextDescripcion = root.findViewById(R.id.edit_text_descripcion);
        editTextPrecio = root.findViewById(R.id.edit_text_precio);

        Button buttonCargarFoto = root.findViewById(R.id.button_cargar_foto);
        Button buttonGuardarArticulo = root.findViewById(R.id.button_guardar_articulo);

        buttonCargarFoto.setOnClickListener(v -> abrirGaleria());
        buttonGuardarArticulo.setOnClickListener(v -> guardarArticulo());

        return root;
    }

    private void abrirGaleria() {
        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        startActivityForResult(intent, PICK_IMAGE_REQUEST);
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_IMAGE_REQUEST && resultCode == getActivity().RESULT_OK && data != null && data.getData() != null) {
            imageUri = data.getData();
            try {
                Bitmap bitmap = MediaStore.Images.Media.getBitmap(getActivity().getContentResolver(), imageUri);
                imageViewFoto.setImageBitmap(bitmap);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    private void guardarArticulo() {
        String nombreArticulo = editTextNombreArticulo.getText().toString().trim();
        String descripcion = editTextDescripcion.getText().toString().trim();
        String precioStr = editTextPrecio.getText().toString().trim();

        if (nombreArticulo.isEmpty() || descripcion.isEmpty() || precioStr.isEmpty() || imageUri == null) {
            Toast.makeText(getContext(), "Por favor, rellena todos los campos y selecciona una foto", Toast.LENGTH_SHORT).show();
            return;
        }

        double precio = Double.parseDouble(precioStr);

        // Llamamos método de la base de datos
        dbHelper.insertarNuevoArticulo(nombreArticulo, descripcion, precio, imageUri.toString());
        Toast.makeText(getContext(), "Artículo guardado", Toast.LENGTH_SHORT).show();
        limpiarCampos();
    }


    private void limpiarCampos() {
        editTextNombreArticulo.setText("");
        editTextDescripcion.setText("");
        editTextPrecio.setText("");
        imageViewFoto.setImageResource(R.drawable.ic_menu_camera);
        imageUri = null;
    }
}

