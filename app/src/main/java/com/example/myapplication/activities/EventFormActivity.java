package com.example.myapplication.activities;

import android.os.Bundle;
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

public class EventFormActivity extends AppCompatActivity {

    private TextInputEditText etNameEvent, etMaxPart, etDia, etMes, etAnio, etUbicacion, etDescCorta, etDescExt;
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
        etDia = findViewById(R.id.etDiaEvento);
        etMes = findViewById(R.id.etMesEvento);
        etAnio = findViewById(R.id.etAnioEvento);
        etUbicacion = findViewById(R.id.etUbicacionEvento);
        etDescCorta = findViewById(R.id.descripcionCortaEvento);
        etDescExt = findViewById(R.id.etDescripcionExtendedEvento);
        timePicker = findViewById(R.id.tpEvento);
        btnCreate = findViewById(R.id.createEventBtn);
        btnBack = findViewById(R.id.btnBack);
    }

    private void setupListeners() {
        btnBack.setOnClickListener(v -> {
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
            finish();
        });
        btnCreate.setOnClickListener(v -> saveEvent());
    }

    private void saveEvent() {
        Usuario currentUser = authManager.getCurrentSession();

        if (currentUser == null) {
            Toast.makeText(this, "Error: No hay una sesión activa", Toast.LENGTH_SHORT).show();
            return;
        }

        String nombre = etNameEvent.getText() != null ? etNameEvent.getText().toString().trim() : "";
        String maxPartStr = etMaxPart.getText() != null ? etMaxPart.getText().toString().trim() : "";
        String dia = etDia.getText() != null ? etDia.getText().toString().trim() : "";
        String mes = etMes.getText() != null ? etMes.getText().toString().trim() : "";
        String anio = etAnio.getText() != null ? etAnio.getText().toString().trim() : "";
        String ubicacion = etUbicacion.getText() != null ? etUbicacion.getText().toString().trim() : "";
        String descCorta = etDescCorta.getText() != null ? etDescCorta.getText().toString().trim() : "";
        String descExt = etDescExt.getText() != null ? etDescExt.getText().toString().trim() : "";

        if (nombre.isEmpty() || maxPartStr.isEmpty() || dia.isEmpty() || mes.isEmpty() || anio.isEmpty()) {
            Toast.makeText(this, "Por favor, rellena los campos obligatorios", Toast.LENGTH_SHORT).show();
            return;
        }

        int hour = timePicker.getHour();
        int minute = timePicker.getMinute();
        String fecha = dia + "/" + mes + "/" + anio;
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
                overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
                finish();
            }

            @Override
            public void onError(String error) {
                Toast.makeText(EventFormActivity.this, "Error al crear evento: " + error, Toast.LENGTH_SHORT).show();
            }
        });
    }
}