package es.albertqc.tarea4_alberto_quismondo_carbonell.ui.crear_nueva_lista;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import java.util.ArrayList;
import java.util.concurrent.ExecutionException;

/*
* esta clase prepara los datos necesarios para la lista de la compra,
* como descargar los productos desde URL (JSON) y las imágenes asociadas.
 */
public class ListaProductosManager{

    private Context context;
    ArrayList<Productos> datosParaTabla = new ArrayList<>();

    public ListaProductosManager(Context context) {
        this.context = context;
    }

    // 1º verificamos la conexión a internet
    public boolean comprobarConexion() {
        boolean conectado = false;
        ConnectivityManager connMgr = (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);
        NetworkInfo networkInfo = connMgr.getActiveNetworkInfo();

        if (networkInfo != null && networkInfo.isConnected()) {
            conectado = true;
        } else {
            conectado = false;
        }
        return conectado;
    }

    // 2º preparamos los datos para ser insertados en la base de datos
    public ArrayList<Productos> prepararDatos() {
        CargarProductos cargarProductos = new CargarProductos(context);
        JSONArray jsonArray = null;
        ArrayList<byte[]> listaImagenes = null;

        try {
            jsonArray = cargarProductos.execute().get();
            String[] rutaImagenes = cargarProductos.obtenerRutaImags(jsonArray);

            // llama al AsyncTask y espera la ejecución
            CargarImagenes cargarImagenes = new CargarImagenes(context, rutaImagenes);
            listaImagenes = cargarImagenes.execute().get();  // para obtener las imágenes desde el AsyncTask

            // crear los objetos Producto y agregarlos a la lista
            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject productoJson = jsonArray.getJSONObject(i);

                String nombre = productoJson.getString("nombre");
                String descripcion = productoJson.getString("descripcion");

                byte[] imagen = listaImagenes.get(i);
                double precio = productoJson.getDouble("precio");

                Productos producto = new Productos(nombre, descripcion, imagen, precio);
                datosParaTabla.add(producto);
            }

        } catch (ExecutionException | InterruptedException | JSONException e) {
            e.printStackTrace();
        }
        return datosParaTabla;
    }

    // 3º crear la tabla y llenarla con datos
    public void crearTablaConDatos() {
        prepararDatos();
        CrearNuevaListaBD crearNuevaListaBD = new CrearNuevaListaBD(context.getApplicationContext());
        crearNuevaListaBD.insertarDatosOriginales(datosParaTabla);
    }

}
