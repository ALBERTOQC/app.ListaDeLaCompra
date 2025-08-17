package es.albertqc.tarea4_alberto_quismondo_carbonell.ui.crear_articulo;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.Editable;
import androidx.annotation.Nullable;
import es.albertqc.tarea4_alberto_quismondo_carbonell.ui.crear_nueva_lista.Productos;
import java.text.Normalizer;
import java.util.ArrayList;

/*
* gestiona la base de datos productos.db,
* centrada en insertar productos nuevos en la tabla t_productos, comprobar si ya existen,
* eliminar el último insertado,y añadir dinámicamente columnas a la tabla t_listas con nuevos productos.
* También permite recuperar nombres de columnas de la tabla t_listas
 */
public class InsetarArticuloBD extends SQLiteOpenHelper {

    private static final int DATABASE_VERSION = 1;
    private static final String DATABASE_NOMBRE = "productos.db";
    public static final String TABLE_PRODUCTOS = "t_productos";
    public static final String TABLE_LISTAS = "t_listas";
    SQLiteDatabase baseDatos;

    public InsetarArticuloBD(@Nullable Context context) {
        super(context, DATABASE_NOMBRE, null, DATABASE_VERSION);
    }

    // Agrega una lista de productos a la base de datos (tabla t_productos)
    public void agregarProducto(ArrayList<Productos> nuevoProducto) {
        baseDatos = this.getWritableDatabase();

        for (int i = 0; i < nuevoProducto.size(); i++) {

            Productos producto = nuevoProducto.get(i);
            ContentValues contentValues = new ContentValues();
            // se elimina el espacio del nombre para usarlo como nombre de columna si fuera necesario
            String nombreSinEspacios = producto.getNombre().replace(" ", "");

            contentValues.put("nombre", nombreSinEspacios);
            contentValues.put("descripcion", producto.getDescripcion());
            contentValues.put("imagen",producto.getImagen());
            contentValues.put("precio", producto.getPrecio());

            baseDatos.insert(TABLE_PRODUCTOS, null, contentValues);
        }
    }

    // elimina el último producto añadido a la tabla t_productos (por orden alfabético inverso)
    public void eliminarUltimoRegistro() {
        SQLiteDatabase baseDatos = this.getWritableDatabase();

        // Consulta para obtener el último registro
        String consulta = "SELECT * FROM " + TABLE_PRODUCTOS + " ORDER BY NOMBRE DESC LIMIT 1";
        Cursor cursor = baseDatos.rawQuery(consulta, null);

        if (cursor.moveToFirst()) {
            // Obtiene detalles del último registro (nombre, u otro campo distintivo)
            String nombreUltimoRegistro = cursor.getString(cursor.getColumnIndex("NOMBRE"));
            // Ahora puedes construir la sentencia DELETE
            String sentenciaDelete = "DELETE FROM " + TABLE_PRODUCTOS + " WHERE nombre = '" + nombreUltimoRegistro + "'";
            // Ejecuta la sentencia DELETE
            baseDatos.execSQL(sentenciaDelete);
        }

        // Cierra el cursor y la base de datos
        cursor.close();
        baseDatos.close();
    }

    // Devuelve los nombres de columnas de la primera fila de t_listas
    public ArrayList<String> obtenerNombresProductos() {
        baseDatos = this.getReadableDatabase();
        String sentencia = "SELECT * FROM " + TABLE_LISTAS + " LIMIT 1";  // Limitar a una fila

        Cursor cursor = baseDatos.rawQuery(sentencia, null);
        ArrayList<String> listaNombres = new ArrayList<>();

        // Verificar si hay al menos una fila en el cursor
        if (cursor.moveToFirst()) {
            // Obtener los nombres de las columnas
            String[] columnNames = cursor.getColumnNames();
            for (String columnName : columnNames) {
                listaNombres.add(columnName);
            }
        }
        cursor.close();
        return listaNombres;
    }

    public boolean comprobarProductoExiste(ArrayList<Productos> nuevoProducto) {
        baseDatos = this.getReadableDatabase();
        Productos producto = nuevoProducto.get(0);
        String nombre = producto.getNombre().trim().toLowerCase();
        boolean existe = false;

        String sentencia = "SELECT NOMBRE FROM " + TABLE_PRODUCTOS;
        Cursor cursor = baseDatos.rawQuery(sentencia, null);

        while (cursor.moveToNext()) {
            String nombrell = normalizarTexto(cursor.getString(cursor.getColumnIndex("NOMBRE")).toLowerCase().trim());
            if (nombrell.equals(nombre)) {
                existe = true;
            }
        }
        return existe;
    }

    // Elimina tildes y caracteres especiales del texto para hacer comparaciones más justas
    private String normalizarTexto(String texto) {
        return Normalizer.normalize(texto, Normalizer.Form.NFD)
                .replaceAll("[^\\p{ASCII}]", "")
                .toLowerCase();
    }

    // Añade dinámicamente una columna nueva (producto) a la tabla t_listas
    public void agregarProductoALista(Editable text) {
        baseDatos = this.getWritableDatabase();
        String sentencia = "ALTER TABLE "+TABLE_LISTAS+" ADD COLUMN "+text;
        baseDatos.execSQL(sentencia);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // no se implementa
    }
}
