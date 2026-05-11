package com.example.myapplication.activities;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.myapplication.R;
import com.example.myapplication.dao.EventoDAO;
import com.example.myapplication.dao.UsuarioDAO;
import com.example.myapplication.database.DatabaseHelper;
import com.example.myapplication.manager.AuthManager;
import com.example.myapplication.models.Evento;
import com.example.myapplication.models.Usuario;
import com.google.android.material.button.MaterialButton;

public class ViewEventActivity extends AppCompatActivity {

    private TextView tvNombre, tvFecha, tvHora, tvLocalizacion, tvMaxPart, tvDescExt;
    private MaterialButton btnJoin, btnEdit;
    private EventoDAO eventoDao;
    private AuthManager authManager;
    private long idEvento;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_event);

        DatabaseHelper dbHelper = new DatabaseHelper(this);
        eventoDao = new EventoDAO(dbHelper);
        authManager = new AuthManager(new UsuarioDAO(dbHelper));

        idEvento = getIntent().getLongExtra("ID_EVENTO", -1);

        initViews();
        loadData();
    }

    private void initViews() {
        tvNombre = findViewById(R.id.tvDetailEventName);
        tvFecha = findViewById(R.id.tvDetailDate);
        tvHora = findViewById(R.id.tvDetailHour);
        tvLocalizacion = findViewById(R.id.tvDetailLocation);
        tvMaxPart = findViewById(R.id.tvDetailMaxParticipants);
        tvDescExt = findViewById(R.id.tvDetailDescriptionExtended);
        btnJoin = findViewById(R.id.btnJoinEvent);
        btnEdit = findViewById(R.id.btnJoinEvent); // Cambia este ID si creaste uno específico para editar
        ImageView btnBack = findViewById(R.id.btnBackDetail);

        btnBack.setOnClickListener(v -> finish());

        btnJoin.setOnClickListener(v -> {
            Usuario user = authManager.getCurrentSession();
            if (user != null) {
                if (eventoDao.apuntarUsuario(idEvento, user.getIdUsuario())) {
                    Toast.makeText(this, "Te has apuntado al evento", Toast.LENGTH_SHORT).show();
                    loadData();
                } else {
                    Toast.makeText(this, "Error al apuntarse", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void loadData() {
        if (idEvento == -1) {
            finish();
            return;
        }

        Evento e = eventoDao.buscarPorId(idEvento);
        Usuario current = authManager.getCurrentSession();

        if (e != null && current != null) {
            tvNombre.setText(e.getNombre());
            tvFecha.setText(e.getFecha());
            tvHora.setText(e.getHora());
            tvLocalizacion.setText(e.getZona());
            tvMaxPart.setText(e.getMaxParticipantes() + " personas");
            tvDescExt.setText(e.getDescripcion());

            if (e.getIdUsuario() == current.getIdUsuario()) {
                btnJoin.setEnabled(false);
                btnJoin.setText("TU EVENTO (ORGANIZADOR)");
                btnJoin.setBackgroundColor(Color.LTGRAY);
                // Aquí harías btnEdit.setVisibility(View.VISIBLE) si tienes el botón separado
            } else if (eventoDao.estaApuntado(idEvento, current.getIdUsuario())) {
                btnJoin.setEnabled(false);
                btnJoin.setText("YA ESTÁS APUNTADO");
                btnJoin.setBackgroundColor(Color.GRAY);
            } else {
                btnJoin.setEnabled(true);
                btnJoin.setText("APUNTARSE AL EVENTO");
            }
        }
    }
}