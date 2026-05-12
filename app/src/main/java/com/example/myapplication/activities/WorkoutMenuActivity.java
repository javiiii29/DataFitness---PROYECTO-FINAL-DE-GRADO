package com.example.myapplication.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.myapplication.R;
import com.example.myapplication.manager.AuthManager;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;

public class WorkoutMenuActivity extends AppCompatActivity {

    private MaterialButton btnStartWorkout;
    private MaterialCardView cardHistory;
    private ImageView menuHome, menuProfile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.workout_menu_activity);

        initDependencies();
        initViews();
        setupClickListeners();
    }

    private void initDependencies() {
        AuthManager authManager = new AuthManager(this);
    }

    private void initViews() {
        btnStartWorkout = findViewById(R.id.btnStartWorkout);
        cardHistory = findViewById(R.id.carHistory);
        MaterialCardView cardGraph = findViewById(R.id.cardGraph);

        menuHome = findViewById(R.id.menuHome);
        menuProfile = findViewById(R.id.menuProfile);

        ImageView menuWorkout = findViewById(R.id.menuWorkout);
    }

    private void setupClickListeners() {
        btnStartWorkout.setOnClickListener(v -> {
            Intent intent = new Intent(this, StartWorkoutActivity.class);
            startActivity(intent);
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
        });

        cardHistory.setOnClickListener(v -> {
            Intent intent = new Intent(this, WorkoutHistoryActivity.class);
            startActivity(intent);
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
        });

        menuHome.setOnClickListener(v -> {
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