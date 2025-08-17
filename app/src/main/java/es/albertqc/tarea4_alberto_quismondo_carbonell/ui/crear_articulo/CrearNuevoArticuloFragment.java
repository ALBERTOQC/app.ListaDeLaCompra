package es.albertqc.tarea4_alberto_quismondo_carbonell.ui.crear_articulo;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.PickVisualMediaRequest;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import es.albertqc.tarea4_alberto_quismondo_carbonell.R;
import es.albertqc.tarea4_alberto_quismondo_carbonell.databinding.FragmentCrearNuevoArticuloBinding;
import es.albertqc.tarea4_alberto_quismondo_carbonell.ui.crear_nueva_lista.Productos;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.ArrayList;

/*
 *  Esta clase representa un fragmento que permite al usuario crear un nuevo artículo introduciendo un nombre,
 *  descripción, precio y seleccionando una imagen desde la galería.
 *  Al pulsar el botón, se comprueba si los datos son válidos y si el producto ya existe.
 *  Si no existe, se guarda en la base de datos desde InsertarArticuloBD
 */
public class CrearNuevoArticuloFragment extends Fragment {

    public FragmentCrearNuevoArticuloBinding binding;
    private ActivityResultLauncher<PickVisualMediaRequest> pickImagenes;// Objeto para lanzar el selector de imágenes
    Bitmap imagen; // Imagen seleccionada en formato Bitmap
    byte[] imagBytes; // Imagen convertida en bytes para guardar en BBDD
    String nombreArt;
    String descripArt;
    String imagArt;
    String precioArt;
    Double precioDoubleArt;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Registramos el selector de imágenes desde la galería
        pickImagenes = registerForActivityResult(new ActivityResultContracts.PickVisualMedia(), uri -> {
            if (uri != null) {
                try {
                    // Abrimos el input stream de la imagen y la convertimos a Bitmap
                    InputStream inputStream = requireContext().getContentResolver().openInputStream(uri);
                    imagen = BitmapFactory.decodeStream(inputStream);
                } catch (FileNotFoundException e) {
                    throw new RuntimeException(e);
                }
            }
        });
    }

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        CrearNuevoArticuloViewModel crearProductoViewModel =
                new ViewModelProvider(this).get(CrearNuevoArticuloViewModel.class);

        binding = FragmentCrearNuevoArticuloBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        ImageView seleccionarImagen = binding.imagProdu;

        //se lanza el selector de imagen
        seleccionarImagen.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                pickImagenes.launch(new PickVisualMediaRequest());
            }
        });

        //para cargar y procesar la imagen
        pickImagenes = registerForActivityResult(new ActivityResultContracts.PickVisualMedia(), uri -> {
            if (uri != null) {
                try {
                    InputStream inputStream = requireContext().getContentResolver().openInputStream(uri);
                    imagen = BitmapFactory.decodeStream(inputStream);

                    int alto = imagen.getHeight();
                    int ancho = imagen.getWidth();
                    //mostramos la imagen seleccionada en el ImageView
                    seleccionarImagen.setImageBitmap(imagen);

                    // convertimos la imagen a bytes
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    imagen.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                    imagBytes = byteArrayOutputStream.toByteArray();

                    // guardamos una cadena
                    imagArt = imagBytes.toString();

                } catch (FileNotFoundException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        //guardamos el texto del nombre del producto
        EditText nombreProduct = binding.nombProduc;
        final String[] nombreProducto = {""};
        nombreProduct.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                nombreProducto[0] = s.toString();
                nombreArt = nombreProducto[0].toString();
            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });

        // guardamos el texto de la descripción
        EditText descripProduc = binding.descripProduc;
        final String[] valorDescripcion = {""};
        descripProduc.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                valorDescripcion[0] = s.toString();
                descripArt = valorDescripcion[0].toString();
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        // EditText para el precio, con filtro para permitir solo dígitos y punto
        EditText precioProduc = binding.precioProduc;
        final CharSequence[] valorPrecio = new CharSequence[1];
        InputFilter filtroPrecio = new InputFilter() {
            @Override
            public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend) {
                for (int i = start; i < end; i++) {

                    if (!Character.isDigit(source.charAt(i)) && source.charAt(i) != '.') {
                        return "";  // Evitamos cualquier carácter no válido
                    }
                }

                return null;
            }
        };

        // Capturamos el precio introducido en texto
        precioProduc.setFilters(new InputFilter[]{filtroPrecio});
        precioProduc.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                valorPrecio[0] = s;

            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });

        // botón para guardar el producto
        Button botonAgregarProducto = binding.btnNuevProd;
        botonAgregarProducto.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ArrayList<Productos> nuevoProducto = new ArrayList<>();

                // validaciones para que no falte ningún campo ni la imagen
                if (nombreProduct.getText().toString().isEmpty() ||
                        descripProduc.getText().toString().isEmpty() ||
                        precioProduc.getText().toString().isEmpty()) {
                    Toast.makeText(getContext(), "POR FAVOR COMPLETA LOS CAMPOS", Toast.LENGTH_LONG).show();
                    return;
                }
                if (imagen == null) {
                    Toast.makeText(getContext(), "POR FAVOR INTRODUCE UNA IMAGEN", Toast.LENGTH_LONG).show();
                    return;
                }


                try {
                    precioArt = precioProduc.getText().toString();
                    precioDoubleArt = Double.parseDouble(precioArt);
                } catch (NumberFormatException e) {
                    Toast.makeText(getContext(), "EL PRECIO NO ES CORRECTO", Toast.LENGTH_LONG).show();
                }

                // Creamos el objeto Producto y lo añadimos a la lista temporal
                Productos producto = new Productos(nombreProduct.getText().toString(), descripProduc.getText().toString(), imagBytes, precioDoubleArt);

                nuevoProducto.add(producto);

                // Asistente para la base de datos
                InsetarArticuloBD insertarArtiduloBDtres = new InsetarArticuloBD(getContext());

                // Comprobamos si el producto ya existe
                if (insertarArtiduloBDtres.comprobarProductoExiste(nuevoProducto) == true) {
                    Toast.makeText(getContext(), "ESTE PRODUCTO YA EXISTE", Toast.LENGTH_LONG).show();
                } else {
                    // insertamos el producto en la BBDD
                    insertarArtiduloBDtres.agregarProductoALista(nombreProduct.getText());
                    insertarArtiduloBDtres.agregarProducto(nuevoProducto);
                    Toast.makeText(getContext(), "¡¡¡PRODUCTO CREADO!!!", Toast.LENGTH_LONG).show();

                    // reseteamos los campos
                    seleccionarImagen.setImageResource(R.drawable.ic_menu_gallery);
                    nombreProduct.setText("");
                    descripProduc.setText("");
                    precioProduc.setText("");
                }
            }
        });
        return root;

    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
