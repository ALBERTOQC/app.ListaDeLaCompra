package es.albertqc.tarea4_alberto_quismondo_carbonell.ui.compartir_lista;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.os.Build;
import android.provider.ContactsContract;

import java.util.ArrayList;
import java.util.Calendar;
/*
 * Clase de utilidades que permite cargar contactos del dispositivo y
 * también establecer una alarma programada con PendingIntent.
 */
public class CompartirManager {

    private Context context;

    private int MY_PERMISSION_REQUEST_CODE =123;
    ArrayList<Contactos> listaContactos = new ArrayList<>();

    public CompartirManager(Context context) {
        this.context = context;
    }

    // Método para cargar los contactos del dispositivo
    public ArrayList<Contactos> cargarContactos () {

        ContentResolver contentResolver = context.getContentResolver();

        // Campos que deseamos recuperar de los contactos
        String[] proyeccion = new String[] {
                ContactsContract.Data._ID,
                ContactsContract.Data.DISPLAY_NAME,
                ContactsContract.CommonDataKinds.Phone.NUMBER};

        // Realizamos la consulta para obtener los contactos
        Cursor cursor = contentResolver.query(
                ContactsContract.CommonDataKinds.Phone.CONTENT_URI,
                proyeccion,
                null,
                null,
                ContactsContract.Contacts.DISPLAY_NAME+ " ASC"); // Ordenamos por nombre;

        // Si obtenemos resultados, procesamos cada contacto
        if (cursor != null && cursor.getCount() > 0) {
            while (cursor.moveToNext()) {
                String id = cursor.getString(cursor.getColumnIndex(ContactsContract.Data._ID));
                String nombreContacto = cursor.getString(cursor.getColumnIndex(ContactsContract.Data.DISPLAY_NAME));
                String numeroContacto = cursor.getString(cursor.getColumnIndex(ContactsContract.CommonDataKinds.Phone.NUMBER));

                // Creamos un objeto Contacto y lo agregamos a la lista
                Contactos contacto = new Contactos(id, nombreContacto, numeroContacto);
                listaContactos.add(contacto);
            }
            cursor.close(); // Cerramos el cursor para liberar recursos
        }
        return listaContactos; // Retornamos la lista de contactos
    }


    // Método para establecer una alarma en el dispositivo
    public void establecerAlarma(PendingIntent pendingIntent, String horaSeleccionada, String minutoSeleccionado, int diaSeleccionado, int mesSeleccionado, int anioSeleccionado) {

        // Creamos una instancia de Calendar para la hora de la alarma
        Calendar horaAlarma = Calendar.getInstance();
        horaAlarma.set(Calendar.HOUR_OF_DAY, Integer.parseInt(horaSeleccionada));
        horaAlarma.set(Calendar.MINUTE, Integer.parseInt(minutoSeleccionado));
        horaAlarma.set(Calendar.MONTH, mesSeleccionado - 1); // Los meses comienzan desde 0
        horaAlarma.set(Calendar.DAY_OF_MONTH, diaSeleccionado);
        horaAlarma.set(Calendar.YEAR, anioSeleccionado);

        // Obtenemos el servicio de AlarmManager para programar la alarma
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(Context.ALARM_SERVICE);

        alarmManager.cancel(pendingIntent); // Cancelamos cualquier alarma existente

        // Calculamos el tiempo en milisegundos hasta la alarma
        long timeInMillis = horaAlarma.getTimeInMillis()-System.currentTimeMillis();

        // Programamos la alarma
        alarmManager.set(AlarmManager.RTC_WAKEUP, timeInMillis, pendingIntent);
        alarmManager.set(AlarmManager.RTC_WAKEUP, horaAlarma.getTimeInMillis(), pendingIntent);



    }

}
