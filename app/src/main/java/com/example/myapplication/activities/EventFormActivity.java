package com.example.myapplication.activities;

import android.os.Bundle;
import android.widget.DatePicker;
import android.widget.ImageView;
import android.widget.TimePicker;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.myapplication.R;
import com.example.myapplication.manager.AuthManager;
import com.example.myapplication.manager.CommunityManager;
import com.example.myapplication.models.Evento;
import com.example.myapplication.models.Usuario;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

import java.util.Objects;

public class EventFormActivity extends AppCompatActivity {

    private TextInputEditText etNameEvent, etMaxPart, etUbicacion, etDescCorta, etDescExt;
    private DatePicker datePicker;
    private TimePicker timePicker;
    private MaterialButton btnCreate;
    private ImageView btnBack;

    private CommunityManager communityManager;
    private AuthManager authManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_event_form);

        initDependencies();
        initViews();
        setupListeners();
    }

    private void initDependencies() {
        authManager = new AuthManager(this);
        communityManager = new CommunityManager();
    }

    private void initViews() {
        etNameEvent = findViewById(R.id.etNameEvent);
        etMaxPart = findViewById(R.id.etName);
        datePicker = findViewById(R.id.calendarioEventoDp);
        etUbicacion = findViewById(R.id.etUbicacionEvento);
        etDescCorta = findViewById(R.id.descripcionCortaEvento);
        etDescExt = findViewById(R.id.etDescripcionExtendedEvento);
        timePicker = findViewById(R.id.tpEvento);
        btnCreate = findViewById(R.id.createEventBtn);
        btnBack = findViewById(R.id.btnBack);
        datePicker.setMinDate(System.currentTimeMillis());
    }

    private void setupListeners() {
        btnBack.setOnClickListener(v -> {
            finish();
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
        });
        btnCreate.setOnClickListener(v -> saveEvent());
    }

    private void saveEvent() {
        Usuario currentUser = authManager.getCurrentSession();

        if (currentUser == null) {
            Toast.makeText(this, "Error: No hay una sesión activa", Toast.LENGTH_SHORT).show();
            return;
        }

        String nombre = Objects.requireNonNull(etNameEvent.getText()).toString().trim();
        String maxPartStr = Objects.requireNonNull(etMaxPart.getText()).toString().trim();
        String ubicacion = Objects.requireNonNull(etUbicacion.getText()).toString().trim();
        String descCorta = Objects.requireNonNull(etDescCorta.getText()).toString().trim();
        String descExt = Objects.requireNonNull(etDescExt.getText()).toString().trim();

        if (nombre.isEmpty() || maxPartStr.isEmpty() || ubicacion.isEmpty()) {
            Toast.makeText(this, "Por favor, rellena los campos obligatorios", Toast.LENGTH_SHORT).show();
            return;
        }

        int day = datePicker.getDayOfMonth();
        int month = datePicker.getMonth() + 1;
        int year = datePicker.getYear();
        String fecha = String.format("%02d/%02d/%04d", day, month, year);

        int hour = timePicker.getHour();
        int minute = timePicker.getMinute();
        String horaFormateada = String.format("%02d:%02d", hour, minute);

        Evento nuevoEvento = new Evento();
        nuevoEvento.setNombre(nombre);
        nuevoEvento.setMaxParticipantes(Integer.parseInt(maxPartStr));
        nuevoEvento.setFecha(fecha);
        nuevoEvento.setHora(horaFormateada);
        nuevoEvento.setZona(ubicacion);
        nuevoEvento.setSubtitulo(descCorta);
        nuevoEvento.setDescripcion(descExt);
        nuevoEvento.setIdUsuario(currentUser.getIdUsuario());

        communityManager.crearEvento(nuevoEvento, new CommunityManager.CommunityCallback<Evento>() {
            @Override
            public void onSuccess(Evento result) {
                Toast.makeText(EventFormActivity.this, "Evento creado correctamente", Toast.LENGTH_SHORT).show();
                finish();
                overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
            }

            @Override
            public void onError(String error) {
                Toast.makeText(EventFormActivity.this, "Error al crear evento: " + error, Toast.LENGTH_SHORT).show();
            }
        });
    }
}