package com.example.myapplication.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.R;
import com.example.myapplication.adapters.SerieAdapter;
import com.example.myapplication.adapters.SerieListener;
import com.example.myapplication.manager.AuthManager;
import com.example.myapplication.manager.WorkoutManager;
import com.example.myapplication.models.Entrenamiento;
import com.example.myapplication.models.Serie;
import com.example.myapplication.models.SerieResponse;
import com.example.myapplication.models.Usuario;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

public class StartWorkoutActivity extends AppCompatActivity implements SerieListener {

    private TextInputEditText etName, etSensaciones;
    private MaterialButton btnAddExercise, btnSave, btnReutilizar;
    private ImageView btnBack;

    private RecyclerView recyclerView;
    private SerieAdapter adapter;
    private List<Serie> listaSeries;

    private WorkoutManager workoutManager;
    private AuthManager authManager;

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
        workoutManager = new WorkoutManager();
        authManager = new AuthManager(this);
    }

    private void initViews() {
        etName = findViewById(R.id.etNameWorkout);
        etSensaciones = findViewById(R.id.etSensacionesWorkout);
        btnAddExercise = findViewById(R.id.setRegisterBtn);
        btnSave = findViewById(R.id.saveWorkoutBtn);
        btnReutilizar = findViewById(R.id.reutilizarSerie);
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
        if (workoutManager.getCurrent() != null) {
            workoutManager.obtenerSeries(workoutManager.getCurrent().getIdEntrenamiento(), new WorkoutManager.WorkoutCallback<>() {
                @Override
                public void onSuccess(List<Serie> result) {
                    listaSeries.clear();
                    listaSeries.addAll(result);
                    adapter.notifyDataSetChanged();
                }

                @Override
                public void onError(String error) {
                    Toast.makeText(StartWorkoutActivity.this, error, Toast.LENGTH_SHORT).show();
                }
            });
        }
    }

    private void setupWorkout() {
        Usuario user = authManager.getCurrentSession();
        if (user != null) {
            Entrenamiento e = new Entrenamiento();
            e.setIdUsuario(user.getIdUsuario().intValue());
            e.setNombre("Entrenamiento Nuevo");
            e.setComentarios("");
            e.setFecha(new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(new Date()));

            workoutManager.crearEntrenamiento(e, new WorkoutManager.WorkoutCallback<>() {
                @Override
                public void onSuccess(Entrenamiento result) {

                }

                @Override
                public void onError(String error) {
                    Toast.makeText(StartWorkoutActivity.this, "Error: " + error, Toast.LENGTH_SHORT).show();
                    finish();
                }
            });
        } else {
            finish();
        }
    }

    private void setupListeners() {
        btnAddExercise.setOnClickListener(v -> abrirFormularioSerie(null));

        btnReutilizar.setOnClickListener(v -> mostrarDialogoReutilizar());

        btnSave.setOnClickListener(v -> {
            if (workoutManager.getCurrent() != null) {
                Entrenamiento e = workoutManager.getCurrent();
                e.setNombre(Objects.requireNonNull(etName.getText()).toString());
                e.setComentarios(Objects.requireNonNull(etSensaciones.getText()).toString());

                workoutManager.finalizarEntrenamiento(e, new WorkoutManager.WorkoutCallback<>() {
                    @Override
                    public void onSuccess(Void result) {
                        Toast.makeText(StartWorkoutActivity.this, "¡Entrenamiento guardado!", Toast.LENGTH_SHORT).show();
                        finish();
                    }

                    @Override
                    public void onError(String error) {
                        Toast.makeText(StartWorkoutActivity.this, "Error al guardar: " + error, Toast.LENGTH_SHORT).show();
                    }
                });
            }
        });

        btnBack.setOnClickListener(v -> {
            workoutManager.finalizar();
            finish();
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
        });
    }

    private void mostrarDialogoReutilizar() {
        Usuario user = authManager.getCurrentSession();
        if (user == null) return;

        workoutManager.obtenerEjerciciosUnicos(user.getIdUsuario(), new WorkoutManager.WorkoutCallback<>() {
            @Override
            public void onSuccess(List<Serie> result) {
                if (result.isEmpty()) {
                    Toast.makeText(StartWorkoutActivity.this, "No hay historial disponible", Toast.LENGTH_SHORT).show();
                    return;
                }

                String[] etiquetas = new String[result.size()];
                for (int i = 0; i < result.size(); i++) {
                    Serie s = result.get(i);
                    etiquetas[i] = s.getNombreEjercicio() + " (" + s.getPeso() + "kg x " + s.getRepeticiones() + ")";
                }

                AlertDialog.Builder builder = new AlertDialog.Builder(StartWorkoutActivity.this);
                builder.setTitle("Reutilizar serie completa");
                builder.setItems(etiquetas, (dialog, which) -> clonarSerieEnEntrenamientoActual(result.get(which)));
                builder.show();
            }

            @Override
            public void onError(String error) {
                Toast.makeText(StartWorkoutActivity.this, error, Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void clonarSerieEnEntrenamientoActual(Serie serieVieja) {
        if (workoutManager.getCurrent() == null) return;

        Serie nuevaSerie = new Serie();
        nuevaSerie.setNombreEjercicio(serieVieja.getNombreEjercicio());
        nuevaSerie.setPeso(serieVieja.getPeso());
        nuevaSerie.setRepeticiones(serieVieja.getRepeticiones());
        nuevaSerie.setTiempo(serieVieja.getTiempo());
        nuevaSerie.setRecuperacion(serieVieja.getRecuperacion());
        nuevaSerie.setIdEntrenamiento(workoutManager.getCurrent().getIdEntrenamiento());

        workoutManager.añadirSerie(nuevaSerie, new WorkoutManager.WorkoutCallback<>() {
            @Override
            public void onSuccess(SerieResponse result) {
                Toast.makeText(StartWorkoutActivity.this, "Serie replicada", Toast.LENGTH_SHORT).show();
                actualizarLista();
            }

            @Override
            public void onError(String error) {
                Toast.makeText(StartWorkoutActivity.this, "Error al replicar: " + error, Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void abrirFormularioSerie(String nombrePredefinido) {
        if (workoutManager.getCurrent() != null) {
            Intent intent = new Intent(this, SetFormActivity.class);
            intent.putExtra("TRAINING_ID", workoutManager.getCurrent().getIdEntrenamiento());
            if (nombrePredefinido != null) {
                intent.putExtra("EXERCISE_NAME", nombrePredefinido);
            }
            startActivity(intent);
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
        }
    }

    @Override
    public void onSerieClick(int position) {
        Serie s = listaSeries.get(position);
        Toast.makeText(this, "Ejercicio: " + s.getNombreEjercicio(), Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onSerieDelete(int position) {
        Serie s = listaSeries.get(position);
        workoutManager.eliminarSerie(s.getIdSerie(), new WorkoutManager.WorkoutCallback<>() {
            @Override
            public void onSuccess(Void result) {
                listaSeries.remove(position);
                adapter.notifyItemRemoved(position);
                Toast.makeText(StartWorkoutActivity.this, "Serie eliminada", Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onError(String error) {
                Toast.makeText(StartWorkoutActivity.this, "Error: " + error, Toast.LENGTH_SHORT).show();
            }
        });
    }
}