package com.example.myapplication.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.R;
import com.example.myapplication.adapters.SerieAdapter;
import com.example.myapplication.adapters.SerieListener;
import com.example.myapplication.dao.EntrenamientoDAO;
import com.example.myapplication.dao.SerieDAO;
import com.example.myapplication.dao.UsuarioDAO;
import com.example.myapplication.database.DatabaseHelper;
import com.example.myapplication.manager.AuthManager;
import com.example.myapplication.manager.WorkoutManager;
import com.example.myapplication.models.Serie;
import com.example.myapplication.models.Usuario;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class StartWorkoutActivity extends AppCompatActivity implements SerieListener {

    private TextInputEditText etName, etSensaciones;
    private MaterialButton btnAddExercise, btnSave;
    private ImageView btnBack;

    private RecyclerView recyclerView;
    private SerieAdapter adapter;
    private List<Serie> listaSeries;

    private WorkoutManager workoutManager;
    private AuthManager authManager;
    private SerieDAO serieDao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_start_workout);

        initDependencies();
        initViews();
        configurarRecyclerView();
        setupWorkout();
        setupListeners();
    }

    @Override
    protected void onResume() {
        super.onResume();
        actualizarLista();
    }

    private void initDependencies() {
        DatabaseHelper dbHelper = new DatabaseHelper(this);
        EntrenamientoDAO entrenamientoDao = new EntrenamientoDAO(dbHelper);
        serieDao = new SerieDAO(dbHelper);
        workoutManager = new WorkoutManager(entrenamientoDao);
        authManager = new AuthManager(new UsuarioDAO(dbHelper));
    }

    private void initViews() {
        etName = findViewById(R.id.etNameWorkout);
        etSensaciones = findViewById(R.id.etSensacionesWorkout);
        btnAddExercise = findViewById(R.id.setRegisterBtn);
        btnSave = findViewById(R.id.saveWorkoutBtn);
        btnBack = findViewById(R.id.btnBack);
        recyclerView = findViewById(R.id.rvSeries);
    }

    private void configurarRecyclerView() {
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        listaSeries = new ArrayList<>();
        adapter = new SerieAdapter(listaSeries, this);
        recyclerView.setAdapter(adapter);
    }

    private void actualizarLista() {
        if (workoutManager.getCurrentWorkout() != null) {
            listaSeries = serieDao.findByEntrenamiento(workoutManager.getCurrentWorkout().getIdEntrenamiento());
            adapter.actualizarDatos(listaSeries);
        }
    }

    private void setupWorkout() {
        Usuario user = authManager.getCurrentSession();
        if (user != null) {
            int userId = user.getIdUsuario().intValue();
            if (!workoutManager.iniciarEntrenamiento(userId)) {
                Toast.makeText(this, "Error al crear sesión", Toast.LENGTH_SHORT).show();
            }
        } else {
            finish();
        }
    }

    private void setupListeners() {
        btnAddExercise.setOnClickListener(v -> {
            if (workoutManager.getCurrentWorkout() != null) {
                Intent intent = new Intent(this, SetFormActivity.class);
                intent.putExtra("TRAINING_ID", workoutManager.getCurrentWorkout().getIdEntrenamiento());
                startActivity(intent);
                overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
            }
        });

        btnSave.setOnClickListener(v -> {
            String nombre = Objects.requireNonNull(etName.getText()).toString();
            String sensaciones = Objects.requireNonNull(etSensaciones.getText()).toString();

            if (workoutManager.finalizarEntrenamiento(nombre, sensaciones)) {
                Toast.makeText(this, "Entrenamiento guardado", Toast.LENGTH_SHORT).show();
                overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
                finish();
            }
        });

        btnBack.setOnClickListener(v -> {
            workoutManager.cancelarEntrenamiento();
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
            finish();
        });
    }

    @Override
    public void onSerieClick(int position) {
        Serie s = listaSeries.get(position);
        Toast.makeText(this, "Ejercicio: " + s.getNombreEjercicio(), Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onSerieDelete(int position) {
        Serie s = listaSeries.get(position);
        if (serieDao.delete(s.getIdSerie())) {
            actualizarLista();
            Toast.makeText(this, "Serie eliminada", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onSerieEdit(int position) {
        Toast.makeText(this, "Función de editar próximamente", Toast.LENGTH_SHORT).show();
    }
}