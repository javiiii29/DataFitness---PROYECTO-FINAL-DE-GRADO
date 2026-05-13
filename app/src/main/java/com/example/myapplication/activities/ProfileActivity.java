package com.example.myapplication.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.R;
import com.example.myapplication.adapters.WorkoutAdapter;
import com.example.myapplication.adapters.WorkoutListener;
import com.example.myapplication.manager.AuthManager;
import com.example.myapplication.manager.CommunityManager;
import com.example.myapplication.manager.WorkoutManager;
import com.example.myapplication.models.Entrenamiento;
import com.example.myapplication.models.Evento;
import com.example.myapplication.models.Usuario;
import com.google.android.material.button.MaterialButton;

import java.util.List;

public class ProfileActivity extends AppCompatActivity implements WorkoutListener {

    private TextView tvName, tvEmail, tvTotalWorkouts, tvTotalEvents;
    private RecyclerView rv;
    private AuthManager auth;
    private WorkoutManager workoutManager;
    private CommunityManager communityManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        init();
        load();
        setupNavigation();
        setupLogout();
    }

    private void init() {
        // Inicializamos el manager de autenticación (que ahora tiene las validaciones y hash)
        auth = new AuthManager(this);
        workoutManager = new WorkoutManager();
        communityManager = new CommunityManager();

        tvName = findViewById(R.id.tvUserName);
        tvEmail = findViewById(R.id.tvUserEmail);
        tvTotalWorkouts = findViewById(R.id.numWorkouts);
        tvTotalEvents = findViewById(R.id.numEvents);
        rv = findViewById(R.id.rvUltimosEntrenos);
        rv.setLayoutManager(new LinearLayoutManager(this));
    }

    private void setupLogout() {
        MaterialButton btnLogout = findViewById(R.id.btnLogout);
        btnLogout.setOnClickListener(v -> {
            // Cerramos sesión limpiando SharedPreferences
            auth.logout();

            // Volvemos al Login y limpiamos el historial de actividades
            Intent intent = new Intent(this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);

            // Transición suave
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
            finish();
        });
    }

    private void load() {
        // Obtenemos el usuario de la sesión actual
        Usuario u = auth.getCurrentSession();

        if (u != null) {
            tvName.setText(u.getNombre());
            tvEmail.setText(u.getEmail());

            // 1. Cargar Entrenamientos del usuario desde MySQL
            workoutManager.obtenerEntrenamientos(u.getIdUsuario(), new WorkoutManager.WorkoutCallback<List<Entrenamiento>>() {
                @Override
                public void onSuccess(List<Entrenamiento> entrenamientos) {
                    tvTotalWorkouts.setText(entrenamientos.size() + " entrenamientos");

                    // Solo los 5 más recientes para no saturar el perfil
                    List<Entrenamiento> ultimosCinco = entrenamientos.size() > 5
                            ? entrenamientos.subList(0, 5)
                            : entrenamientos;

                    WorkoutAdapter adapter = new WorkoutAdapter(ultimosCinco, ProfileActivity.this);
                    rv.setAdapter(adapter);
                }

                @Override
                public void onError(String error) {
                    Toast.makeText(ProfileActivity.this, "Error en entrenos: " + error, Toast.LENGTH_SHORT).show();
                }
            });

            // 2. Cargar Eventos y filtrar los creados por el usuario
            communityManager.obtenerEventos(new CommunityManager.CommunityCallback<List<Evento>>() {
                @Override
                public void onSuccess(List<Evento> eventos) {
                    int contadorPropio = 0;
                    for (Evento e : eventos) {
                        if (e.getIdUsuario() == u.getIdUsuario().longValue()) {
                            contadorPropio++;
                        }
                    }
                    tvTotalEvents.setText(contadorPropio + " eventos creados");
                }

                @Override
                public void onError(String error) {
                    tvTotalEvents.setText("0 eventos creados");
                }
            });
        }
    }

    // Métodos de la interfaz WorkoutListener (vacíos por ahora si no hay acciones aquí)
    @Override public void onWorkoutClick(int p) {}
    @Override public void onWorkoutDelete(int p) {}
    @Override public void onWorkoutEdit(int p) {}
    @Override public void onWorkoutStar(int p) {}

    private void setupNavigation() {
        ImageView btnWorkout = findViewById(R.id.menuWorkout);
        ImageView btnHome = findViewById(R.id.menuHome);
        ImageView btnProfile = findViewById(R.id.menuProfile);

        btnWorkout.setOnClickListener(v -> {
            startActivity(new Intent(this, WorkoutMenuActivity.class));
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
            finish();
        });

        btnHome.setOnClickListener(v -> {
            startActivity(new Intent(this, EventsActivity.class));
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
            finish();
        });

        // Recargar el perfil al pulsar el icono de perfil
        btnProfile.setOnClickListener(v -> load());
    }
}