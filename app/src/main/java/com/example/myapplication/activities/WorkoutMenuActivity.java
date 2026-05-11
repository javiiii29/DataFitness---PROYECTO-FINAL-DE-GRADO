package com.example.myapplication.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.myapplication.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;

public class WorkoutMenuActivity extends AppCompatActivity {

    private MaterialButton btnStartWorkout;
    private MaterialCardView cardHistory, cardGraph;
    private ImageView menuHome;
    private ImageView menuProfile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.workout_menu_activity);

        initViews();
        setupClickListeners();
    }

    private void initViews() {
        btnStartWorkout = findViewById(R.id.btnStartWorkout);
        cardHistory = findViewById(R.id.carHistory); // Ojo: en tu XML pusiste 'carHistory' (sin d)
        cardGraph = findViewById(R.id.cardGraph);

        // Navegación inferior
        ImageView menuWorkout = findViewById(R.id.menuWorkout);
        menuHome = findViewById(R.id.menuHome);
        menuProfile = findViewById(R.id.menuProfile);
    }

    private void setupClickListeners() {
        // --- BOTÓN PRINCIPAL: EMPEZAR ENTRENAMIENTO ---
        btnStartWorkout.setOnClickListener(v -> {
            // Aquí irías a la pantalla donde se eligen los ejercicios
            Intent intent = new Intent(this, StartWorkoutActivity.class);
            startActivity(intent);
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
        });


        // --- TARJETA: HISTORIAL ---
        cardHistory.setOnClickListener(v -> {
            Intent intent = new Intent(WorkoutMenuActivity.this, WorkoutHistoryActivity.class);
            startActivity(intent);
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
        });

/*
        // --- TARJETA: GRÁFICOS ---
        cardGraph.setOnClickListener(v -> {
            // Redirige a la pantalla de progreso/gráficos
            Intent intent = new Intent(WorkoutMenuActivity.this, ProgressActivity.class);
            startActivity(intent);
        });
*/

        // --- NAVEGACIÓN INFERIOR ---
        menuHome.setOnClickListener(v -> {
            // Si ya tienes una HomeActivity general
            startActivity(new Intent(this, EventsActivity.class));
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
            finish();
        });



        menuProfile.setOnClickListener(v -> {
            startActivity(new Intent(this, ProfileActivity.class));
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
            finish();
        });

    }
}