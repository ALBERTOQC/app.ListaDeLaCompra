package es.albertqc.tarea4_alberto_quismondo_carbonell.ui.compartir_lista;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.telephony.SmsManager;
import android.widget.Toast;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import es.albertqc.tarea4_alberto_quismondo_carbonell.R;
import java.util.ArrayList;

public class AlarmaSMS extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        if (intent != null && "com.example.tarea4_gines_vico.ACTION_SCHEDULED_SMS_ALARM".equals(intent.getAction())) {
            String numeroConCodigo = intent.getStringExtra("numeroConCodigo");
            String cadenaFinal = intent.getStringExtra("cadenaFinal");

            try {
                SmsManager smsManager = SmsManager.getDefault();
                ArrayList<String> partes = smsManager.divideMessage(cadenaFinal); // Dividir mensaje si es largo
                smsManager.sendMultipartTextMessage(numeroConCodigo, null, partes, null, null);

                // Notificación de éxito
                NotificacionUsuario notificacion = new NotificacionUsuario();
                notificacion.createNotificationChannel(context);

                NotificationCompat.Builder builder = new NotificationCompat.Builder(context, NotificacionUsuario.getChannelId())
                        .setSmallIcon(R.drawable.notificacionsms)
                        .setContentTitle("¡¡Mensaje Enviado!!")
                        .setContentText("Lista compartida a: " + numeroConCodigo)
                        .setPriority(NotificationCompat.PRIORITY_HIGH);

                NotificationManagerCompat notificationManager = NotificationManagerCompat.from(context);
                notificationManager.notify(1, builder.build());

            } catch (Exception e) {
                e.printStackTrace();
                Toast.makeText(context, "Error al enviar el SMS", Toast.LENGTH_SHORT).show();
            }
        }
    }

    }

