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
import com.example.myapplication.dao.EntrenamientoDAO;
import com.example.myapplication.dao.SerieDAO;
import com.example.myapplication.dao.UsuarioDAO;
import com.example.myapplication.database.DatabaseHelper;
import com.example.myapplication.manager.AuthManager;
import com.example.myapplication.models.Entrenamiento;
import com.example.myapplication.models.Usuario;

import java.util.ArrayList;
import java.util.List;

public class WorkoutHistoryActivity extends AppCompatActivity implements WorkoutListener {

    private RecyclerView recyclerView;
    private WorkoutAdapter adapter;
    private List<Entrenamiento> listaEntrenamientos;
    private EntrenamientoDAO entrenamientoDao;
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
        DatabaseHelper dbHelper = new DatabaseHelper(this);
        entrenamientoDao = new EntrenamientoDAO(dbHelper);
        authManager = new AuthManager(new UsuarioDAO(dbHelper));
    }

    private void initViews() {
        recyclerView = findViewById(R.id.entrenosRv);
        ImageView btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v ->{
                overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
                finish();
        });
    }

    private void configurarRecyclerView() {
        DatabaseHelper dbHelper = new DatabaseHelper(this);
        SerieDAO serieDao = new SerieDAO(dbHelper);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        listaEntrenamientos = new ArrayList<>();
        adapter = new WorkoutAdapter(listaEntrenamientos, this, serieDao);
        recyclerView.setAdapter(adapter);
    }

    private void actualizarLista() {
        Usuario user = authManager.getCurrentSession();
        if (user != null) {
            int userId = user.getIdUsuario().intValue();
            listaEntrenamientos = entrenamientoDao.getAllByUser(userId);
            adapter.actualizarDatos(listaEntrenamientos);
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
        if (entrenamientoDao.delete(e.getIdEntrenamiento())) {
            actualizarLista();
            Toast.makeText(this, "Eliminado", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onWorkoutEdit(int position) {
        Toast.makeText(this, "Editar próximamente", Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onWorkoutStar(int position) {
        Toast.makeText(this, "Añadido a favoritos", Toast.LENGTH_SHORT).show();
    }
}