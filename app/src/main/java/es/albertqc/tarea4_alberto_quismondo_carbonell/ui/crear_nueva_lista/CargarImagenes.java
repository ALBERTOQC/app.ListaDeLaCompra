package es.albertqc.tarea4_alberto_quismondo_carbonell.ui.crear_nueva_lista;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.AsyncTask;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;

// Esta clase extiende AsyncTask que descarga las imágenes de los productos

public class CargarImagenes extends AsyncTask<Void, Void, ArrayList<byte[]>> {

    private Context context;
    private String[] rutaImags;


    // contructor que recibe contexto, rutas de las imágenes y el listener
    public CargarImagenes(Context context, String[] rutaImagenes) {
        this.context = context;
        this.rutaImags = rutaImagenes;
    }

    @Override
    protected ArrayList<byte[]> doInBackground(Void... voids) {
        // lista para almacenar las imágenes convertidas en bytes
        ArrayList<byte[]> imagsBytes = new ArrayList<>();

        // descargar y convertir imágenes de los productos
        for (int i = 0; i < rutaImags.length; i++) {
            try {
                URL url = new URL("https://fp.cloud.riberadeltajo.es/listacompra/images/" + rutaImags[i]);
                HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                connection.setDoInput(true);
                connection.connect();
                InputStream input = connection.getInputStream();
                Bitmap bitmap = BitmapFactory.decodeStream(input);

                // pasa la imagen Bitmap a un array de bytes
                ByteArrayOutputStream stream = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, stream);
                imagsBytes.add(stream.toByteArray());
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        return imagsBytes;
    }


    @Override
    protected void onPostExecute(ArrayList<byte[]> imagenesEnBytes) {
        // para cuando la descarga de las imágenes ha terminado
        super.onPostExecute(imagenesEnBytes);

    }
}