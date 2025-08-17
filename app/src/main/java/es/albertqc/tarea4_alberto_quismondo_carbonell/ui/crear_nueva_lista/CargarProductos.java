package es.albertqc.tarea4_alberto_quismondo_carbonell.ui.crear_nueva_lista;

import android.content.Context;
import android.os.AsyncTask;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;

import javax.net.ssl.HttpsURLConnection;
/*
* en esta clase se extiende AsyncTask que descarga los productos desde una URL
* y devuelve un JSONArray con la información de los productos.
 */
public class CargarProductos extends AsyncTask<Void, Void, JSONArray> {

    private Context context;

    public CargarProductos(Context context) {
        this.context = context;
    }

    @Override
    protected JSONArray doInBackground(Void... voids) {
        boolean conectado = false; // variable para comprobar conexión
        ListaProductosManager metodosNuevaLista = new ListaProductosManager(context.getApplicationContext());
        conectado = metodosNuevaLista.comprobarConexion();

        //si tenemos conexion, cargamos productos
        if (conectado == true) {
            try {
                // URL del archivo JSON
                URL url = new URL("https://fp.cloud.riberadeltajo.es/listacompra/listaproductos.json");
                URLConnection urlConnection = (HttpsURLConnection) url.openConnection();

                // abrir la conexión y leer los datos
                InputStream is = new BufferedInputStream(urlConnection.getInputStream());

                // convertir el flujo de entrada en una cadena de texto
                ByteArrayOutputStream bo = new ByteArrayOutputStream();
                int i = is.read();
                while (i != -1) {
                    bo.write(i);
                    i = is.read();
                }

                // parsear el JSON recibido
                String json = new String(bo.toByteArray(), "UTF-8");
                JSONObject jsonObject = new JSONObject(json);
                JSONArray jsonArray = jsonObject.getJSONArray("productos");

                // iterar sobre los productos y extraer los datos
                for (int j = 0; j < jsonArray.length(); j++) {
                    JSONObject jsonObject1 = jsonArray.getJSONObject(j);
                    String nombre = jsonObject1.getString("nombre");
                    String descripcion = jsonObject1.getString("descripcion");
                    String imagen = jsonObject1.getString("imagen");
                    Double precio = jsonObject1.getDouble("precio");
                }
                return jsonArray;

            } catch (MalformedURLException e) {
                throw new RuntimeException(e);
            } catch (IOException e) {
                throw new RuntimeException(e);
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }
        }
        return null;
    }


    @Override
    protected void onPostExecute(JSONArray jsonArray) {
        // para cuando la descarga de datos ha terminado
        super.onPostExecute(jsonArray);
    }

    // método para obtener las rutas de las imágenes de los productos
    public String[] obtenerRutaImags(JSONArray jsonArray) {
        String[] rutaImagenes = new String[jsonArray.length()];

        // iterar para extraer las rutas de las imágenes
        for (int j = 0; j < jsonArray.length(); j++) {
            JSONObject jsonObject = null;
            try {
                jsonObject = jsonArray.getJSONObject(j);
                String rutaImagen = jsonObject.getString("imagen");
                rutaImagenes[j] = rutaImagen;
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }
        }
        return rutaImagenes;
    }


}