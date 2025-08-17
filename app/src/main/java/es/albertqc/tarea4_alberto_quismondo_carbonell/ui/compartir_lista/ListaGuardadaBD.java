package es.albertqc.tarea4_alberto_quismondo_carbonell.ui.compartir_lista;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.annotation.Nullable;
import es.albertqc.tarea4_alberto_quismondo_carbonell.ui.consultar_listas.ConsultaListasCompraBD;
import es.albertqc.tarea4_alberto_quismondo_carbonell.ui.crear_nueva_lista.Productos;
import java.util.ArrayList;

/*
* permite recuperar una lista de compra guardada.
* Usa ListaGuardadaBDpara obtener los productos relacionados,
* y genera un StringBuilder con los productos y sus cantidades.
 */
public class ListaGuardadaBD extends SQLiteOpenHelper {

    private static final int DATABASE_VERSION = 1;
    private static final String DATABASE_NOMBRE = "productos.db";

    public static final String TABLE_LISTAS = "t_listas";

    SQLiteDatabase baseDatos;
    Context context;


    public ListaGuardadaBD(@Nullable Context context) {
        super(context, DATABASE_NOMBRE, null, DATABASE_VERSION);
        this.context = context;
    }

    // Devuelve un StringBuilder con los productos y sus cantidades de una lista específica
    public StringBuilder recogerLista(String nombreLista) {
        baseDatos = this.getReadableDatabase();

        // Se obtiene la lista de productos usando otro helper
        ConsultaListasCompraBD consultaListasCompraBD = new ConsultaListasCompraBD(context);
        ArrayList<Productos> listaProductos = consultaListasCompraBD.obtenerProductos();

        // Se consulta la fila correspondiente al nombre de la lista
        String sentencia = "SELECT * FROM "+TABLE_LISTAS+" WHERE NOMBRELISTA =?";
        ArrayList<String> listaValores = new ArrayList<>();

        Cursor cursor =  baseDatos.rawQuery(sentencia, new String[]{nombreLista});

        while (cursor.moveToNext()) {
            String [] nombreColumnas = cursor.getColumnNames();

            // Se recogen los valores de cada columna de esa fila
            for (int i=0; i<nombreColumnas.length; i++) {
                String columna = String.valueOf(cursor.getColumnIndex(nombreColumnas[i]));
                String valor = cursor.getString(Integer.parseInt(columna));
                listaValores.add(valor);
            }
        }
        // Se construye el texto que se mostrará al usuario
        StringBuilder cadenaFinal = new StringBuilder("quizás te pueda interesar también:... \n");

        // Empieza desde el índice 2 porque se asume que las columnas 0 y 1 no son productos (EJEMPOLO ID y NOMBRELISTA)
        for(int i=2; i<listaProductos.size(); i++) {
            cadenaFinal.append("-").append(listaProductos.get(i));
            cadenaFinal.append(": "+listaValores.get(i)+"      \n");
        }
        return cadenaFinal;
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // No se implementa
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // No se implementa
    }
}
