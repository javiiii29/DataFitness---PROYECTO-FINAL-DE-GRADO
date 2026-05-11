package com.example.myapplication.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.myapplication.R;
import com.example.myapplication.adapters.WorkoutAdapter;
import com.example.myapplication.adapters.WorkoutListener;
import com.example.myapplication.dao.EntrenamientoDAO;
import com.example.myapplication.dao.EventoDAO;
import com.example.myapplication.dao.SerieDAO;
import com.example.myapplication.dao.UsuarioDAO;
import com.example.myapplication.database.DatabaseHelper;
import com.example.myapplication.manager.AuthManager;
import com.example.myapplication.models.Entrenamiento;
import com.example.myapplication.models.Usuario;
import java.util.List;

public class ProfileActivity extends AppCompatActivity implements WorkoutListener {

    private TextView tvName, tvEmail, tvTotalWorkouts, tvTotalEvents;
    private RecyclerView rv;
    private EntrenamientoDAO entDao;
    private EventoDAO eventoDao;
    private SerieDAO serieDao;
    private AuthManager auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        init();
        load();
        setupNavigation();
    }

    private void init() {
        DatabaseHelper db = new DatabaseHelper(this);
        entDao = new EntrenamientoDAO(db);
        eventoDao = new EventoDAO(db);
        serieDao = new SerieDAO(db);
        auth = new AuthManager(new UsuarioDAO(db));

        tvName = findViewById(R.id.tvUserName);
        tvEmail = findViewById(R.id.tvUserEmail);
        tvTotalWorkouts = findViewById(R.id.numWorkouts);
        tvTotalEvents = findViewById(R.id.numEvents);
        rv = findViewById(R.id.rvUltimosEntrenos);
        rv.setLayoutManager(new LinearLayoutManager(this));
    }

    private void load() {
        Usuario u = auth.getCurrentSession();
        if (u != null) {
            int uid = u.getIdUsuario().intValue();
            tvName.setText(u.getNombre());
            tvEmail.setText(u.getEmail());

            int totalEntrenos = entDao.getTotalWorkouts(uid);
            tvTotalWorkouts.setText(totalEntrenos + " entrenamientos");

            int totalEventos = eventoDao.obtenerTotalEventosUsuario(uid);
            tvTotalEvents.setText(totalEventos + " eventos creados");

            List<Entrenamiento> ultimos = entDao.getLastFiveByUser(uid);
            WorkoutAdapter adapter = new WorkoutAdapter(ultimos, this, serieDao);
            rv.setAdapter(adapter);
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

        btnProfile.setOnClickListener(v -> {
            load();
        });
    }
}