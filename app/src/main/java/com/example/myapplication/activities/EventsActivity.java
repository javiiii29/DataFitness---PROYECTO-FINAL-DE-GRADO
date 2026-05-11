package com.example.myapplication.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.myapplication.R;
import com.example.myapplication.adapters.EventoAdapter;
import com.example.myapplication.adapters.EventListener;
import com.example.myapplication.dao.EventoDAO;
import com.example.myapplication.dao.UsuarioDAO;
import com.example.myapplication.database.DatabaseHelper;
import com.example.myapplication.models.Evento;
import com.google.android.material.button.MaterialButton;
import java.util.List;

public class EventsActivity extends AppCompatActivity implements EventListener {

    private RecyclerView rv;
    private EventoDAO eventoDao;
    private UsuarioDAO usuarioDao;
    private List<Evento> listaEventos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_events);

        DatabaseHelper db = new DatabaseHelper(this);
        eventoDao = new EventoDAO(db);
        usuarioDao = new UsuarioDAO(db);

        initViews();
        setupNavigation();
    }

    private void initViews() {
        rv = findViewById(R.id.rvEvents);
        rv.setLayoutManager(new LinearLayoutManager(this));

        MaterialButton btnCreate = findViewById(R.id.createEventBtn);
        btnCreate.setOnClickListener(v -> {
            startActivity(new Intent(this, EventFormActivity.class));
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
        });

    }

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
            startActivity(new Intent(this, ProfileActivity.class));
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
            finish();
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadEvents();
    }

    private void loadEvents() {
        listaEventos = eventoDao.obtenerTodos();
        EventoAdapter adapter = new EventoAdapter(listaEventos, this, usuarioDao);
        rv.setAdapter(adapter);
    }

    @Override
    public void onEventClick(int position) {
        Evento e = listaEventos.get(position);
        Intent i = new Intent(this, ViewEventActivity.class);
        i.putExtra("ID_EVENTO", e.getIdEvento());
        startActivity(i);
        overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
    }

    @Override
    public void onStarClick(int position) {
        Toast.makeText(this, "Evento guardado en favoritos", Toast.LENGTH_SHORT).show();
    }
}