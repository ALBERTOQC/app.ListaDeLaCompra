package es.albertqc.tarea4_alberto_quismondo_carbonell.ui.compartir_lista;

import android.Manifest;
import android.app.Activity;
import android.app.AlarmManager;
import android.app.DatePickerDialog;
import android.app.PendingIntent;
import android.app.TimePickerDialog;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.telephony.SmsManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.DialogFragment;
import es.albertqc.tarea4_alberto_quismondo_carbonell.R;
import java.util.Calendar;
import java.util.Locale;

/*
 * Muestra un diálogo con botones para enviar una lista por SMS o appAlternativo,
 * permitiendo programar el envío en una fecha y hora específicas mediante AlarmManager.
 */
public class DialogoEnviarLista extends DialogFragment {
    Button botonSms;
    Button botonapp;
    CheckBox programar;
    EditText editextFecha, editextHora;
    TextView textTituloDos;
    String numeroContacto;
    String nombreContacto;
    String nombreLista;

    // Variables para la programación de la alarma
    String horaFinal;
    String fechaFinal;
    AlarmManager alarmManager; // Para gestionar alarmas
    Calendar calendar;
    String horaSelec;
    String minutoSelec;
    int diaSelec, mesSelec, anioSelec;
    CompartirManager compartirManager; // Métodos para compartir los datos
    PendingIntent pendingIntent; // Intent pendiente para la alarma

    private static final int MI_CODIGO_DE_PERMISO = 123; // Código para el permiso de alarma

    // Constructor con los datos del contacto y lista
    public DialogoEnviarLista(String numeroContacto, String nombreContacto, String nombreLista) {
        this.numeroContacto = numeroContacto;
        this.nombreContacto = nombreContacto;
        this.nombreLista = nombreLista;
    }

    // Método para crear la vista del diálogo
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        // Inflar el layout del diálogo
        View view = inflater.inflate(R.layout.dialogo_enviar_lista, container, false);
        compartirManager = new CompartirManager(getContext());

        // Inicializar los componentes del layout
        botonSms = view.findViewById(R.id.btnSMS);
        botonapp = view.findViewById(R.id.btnOtros);
        programar = view.findViewById(R.id.checkPrograma);
        textTituloDos = view.findViewById(R.id.txtTituloDos);
        editextFecha = view.findViewById(R.id.ediFecha);
        editextHora = view.findViewById(R.id.ediHora);
        alarmManager = (AlarmManager) requireActivity().getSystemService(Context.ALARM_SERVICE);

        // Inicializar la visibilidad de los campos de fecha y hora
        textTituloDos.setVisibility(View.INVISIBLE);
        editextFecha.setVisibility(View.INVISIBLE);
        editextHora.setVisibility(View.INVISIBLE);
        calendar = Calendar.getInstance();

        // Crear una instancia para la base de datos y obtener la lista de productos
        ListaGuardadaBD listaGuardadaBDpro = new ListaGuardadaBD(getContext());
        StringBuilder cadenaFinal = listaGuardadaBDpro.recogerLista(nombreLista);
        String numeroConCodigo = "+34" + numeroContacto; // Formatear el número de teléfono con el código de país
        String fecha = String.valueOf(editextFecha.getText());  // Obtener la fecha seleccionada

