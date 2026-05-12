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

import java.util.ArrayList;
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
            auth.logout();
            Intent intent = new Intent(this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
            finish();
        });
    }

    private void load() {
        Usuario u = auth.getCurrentSession();
        if (u != null) {
            tvName.setText(u.getNombre());
            tvEmail.setText(u.getEmail());

            // 1. Cargar Entrenamientos del usuario
            workoutManager.obtenerEntrenamientos(u.getIdUsuario(), new WorkoutManager.WorkoutCallback<List<Entrenamiento>>() {
                @Override
                public void onSuccess(List<Entrenamiento> entrenamientos) {
                    tvTotalWorkouts.setText(entrenamientos.size() + " entrenamientos");

                    // Mostramos solo los últimos 5 para el perfil
                    List<Entrenamiento> ultimosCinco = entrenamientos.size() > 5
                            ? entrenamientos.subList(0, 5)
                            : entrenamientos;

                    // El adapter ahora solo recibe la lista y el listener (sin DAOs)
                    WorkoutAdapter adapter = new WorkoutAdapter(ultimosCinco, ProfileActivity.this);
                    rv.setAdapter(adapter);
                }

                @Override
                public void onError(String error) {
                    Toast.makeText(ProfileActivity.this, "Error entrenos: " + error, Toast.LENGTH_SHORT).show();
                }
            });

            // 2. Cargar Eventos para contar los del usuario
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

        btnProfile.setOnClickListener(v -> load());
    }
}