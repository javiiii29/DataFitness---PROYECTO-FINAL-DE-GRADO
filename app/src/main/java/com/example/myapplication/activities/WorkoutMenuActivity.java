package com.example.myapplication.activities;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.myapplication.R;
import com.example.myapplication.manager.AuthManager;
import com.example.myapplication.manager.WorkoutManager;
import com.example.myapplication.models.Usuario;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class WorkoutMenuActivity extends AppCompatActivity {

    private MaterialButton btnStartWorkout;
    private MaterialCardView cardHistory;
    private ImageView menuHome, menuProfile;
    private TextView tvLunes, tvMartes, tvMiercoles, tvJueves, tvViernes, tvSabado, tvDomingo;

    private WorkoutManager workoutManager;
    private AuthManager authManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.workout_menu_activity);

        initDependencies();
        initViews();
        setupClickListeners();
    }

    @Override
    protected void onResume() {
        super.onResume();
        cargarActividadSemanal();
    }

    private void initDependencies() {
        authManager = new AuthManager(this);
        workoutManager = new WorkoutManager();
    }

    private void initViews() {
        btnStartWorkout = findViewById(R.id.btnStartWorkout);
        cardHistory = findViewById(R.id.carHistory);
        menuHome = findViewById(R.id.menuHome);
        menuProfile = findViewById(R.id.menuProfile);

        tvLunes = findViewById(R.id.tvLunes);
        tvMartes = findViewById(R.id.tvMartes);
        tvMiercoles = findViewById(R.id.tvMiercoles);
        tvJueves = findViewById(R.id.tvJueves);
        tvViernes = findViewById(R.id.tvViernes);
        tvSabado = findViewById(R.id.tvSabado);
        tvDomingo = findViewById(R.id.tvDomingo);
    }

    private void cargarActividadSemanal() {
        Usuario user = authManager.getCurrentSession();
        if (user == null) return;

        Calendar calendar = Calendar.getInstance();
        calendar.setFirstDayOfWeek(Calendar.MONDAY);
        calendar.set(Calendar.DAY_OF_WEEK, Calendar.MONDAY);

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());

        for (int i = 0; i < 7; i++) {
            String fechaDia = sdf.format(calendar.getTime());
            int dayOfWeek = calendar.get(Calendar.DAY_OF_WEEK);
            TextView tvDia = getTextViewDia(dayOfWeek);

            if (tvDia != null) {
                tvDia.setBackgroundColor(Color.parseColor("#E57373"));
            }

            workoutManager.verificarHoy(user.getIdUsuario(), fechaDia, new WorkoutManager.WorkoutCallback<Boolean>() {
                @Override
                public void onSuccess(Boolean entrenado) {
                    if (tvDia != null) {
                        if (entrenado) {
                            tvDia.setBackgroundColor(Color.parseColor("#81C784"));
                        } else {
                            tvDia.setBackgroundColor(Color.parseColor("#E57373"));
                        }
                    }
                }

                @Override
                public void onError(String error) {
                    android.util.Log.e("DATA_FITNESS", "Error: " + error);
                }
            });

            calendar.add(Calendar.DATE, 1);
        }
    }

    private TextView getTextViewDia(int dayOfWeek) {
        switch (dayOfWeek) {
            case Calendar.MONDAY:
                return tvLunes;
            case Calendar.TUESDAY:
                return tvMartes;
            case Calendar.WEDNESDAY:
                return tvMiercoles;
            case Calendar.THURSDAY:
                return tvJueves;
            case Calendar.FRIDAY:
                return tvViernes;
            case Calendar.SATURDAY:
                return tvSabado;
            case Calendar.SUNDAY:
                return tvDomingo;
            default:
                return null;
        }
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