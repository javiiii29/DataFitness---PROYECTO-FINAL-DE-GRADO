package com.example.myapplication.activities;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.Toast;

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
        Toast.makeText(this, "Entrenamiento: " + e.getFecha(), Toast.LENGTH_SHORT).show();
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