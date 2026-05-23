package com.example.myapplication.activities;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.R;
import com.example.myapplication.adapters.WorkoutAdapter;
import com.example.myapplication.adapters.WorkoutListener;
import com.example.myapplication.manager.AuthManager;
import com.example.myapplication.manager.WorkoutManager;
import com.example.myapplication.models.Entrenamiento;
import com.example.myapplication.models.Usuario;
import com.example.myapplication.models.Serie;

import java.util.ArrayList;
import java.util.List;

public class WorkoutHistoryActivity extends AppCompatActivity implements WorkoutListener {

    private RecyclerView recyclerView;
    private WorkoutAdapter adapter;
    private List<Entrenamiento> listaEntrenamientos;
    private WorkoutManager workoutManager;
    private AuthManager authManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_workout_history);

        initDependencies();
        initViews();
        configurarRecyclerView();
        actualizarLista();
    }

    private void initDependencies() {
        workoutManager = new WorkoutManager();
        authManager = new AuthManager(this);
    }

    private void initViews() {
        recyclerView = findViewById(R.id.entrenosRv);
        ImageView btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> {
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
            finish();
        });
    }

    private void configurarRecyclerView() {
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        listaEntrenamientos = new ArrayList<>();
        adapter = new WorkoutAdapter(listaEntrenamientos, this);
        recyclerView.setAdapter(adapter);
    }

    private void actualizarLista() {
        Usuario user = authManager.getCurrentSession();
        if (user != null) {
            workoutManager.obtenerEntrenamientos(user.getIdUsuario(), new WorkoutManager.WorkoutCallback<>() {
                @Override
                public void onSuccess(List<Entrenamiento> result) {
                    listaEntrenamientos.clear();
                    listaEntrenamientos.addAll(result);
                    adapter.notifyDataSetChanged();
                }

                @Override
                public void onError(String error) {
                    Toast.makeText(WorkoutHistoryActivity.this, "Error: " + error, Toast.LENGTH_SHORT).show();
                }
            });
        }
    }

    @Override
    public void onWorkoutClick(int position) {
        Entrenamiento e = listaEntrenamientos.get(position);

        workoutManager.obtenerSeries(e.getIdEntrenamiento(), new WorkoutManager.WorkoutCallback<List<Serie>>() {
            @Override
            public void onSuccess(List<Serie> series) {
                String mensajeDetalle = construirMensajeSeries(series);

                String titulo = "Detalle del entrenamiento";
                if (e.getNombre() != null) {
                    titulo = e.getNombre();
                }

                AlertDialog.Builder builder = new AlertDialog.Builder(WorkoutHistoryActivity.this);
                builder.setTitle(titulo);
                builder.setMessage(mensajeDetalle);
                builder.setPositiveButton("Cerrar", (dialog, which) -> dialog.dismiss());
                builder.create().show();
            }

            @Override
            public void onError(String error) {
                Toast.makeText(WorkoutHistoryActivity.this, "Error: " + error, Toast.LENGTH_SHORT).show();
            }
        });
    }

    private String construirMensajeSeries(List<Serie> series) {
        if (series == null || series.isEmpty()) {
            return "No hay series registradas en este entrenamiento.";
        }

        StringBuilder sb = new StringBuilder();
        for (Serie s : series) {
            String nombre = "Ejercicio";
            if (s.getNombreEjercicio() != null) {
                nombre = s.getNombreEjercicio();
            }

            String peso = "0";
            if (s.getPeso() != null) {
                peso = String.valueOf(s.getPeso());
            }

            String reps = "0";
            if (s.getRepeticiones() != null) {
                reps = String.valueOf(s.getRepeticiones());
            }

            sb.append(nombre).append(": ")
                    .append(peso).append(" kg x ")
                    .append(reps).append(" reps\n");
        }
        return sb.toString();
    }

    @Override
    public void onWorkoutDelete(int position) {
        Entrenamiento e = listaEntrenamientos.get(position);
        workoutManager.eliminarEntrenamiento(e.getIdEntrenamiento(), new WorkoutManager.WorkoutCallback<>() {
            @Override
            public void onSuccess(Void result) {
                listaEntrenamientos.remove(position);
                adapter.notifyItemRemoved(position);
                Toast.makeText(WorkoutHistoryActivity.this, "Entrenamiento eliminado", Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onError(String error) {
                Toast.makeText(WorkoutHistoryActivity.this, "Error: " + error, Toast.LENGTH_SHORT).show();
            }
        });
    }
}