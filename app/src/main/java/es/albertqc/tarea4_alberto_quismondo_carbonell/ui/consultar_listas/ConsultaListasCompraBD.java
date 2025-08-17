package es.albertqc.tarea4_alberto_quismondo_carbonell.ui.consultar_listas;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.annotation.Nullable;
import java.util.ArrayList;

/*
* Gestiona la base de datos productos.db.
* Permite obtener nombres de columnas de la tabla t_listas, consultar listas recientes, modificar y eliminar registros.
* Implementa funciones para construir dinámicamente sentencias SQL según las columnas.
* Facilita también actualizar listas completas a partir de un ArrayList de datos nuevos.
 */
public class ConsultaListasCompraBD extends SQLiteOpenHelper {

    // versión y nombre de la base de datos
    private static final int DATABASE_VERSION = 1;
    private static final String DATABASE_NOMBRE = "productos.db";

    // nombres de las tablas
    public static final String TABLE_PRODUCTOS = "t_productos";
    public static final String TABLE_LISTAS = "t_listas";

    SQLiteDatabase baseDatos;


    public ConsultaListasCompraBD(@Nullable Context context) {
        super(context, DATABASE_NOMBRE, null, DATABASE_VERSION);
    }




    // devuelve las listas registadas empezando por la última insertada
    public ArrayList<Listas> listasYaRegistradas() {
        this.baseDatos = getReadableDatabase();
        ArrayList<Listas> listasCompraRegistradas = new ArrayList<>();

        String resumenListas = "SELECT NOMBRELISTA, FECHA FROM " + TABLE_LISTAS;
        Cursor cursor = baseDatos.rawQuery(resumenListas, null);

        int columnIndexNombre = cursor.getColumnIndex("NOMBRELISTA");
        int columnIndexFecha = cursor.getColumnIndex("FECHA");

        if (cursor.moveToLast()) {
            do {
                String nombreLista = cursor.getString(columnIndexNombre);
                String fechaLista = cursor.getString(columnIndexFecha);

                 // Se guarda cada fila como objeto ListasRecientes
                Listas listaRegistrada = new Listas(nombreLista, fechaLista);
                listasCompraRegistradas.add(listaRegistrada);
            } while (cursor.moveToPrevious());
        }

       // cursor.close();
        return listasCompraRegistradas;
    }
    @Override
    public void onCreate(SQLiteDatabase db) {
        // aquí se definiría el esquema de la base de datos. no se implementa
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // aquí se definirían acciones al actualizar la base de datos. no se implmenta
    }

    // obtiene los nombres de las columnas
    public ArrayList obtenerProductos() {
        baseDatos = this.getReadableDatabase();
        ArrayList camposFila = new ArrayList<>();
        Cursor cursor = baseDatos.rawQuery("PRAGMA table_info(" + TABLE_LISTAS + ")", null);

        if (cursor.moveToFirst()) {
            do {
                String nombreColumna = cursor.getString(cursor.getColumnIndex("name"));
                camposFila.add(nombreColumna);
            } while (cursor.moveToNext());
        }
        return camposFila;
    }

    // Consulta todos los datos de una fila  por su nombre
    public ArrayList consultarFila(String nombre) {
        String nuevaCadena = null;
        baseDatos = this.getReadableDatabase();
        ArrayList camposFila = obtenerProductos();

        // Construcción dinámica de la sentencia SELECT
        String sentenciaFila = "SELECT ";
        for (int i = 0; i < camposFila.size(); i++) {
            sentenciaFila += camposFila.get(i) + ", ";
        }

        int numeroCaracteres = sentenciaFila.length();
        if (numeroCaracteres > 0) {
            nuevaCadena = sentenciaFila.substring(0, numeroCaracteres - 2);
        } else {
            nuevaCadena = sentenciaFila;
        }  // Eliminamos la última coma y espacio extra
        nuevaCadena += " FROM " + TABLE_LISTAS + " WHERE "
                + "NOMBRELISTA" + " =?";

        Cursor cursor = baseDatos.rawQuery(nuevaCadena, new String[]{nombre});
        ArrayList datosFila = new ArrayList<>();

        if (cursor.moveToFirst()) {
            for (int i = 0; i < camposFila.size(); i++) {
                int numeroColumna = cursor.getColumnIndex(String.valueOf(camposFila.get(i)));
                String dato = cursor.getString(numeroColumna);
                datosFila.add(dato);
            }
        }
        return datosFila;
    }

    // elimina una lista por su nombre
    public void eliminarLista(String nombre) {
        baseDatos = this.getWritableDatabase();
        String[] args = {nombre};
        baseDatos.delete(TABLE_LISTAS, "NOMBRELISTA = ?", args);
        baseDatos.close();
    }

    // actualiza una fila de la tabla LISTAS con nuevos valores
    public void actualizarLista(String nombre, String nuevaFecha, ArrayList<String> valoresModificados) {
        SQLiteDatabase baseDatos = this.getWritableDatabase();
        ArrayList<String> listaCampos = obtenerProductos(); // pbtiene las columnas de la tabla

        ContentValues valores = new ContentValues();
        // añade el nombre y la fecha a ContentValues
        valores.put("NOMBRELISTA", nombre);
        valores.put("FECHA", nuevaFecha);

        // añade los nuevos valores a ContentValues
        int size = Math.min(valoresModificados.size(), listaCampos.size() - 2);
        for (int i = 2; i < size + 2; i++) {
            String nombreColumna = listaCampos.get(i);
            String nuevoValor = valoresModificados.get(i - 2);
            valores.put(nombreColumna, nuevoValor);
        }

        // realiza la actualización
        baseDatos.update(TABLE_LISTAS, valores, "NOMBRELISTA=?", new String[]{nombre});
        baseDatos.close();
    }
}
