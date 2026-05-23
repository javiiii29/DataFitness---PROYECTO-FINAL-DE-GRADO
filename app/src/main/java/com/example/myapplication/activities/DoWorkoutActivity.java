package com.example.myapplication.activities;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.R;
import com.example.myapplication.adapters.DoWorkoutAdapter;
import com.example.myapplication.adapters.DoWorkoutListener;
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

public class DoWorkoutActivity extends AppCompatActivity implements DoWorkoutListener {

    private TextInputEditText etNombreEntrenamiento, etSensaciones;
    private DoWorkoutAdapter adapter;
    private WorkoutManager workoutManager;
    private List<Serie> listaSeriesActivas;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.do_workout_activity);

        RecyclerView rvSeriesActivas = findViewById(R.id.rvSeriesActivas);
        etNombreEntrenamiento = findViewById(R.id.etNombreEntrenamiento);
        etSensaciones = findViewById(R.id.etSensaciones);
        ImageView btnBackActivo = findViewById(R.id.btnBackActivo);
        MaterialButton btnGuardarEntrenamiento = findViewById(R.id.btnGuardarEntrenamiento);

        rvSeriesActivas.setLayoutManager(new LinearLayoutManager(this));
        listaSeriesActivas = new ArrayList<>();
        adapter = new DoWorkoutAdapter(listaSeriesActivas, this);
        rvSeriesActivas.setAdapter(adapter);

        workoutManager = new WorkoutManager();

        btnBackActivo.setOnClickListener(v -> finish());

        int idEntrenamientoBase = getIntent().getIntExtra("ID_ENTRENAMIENTO_BASE", -1);

        if (idEntrenamientoBase != -1) {
            cargarSeries(idEntrenamientoBase);
        } else {
            Toast.makeText(this, "Error al cargar el entrenamiento", Toast.LENGTH_SHORT).show();
            finish();
        }

        btnGuardarEntrenamiento.setOnClickListener(v -> {
            List<Serie> seriesCompletadas = adapter.getSeriesCompletadas();
            if (seriesCompletadas.isEmpty()) {
                Toast.makeText(this, "No has completado ninguna serie", Toast.LENGTH_SHORT).show();
            } else {
                procesarGuardado(seriesCompletadas);
            }
        });
    }

    private void cargarSeries(int idEntrenamiento) {
        workoutManager.obtenerSeries(idEntrenamiento, new WorkoutManager.WorkoutCallback<>() {
            @Override
            public void onSuccess(List<Serie> series) {
                if (series != null && !series.isEmpty()) {
                    listaSeriesActivas.clear();
                    listaSeriesActivas.addAll(series);
                    adapter.notifyDataSetChanged();
                } else {
                    Toast.makeText(DoWorkoutActivity.this, "El entrenamiento no tiene series", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onError(String error) {
                Toast.makeText(DoWorkoutActivity.this, "Error: " + error, Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void procesarGuardado(List<Serie> seriesCompletadas) {
        AuthManager authManager = new AuthManager(this);
        Usuario user = authManager.getCurrentSession();

        if (user == null) {
            Toast.makeText(this, "Error de sesión", Toast.LENGTH_SHORT).show();
            return;
        }

        String nombreText = "";
        if (etNombreEntrenamiento.getText() != null) {
            nombreText = etNombreEntrenamiento.getText().toString().trim();
        }

        String sensacionesText = "";
        if (etSensaciones.getText() != null) {
            sensacionesText = etSensaciones.getText().toString().trim();
        }

        if (nombreText.isEmpty()) {
            nombreText = "Entrenamiento Reutilizado";
        }

        String fechaHoy = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(new Date());

        Entrenamiento nuevoEntrenamiento = new Entrenamiento();
        nuevoEntrenamiento.setIdUsuario(user.getIdUsuario().intValue());
        nuevoEntrenamiento.setNombre(nombreText);
        nuevoEntrenamiento.setComentarios(sensacionesText);
        nuevoEntrenamiento.setFecha(fechaHoy);

        workoutManager.crearEntrenamiento(nuevoEntrenamiento, new WorkoutManager.WorkoutCallback<>() {
            @Override
            public void onSuccess(Entrenamiento result) {
                guardarSeriesRecursivo(seriesCompletadas, 0);
            }

            @Override
            public void onError(String error) {
                Toast.makeText(DoWorkoutActivity.this, "Error al crear entrenamiento: " + error, Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void guardarSeriesRecursivo(List<Serie> series, int index) {
        if (index >= series.size()) {
            Entrenamiento current = workoutManager.getCurrent();
            if (current != null) {
                workoutManager.finalizarEntrenamiento(current, new WorkoutManager.WorkoutCallback<>() {
                    @Override
                    public void onSuccess(Void result) {
                        Toast.makeText(DoWorkoutActivity.this, "¡Entrenamiento guardado con éxito!", Toast.LENGTH_SHORT).show();
                        finish();
                    }

                    @Override
                    public void onError(String error) {
                        Toast.makeText(DoWorkoutActivity.this, "Guardado con error al finalizar: " + error, Toast.LENGTH_SHORT).show();
                        finish();
                    }
                });
            } else {
                Toast.makeText(DoWorkoutActivity.this, "¡Entrenamiento guardado!", Toast.LENGTH_SHORT).show();
                finish();
            }
            return;
        }

        Serie original = series.get(index);
        Serie nuevaSerie = new Serie();
        nuevaSerie.setNombreEjercicio(original.getNombreEjercicio());
        nuevaSerie.setPeso(original.getPeso());
        nuevaSerie.setRepeticiones(original.getRepeticiones());

        workoutManager.añadirSerie(nuevaSerie, new WorkoutManager.WorkoutCallback<>() {
            @Override
            public void onSuccess(SerieResponse result) {
                guardarSeriesRecursivo(series, index + 1);
            }

            @Override
            public void onError(String error) {
                Toast.makeText(DoWorkoutActivity.this, "Error en serie " + (index + 1) + ": " + error, Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public void onSerieChecked(int position, boolean isChecked) {
    }
}