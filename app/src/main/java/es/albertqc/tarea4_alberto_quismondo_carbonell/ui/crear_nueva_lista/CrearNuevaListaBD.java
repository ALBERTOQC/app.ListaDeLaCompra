package es.albertqc.tarea4_alberto_quismondo_carbonell.ui.crear_nueva_lista;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.annotation.Nullable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
/*
* Se crean las tablas de productos (t_productos) y listas de compra (t_listas).
* Se comprueba si la tabla de productos tiene datos para inicializarla si está vacía.
* Se pueden insertar productos por defecto en la tabla.
* Permite consultar productos existentes, obtener sus nombres y construir objetos Producto.
* Gestiona la tabla de listas:
*    -Crea la tabla si no existe.
*    -Añade columnas dinámicamente con los nombres de los productos.
*    -Introduce una nueva lista con los productos y sus unidades.
*    -Consulta metadatos como nombres de columnas.
 */
public class CrearNuevaListaBD extends SQLiteOpenHelper {

    // aqui definimos las constantes de configuración de la BD
    private static final int DATABASE_VERSION = 1;
    private static final String DATABASE_NOMBRE = "productos.db";
    public static final String TABLE_PRODUCTOS = "t_productos";

    public static final String TABLE_LISTAS = "t_listas";
    SQLiteDatabase baseDatos;

    // constructor que se enlaza con el archivo productos.db
    public CrearNuevaListaBD(@Nullable Context context) {
        super(context, DATABASE_NOMBRE, null, DATABASE_VERSION);

    }

    // se ejecuta la primera vez que se crea la base de datos
    @Override
    public void onCreate(SQLiteDatabase baseDatos) {
        creaTablaProductos(baseDatos);
    }

    // Crea la tabla de productos con nombre, descripción, imagen y precio
    private void creaTablaProductos(SQLiteDatabase baseDatos) {
        String CREATE_TABLE_PRODUCTOS = "CREATE TABLE " + TABLE_PRODUCTOS + " (" +
                "NOMBRE TEXT, " +
                "DESCRIPCION TEXT, " +
                "IMAGEN BLOB, " +
                "PRECIO REAL);";
        baseDatos.execSQL(CREATE_TABLE_PRODUCTOS);
    }

    @Override
    public void onUpgrade(SQLiteDatabase baseDatos, int i, int i1) {
        //no se implementa
    }

    //comprobar si contiene datos
    public boolean verificaContenido() {
        baseDatos = this.getReadableDatabase();
        String comprobarDatos = "SELECT count(*) FROM " + TABLE_PRODUCTOS;
        Cursor cursor = baseDatos.rawQuery(comprobarDatos, null);

        if (cursor != null) {
            cursor.moveToFirst();
            int count = cursor.getInt(0);
            cursor.close();
            return count > 0; // true si hay al menos un producto
        }
        return false;
    }

    // Inserta los datos iniciales de productos en la tabla
    public void insertarDatosOriginales(ArrayList<Productos> datosAInsertar) {
        baseDatos = this.getWritableDatabase();

        baseDatos.beginTransaction();

        for (int i = 0; i < datosAInsertar.size(); i++) {
            Productos producto = datosAInsertar.get(i);
            ContentValues values = new ContentValues();
            String nombreConEspacios = producto.getNombre();
            String nombreSinEspacios = nombreConEspacios.replace(" ", "");
            values.put("nombre", nombreSinEspacios);
            values.put("descripcion", producto.getDescripcion());
            values.put("imagen", producto.getImagen());
            values.put("precio", producto.getPrecio());

            baseDatos.insert(TABLE_PRODUCTOS, null, values);
        }
        baseDatos.setTransactionSuccessful();
        baseDatos.endTransaction();
    }

    // Devuelve todos los productos actuales en la base de datos
    public ArrayList<Productos> consultarDatosTabla() {
        ArrayList<Productos> datosActuales = new ArrayList<>();
        baseDatos = this.getWritableDatabase();
        String sentencia = "SELECT * FROM " + TABLE_PRODUCTOS;

        baseDatos.beginTransaction();

        try {
            Cursor cursor = baseDatos.rawQuery(sentencia, null);

            int columnIndexNombre = cursor.getColumnIndex("NOMBRE");
            int columnIndexDescripcion = cursor.getColumnIndex("DESCRIPCION");
            int columnIndexImagen = cursor.getColumnIndex("IMAGEN");
            int columnIndexPrecio = cursor.getColumnIndex("PRECIO");

            // se recorre el cursor y se crean objetos Producto
            while (cursor.moveToNext()) {
                String nombre = cursor.getString(columnIndexNombre);
                String descripcion = cursor.getString(columnIndexDescripcion);
                byte[] imagBytes = cursor.getBlob(columnIndexImagen);
                double precio = cursor.getDouble(columnIndexPrecio);
                Productos producto = new Productos(nombre, descripcion, imagBytes, precio);
                datosActuales.add(producto);
            }
            cursor.close();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            baseDatos.setTransactionSuccessful();
            baseDatos.endTransaction();
        }
        return datosActuales;
    }