        // Configurar el evento de cambio en el CheckBox para programar el envío
        programar.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {

                // Si se marca el CheckBox, mostrar los campos de fecha y hora
                if (isChecked == true) {
                    textTituloDos.setVisibility(View.VISIBLE);
                    editextFecha.setVisibility(View.VISIBLE);
                    editextHora.setVisibility(View.VISIBLE);

                    Calendar calendar = Calendar.getInstance();
                    // Crear un diálogo para seleccionar la hora
                    TimePickerDialog tpd = new TimePickerDialog(getContext(), new TimePickerDialog.OnTimeSetListener() {
                        @Override
                        public void onTimeSet(TimePicker view, int hourOfDay, int minute) {
                            horaSelec = String.format(Locale.getDefault(), "%02d", hourOfDay);
                            minutoSelec = String.format(Locale.getDefault(), "%02d", minute);
                            horaFinal = horaSelec + " : " + minutoSelec;
                            editextHora.setText(horaFinal);  // Establecer la hora seleccionada
                        }
                    }, calendar.get(Calendar.HOUR_OF_DAY), calendar.get(Calendar.MINUTE), true);

                    tpd.show();

                    // Crear un diálogo para seleccionar la fecha
                    DatePickerDialog dpg = new DatePickerDialog(getContext(), new DatePickerDialog.OnDateSetListener() {
                        @Override
                        public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                            fechaFinal = String.format(Locale.getDefault(), "%04d-%02d-%02d", year, month + 1, dayOfMonth);
                            editextFecha.setText(fechaFinal); // Establecer la fecha seleccionada
                            diaSelec = dayOfMonth;
                            mesSelec = month + 1;
                            anioSelec = year;
                        }
                    }, Calendar.getInstance().get(Calendar.YEAR), Calendar.getInstance().get(Calendar.MONTH),
                            Calendar.getInstance().get(Calendar.DAY_OF_MONTH));
                    dpg.show();

                } else {
                    // Si no se marca el CheckBox, ocultar los campos de fecha y hora
                    textTituloDos.setVisibility(View.INVISIBLE);
                    editextFecha.setVisibility(View.INVISIBLE);
                    editextHora.setVisibility(View.INVISIBLE);
                }
            }
        });


        // Configurar el evento de clic en el botón de SMS
        botonSms.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Si el CheckBox está marcado, programar el envío
                if (programar.isChecked()) {
                    // Crear un Intent para la alarma de SMS
                    Intent intentSms = new Intent(getContext(), ProgramarAlarma.class);
                    intentSms.setAction("es.albertqc.tarea4_alberto_quismondo_carbonell.ACTION_SCHEDULED_ALARM");
                    intentSms.putExtra("Contacto", numeroConCodigo);
                    intentSms.putExtra("Mensaje", cadenaFinal.toString());

                    // Crear un PendingIntent para la alarma
                    pendingIntent = PendingIntent.getBroadcast(getContext(), 0, intentSms, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);

                    // Establecer la alarma
                    compartirManager.establecerAlarma(pendingIntent, horaSelec, minutoSelec, diaSelec, mesSelec, anioSelec);
                    Toast.makeText(requireContext(), "Envio del SMS programado en la fecha y hora elegida", Toast.LENGTH_SHORT).show();
                } else {
                    // Si el CheckBox no está marcado, enviar el SMS de inmediato
                    SmsManager smsManager = SmsManager.getDefault();
                    smsManager.sendTextMessage(numeroConCodigo, null, String.valueOf(cadenaFinal), null, null);
                    Toast.makeText(getContext(), "¡¡¡SMS ENVIADO!!!", Toast.LENGTH_LONG).show();
                    dismiss(); // Cerrar el diálogo
                }

            }
        });


        // Configurar el evento de clic en el botónapp
        botonapp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Si el CheckBox está marcado, programar el envío
                if (programar.isChecked()) {
                    // Verificar si se tiene el permiso para establecer alarmas
                    if (ContextCompat.checkSelfPermission(getContext(), Manifest.permission.SET_ALARM) != PackageManager.PERMISSION_GRANTED) {
                        ActivityCompat.requestPermissions((Activity) getContext(), new String[]{Manifest.permission.SET_ALARM}, 456);
                        return;
                    }

                    // Crear un Intent para la alarma de WhatsApp
                    Intent intent = new Intent(getContext(), AlarmaSMS.class);
                    intent.setAction("es.albertqc.tarea4_alberto_quismondo_carbonell.ACTION_SCHEDULED_ALARM");
                    intent.putExtra("numeroConCodigo", numeroConCodigo);
                    intent.putExtra("cadenaFinal", cadenaFinal.toString());

                    // Crear un PendingIntent para la alarma
                    pendingIntent = PendingIntent.getBroadcast(getContext(), 0, intent, PendingIntent.FLAG_IMMUTABLE);

                    // Establecer la alarma
                    compartirManager.establecerAlarma(pendingIntent, horaSelec, minutoSelec, diaSelec, mesSelec, anioSelec);
                    Toast.makeText(requireContext(), "Envio del SMS programado en la fecha y hora elegida", Toast.LENGTH_SHORT).show();
                } else {
                    // Si el CheckBox no está marcado, enviar el mensaje por appAlternativa (en este caso lo haremos por whatssap)
                    Intent intent = new Intent(Intent.ACTION_VIEW,
                            Uri.parse(String.format("https://api.whatsapp.com/send?phone=%s&text=%s",
                                    numeroConCodigo, cadenaFinal)));
                    startActivity(intent);
                }

            }
        });

        return view;  // Retornar la vista del diálogo
    }

}
