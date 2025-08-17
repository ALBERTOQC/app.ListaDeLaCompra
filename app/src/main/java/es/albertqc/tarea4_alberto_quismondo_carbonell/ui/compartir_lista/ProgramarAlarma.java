package es.albertqc.tarea4_alberto_quismondo_carbonell.ui.compartir_lista;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.telephony.SmsManager;
import android.widget.Toast;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import es.albertqc.tarea4_alberto_quismondo_carbonell.R;

/*
 * Programan el envío de un mensaje. Envían por SMS o alternativa según lo indicado.
 * Crean una notificación confirmando el envío con NotificationCompat.
 */
public class ProgramarAlarma extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        // Obtenemos el número de contacto con el código de país desde el Intent
        String numeroContactPais = intent.getStringExtra("Contacto");
        // Obtenemos el mensaje a enviar desde el Intent
        String mensajeEnvio = intent.getStringExtra("Mensaje");

        // Creamos una instancia de SmsManager, que nos permitirá enviar el SMS
        SmsManager smsManager = SmsManager.getDefault();

        // Enviamos el SMS con el número de contacto y el mensaje proporcionado
        smsManager.sendTextMessage(numeroContactPais, null, String.valueOf(mensajeEnvio), null, null);

        // Mostramos un Toast para informar al usuario que el SMS ha sido enviado correctamente
        Toast.makeText(context.getApplicationContext(), "¡¡¡MENSAJE ENVIADO!!!", Toast.LENGTH_LONG).show();

        // Creamos una instancia de la clase NotificaciónUsuario
        NotificacionUsuario notificacionUsuario = new NotificacionUsuario();

        // Llamamos a un método de la clase NotificaciónUsuario para crear el canal de notificación
        notificacionUsuario.createNotificationChannel(context);

        try {
            // Creamos y configuramos la notificación que se mostrará al usuario
            NotificationCompat.Builder builder = new NotificationCompat.Builder(context, NotificacionUsuario.getChannelId())
                    .setSmallIcon(R.drawable.notificacionsms) // Icono pequeño para la notificación
                    .setContentTitle("Nueva Notificación") // Título de la notificación
                    .setContentText("Se procede al envio de tu SMS") // Contenido de la notificación
                    .setPriority(NotificationCompat.PRIORITY_HIGH); // Establecemos la prioridad de la notificación

            // Obtenemos el NotificationManager para enviar la notificación
            NotificationManagerCompat notificationManager = NotificationManagerCompat.from(context);

            // Enviamos la notificación, con un ID único (en este caso, 1)
            notificationManager.notify(1, builder.build());

        } catch (Exception e) {
            // Si ocurre algún error en la creación de la notificación, lo capturamos y mostramos en el log
            e.printStackTrace();
        }
    }
}