    // devuelve un array solo con los nombres de los productos
    public String[] nombresProductos() {
        ArrayList<Productos> datosProductos = consultarDatosTabla();
        String[] nombres = new String[datosProductos.size()];
        for (int i = 0; i < datosProductos.size(); i++) {
            Productos producto = datosProductos.get(i);
            nombres[i] = producto.getNombre();
        }

        return nombres;
    }

    // se crea la tabla de listas con la columna NOMBRELISTA
    public void crearTablaLista() {
        baseDatos = this.getWritableDatabase();

        String crearTablaProductos = "CREATE TABLE IF NOT EXISTS " + TABLE_LISTAS + " (" +
                "NOMBRELISTA TEXT" + " )";
        baseDatos.execSQL(crearTablaProductos);
    }

    // Añade columnas (una por cada producto)
    public void insertarColumnaLista(String[] listaNombres) {
        baseDatos = this.getWritableDatabase();

        for (int i = 0; i < listaNombres.length; i++) {
            String columna = listaNombres[i];
            if (!existeColumnaLista(columna)) {
                String sentenciaAgregarCampos = "ALTER TABLE " + TABLE_LISTAS + " ADD COLUMN " +
                        columna + " TEXT ";
                baseDatos.execSQL(sentenciaAgregarCampos);
            }
        }

    }

    // comprueba si una columna ya existe
    public boolean existeColumnaLista(String columna) {
        Cursor cursor = baseDatos.rawQuery("PRAGMA table_info(" + TABLE_LISTAS + ")", null);
        while (cursor.moveToNext()) {
            int columnIndex = cursor.getColumnIndex("name");

            if (columnIndex != -1) {
                String nombreExistente = cursor.getString(columnIndex);

                if (nombreExistente.equals(columna)) {
                    return true;
                }
            }
        }

        cursor.close();
        return false;

    }

    // Añade una columna llamada FECHA a la tabla
    public void añadirFecha() {
        baseDatos = this.getWritableDatabase();
        String sentenciaFecha = "ALTER TABLE "+ TABLE_LISTAS + " ADD COLUMN " + "FECHA TEXT";
        baseDatos.execSQL(sentenciaFecha);
    }

    // Comprueba si existe la columna FECHA en la tabla listas
    public boolean fechAtabla() {
        Cursor cursor = baseDatos.rawQuery("PRAGMA table_info(" + TABLE_LISTAS + ")", null);

        while (cursor.moveToNext()) {
            String nombreColumna = cursor.getString(cursor.getColumnIndex("name"));

            if ("FECHA".equals(nombreColumna)) {
                cursor.close();
                return true;
            }
        }

        cursor.close();
        return false;
    }

    // comprueba si ya existen columnas de productos
    public boolean comprobarColumnas(String[] listaNombres) {
        baseDatos = this.getWritableDatabase();
        boolean existeColumna = false;
        // verificar si la primera columna de listaNombres ya existe en la tabla
        String nombreColumna = listaNombres[0];
        Cursor cursor = baseDatos.rawQuery("PRAGMA table_info(" + TABLE_LISTAS + ")", null);

        while (cursor.moveToNext()) {
            int columnIndex = cursor.getColumnIndex("name");
            if (columnIndex != -1) {
                String nombreExistente = cursor.getString(columnIndex);


                if (nombreExistente.equals(nombreColumna)) {
                    existeColumna = true;
                    break;
                }
            }
        }
        cursor.close();
        return existeColumna;
    }

    // inserta una nueva lista con su nombre, fecha y productos+unidades
    public void introducirDatosALista(String nombreLista, ArrayList listaNombres, ArrayList<String> datosEditados) {
        baseDatos = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();

        contentValues.put("NOMBRELISTA", nombreLista);

        // Formatea la fecha actual
        Date date = new Date();
        SimpleDateFormat formatoFecha = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
        String fechaFormateada = formatoFecha.format(date);
        contentValues.put("FECHA",fechaFormateada);

        // Insertar cada producto como columna
        for (int i = 0; i < listaNombres.size(); i++) {
            contentValues.put(String.valueOf(listaNombres.get(i)), datosEditados.get(i));
        }
        baseDatos.insert(TABLE_LISTAS, null, contentValues);
        String sentenciaIntroducir = "";
    }

    // Comprueba si ya existe una lista con el mismo nombre
    public boolean validarNombreLista(String nombreLista) {
        baseDatos = this.getWritableDatabase();

        String sentenciaComprobarNombre = "SELECT * FROM " + TABLE_LISTAS + " WHERE "
                + "NOMBRELISTA" + " =?";

        Cursor cursor = baseDatos.rawQuery(sentenciaComprobarNombre, new String[]{nombreLista});
        boolean existeCampo = false;
        if (cursor.getCount() > 0) {
            existeCampo = true;
        } else {
            existeCampo = false;
        }
        return existeCampo;
    }

}