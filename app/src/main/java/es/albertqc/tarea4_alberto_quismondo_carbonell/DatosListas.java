package es.albertqc.tarea4_alberto_quismondo_carbonell;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

import java.util.ArrayList;
import java.util.List;


public class DatosListas extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "ListasDeCompra.db";
    private static final int DATABASE_VERSION = 1;

    private static final String TABLE_LISTAS = "listas";
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_NOMBRE_LISTA = "nombre_lista";
    private static final String COLUMN_NOMBRE_ARTICULO = "nombre_articulo";
    private static final String COLUMN_CANTIDAD = "cantidad";

    public DatosListas(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_TABLE = "CREATE TABLE " + TABLE_LISTAS + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_NOMBRE_LISTA + " TEXT NOT NULL, " +
                COLUMN_NOMBRE_ARTICULO + " TEXT NOT NULL, " +
                COLUMN_CANTIDAD + " INTEGER NOT NULL)";
        db.execSQL(CREATE_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_LISTAS);
        onCreate(db);
    }

    public List<String> obtenerListas() {
        List<String> listasConArticulos = new ArrayList<>();
        SQLiteDatabase db = null;
        Cursor cursor = null;

        try {
            db = this.getReadableDatabase();
            cursor = db.rawQuery("SELECT nombre_lista, nombre_articulo, cantidad FROM " + TABLE_LISTAS, null);

            String nombreListaActual = "";
            StringBuilder listaDetalle = new StringBuilder();

            while (cursor.moveToNext()) {
                String nombreLista = cursor.getString(0);
                String nombreArticulo = cursor.getString(1);
                int cantidad = cursor.getInt(2);

                if (!nombreLista.equals(nombreListaActual)) {
                    if (!nombreListaActual.isEmpty()) {
                        listasConArticulos.add(listaDetalle.toString());
                    }
                    listaDetalle = new StringBuilder();
                    nombreListaActual = nombreLista;
                    listaDetalle.append("Lista: ").append(nombreListaActual).append("\n");
                }

                listaDetalle.append("Producto: ").append(nombreArticulo)
                        .append(" - Cantidad: ").append(cantidad).append("\n");
            }

            if (!nombreListaActual.isEmpty()) {
                listasConArticulos.add(listaDetalle.toString());
            }
        } catch (Exception e) {
            Log.e("DatosListas", "Error al obtener listas: ", e);
        } finally {
            if (cursor != null) cursor.close();
            if (db != null) db.close();
        }
        return listasConArticulos;
    }

    public void borrarLista(String nombreLista) {
        SQLiteDatabase db = null;
        try {
            db = this.getWritableDatabase();
            int filasBorradas = db.delete(TABLE_LISTAS, COLUMN_NOMBRE_LISTA + "=?", new String[]{nombreLista});

            if (filasBorradas > 0) {
                Log.d("DatosListas", "Lista " + nombreLista + " eliminada exitosamente.");
            } else {
                Log.d("DatosListas", "No se pudo eliminar la lista " + nombreLista);
            }
        } catch (Exception e) {
            Log.e("DatosListas", "Error al borrar lista: ", e);
        } finally {
            if (db != null) db.close();
        }
    }

    public void insertarArticulo(String nombreLista, String nombreArticulo, double cantidad) {
        SQLiteDatabase db = null;
        try {
            db = this.getWritableDatabase();
            ContentValues values = new ContentValues();
            values.put(COLUMN_NOMBRE_LISTA, nombreLista);
            values.put(COLUMN_NOMBRE_ARTICULO, nombreArticulo);
            values.put(COLUMN_CANTIDAD, cantidad);
            db.insert(TABLE_LISTAS, null, values);
        } catch (Exception e) {
            Log.e("DatosListas", "Error al insertar artículo: ", e);
        } finally {
            if (db != null) db.close();
        }
    }

    public void insertarNuevoArticulo(String nombreArticulo, String descripcion, double precio, String imagen) {

    }


    public List<Producto> obtenerProductosDeLista(String nombreLista) {
        List<Producto> productos = new ArrayList<>();
        SQLiteDatabase db = null;
        Cursor cursor = null;

        try {
            db = this.getReadableDatabase();
            cursor = db.rawQuery("SELECT nombre_articulo, cantidad FROM " + TABLE_LISTAS +
                    " WHERE " + COLUMN_NOMBRE_LISTA + " = ?", new String[]{nombreLista});

            while (cursor.moveToNext()) {
                String nombreArticulo = cursor.getString(0);
                int cantidad = cursor.getInt(1);

                Producto producto = new Producto(nombreArticulo, "", "", 0);
                producto.setCantidad(cantidad);
                productos.add(producto);
            }
        } catch (Exception e) {
            Log.e("DatosListas", "Error al obtener productos: ", e);
        } finally {
            if (cursor != null) cursor.close();
            if (db != null) db.close();
        }
        return productos;
    }
}
















