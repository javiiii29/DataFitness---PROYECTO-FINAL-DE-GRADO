package com.example.myapplication.activities;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.myapplication.R;
import com.example.myapplication.manager.AuthManager;
import com.example.myapplication.manager.CommunityManager;
import com.example.myapplication.models.Evento;
import com.example.myapplication.models.Usuario;
import com.google.android.material.button.MaterialButton;

import java.util.List;

public class ViewEventActivity extends AppCompatActivity {

    private TextView tvNombre, tvFecha, tvHora, tvLocalizacion, tvMaxPart, tvDescExt;
    private MaterialButton btnJoin;
    private AuthManager authManager;
    private CommunityManager communityManager;
    private long idEvento;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_event);

        authManager = new AuthManager(this);
        communityManager = new CommunityManager();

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
        ImageView btnBack = findViewById(R.id.btnBackDetail);

        btnBack.setOnClickListener(v -> finish());

        btnJoin.setOnClickListener(v -> joinEvent());
    }

    private void loadData() {
        if (idEvento == -1) {
            finish();
            return;
        }

        Usuario current = authManager.getCurrentSession();
        if (current == null) return;

        communityManager.obtenerEventos(new CommunityManager.CommunityCallback<>() {
            @Override
            public void onSuccess(List<Evento> result) {
                for (Evento e : result) {
                    if (e.getIdEvento() == idEvento) {
                        actualizarUI(e, current);
                        break;
                    }
                }
            }

            @Override
            public void onError(String error) {
                Toast.makeText(ViewEventActivity.this, "Error al cargar datos", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void actualizarUI(Evento e, Usuario current) {
        tvNombre.setText(e.getNombre());
        tvFecha.setText(e.getFecha());
        tvHora.setText(e.getHora());
        tvLocalizacion.setText(e.getZona());
        tvMaxPart.setText(getString(R.string.personasEvent, e.getMaxParticipantes()));
        tvDescExt.setText(e.getDescripcion());

        if (e.getIdUsuario() == current.getIdUsuario().longValue()) {
            btnJoin.setEnabled(false);
            btnJoin.setText(getString(R.string.yourEvento));
            btnJoin.setBackgroundColor(Color.LTGRAY);
        } else {
            checkMembership(current.getIdUsuario());
        }
    }

    private void checkMembership(long idUsuario) {
        communityManager.verificarAsistencia((int) idEvento, idUsuario, new CommunityManager.CommunityCallback<>() {
            @Override
            public void onSuccess(Boolean asiste) {
                if (asiste) {
                    btnJoin.setEnabled(false);
                    btnJoin.setText(getString(R.string.AlreadyApuntadoEvento));
                    btnJoin.setBackgroundColor(Color.GRAY);
                } else {
                    btnJoin.setEnabled(true);
                    btnJoin.setText(getString(R.string.apuntarseEvent));
                    btnJoin.setBackgroundColor(getResources().getColor(R.color.black, getTheme()));
                }
            }

            @Override
            public void onError(String error) {
                btnJoin.setEnabled(false);
            }
        });
    }

    private void joinEvent() {
        Usuario user = authManager.getCurrentSession();
        if (user != null) {
            communityManager.apuntarseAEvento((int) idEvento, user.getIdUsuario(), new CommunityManager.CommunityCallback<>() {
                @Override
                public void onSuccess(Void result) {
                    Toast.makeText(ViewEventActivity.this, "Te has apuntado al evento", Toast.LENGTH_SHORT).show();
                    loadData();
                }

                @Override
                public void onError(String error) {
                    Toast.makeText(ViewEventActivity.this, "Error al apuntarse", Toast.LENGTH_SHORT).show();
                }
            });
        }
    }
}