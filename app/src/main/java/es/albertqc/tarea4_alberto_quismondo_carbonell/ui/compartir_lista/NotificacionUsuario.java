package es.albertqc.tarea4_alberto_quismondo_carbonell.ui.compartir_lista;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;

//Clase que gestiona la creación del canal de notificaciones.
public class NotificacionUsuario {

    // Identificador único del canal de notificación
    private static final String CHANNEL_ID = "channel1";

    // Método para obtener el identificador del canal
    public static String getChannelId() {
        return CHANNEL_ID;
    }

    // Método para crear el canal de notificación
    public void createNotificationChannel(Context context) {
        // Verificamos que la versión de Android sea 8.0 (Oreo) o superior
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            try {
                // Creamos un canal de notificación con los parámetros requeridos
                NotificationChannel channel = new NotificationChannel(CHANNEL_ID,
                        "Notificación",
                        NotificationManager.IMPORTANCE_HIGH); // Prioridad alta, importante

                // Obtenemos el NotificationManager para gestionar las notificaciones
                NotificationManager notificationManager = context.getSystemService(NotificationManager.class);

                // Creamos el canal de notificación
                notificationManager.createNotificationChannel(channel);

            } catch (Exception e) {
                // Capturamos cualquier error que ocurra y lo imprimimos
                e.printStackTrace();
            }
        }
    }

}