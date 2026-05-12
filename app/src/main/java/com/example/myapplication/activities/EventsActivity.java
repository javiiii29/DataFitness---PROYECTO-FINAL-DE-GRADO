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
import com.example.myapplication.manager.CommunityManager;
import com.example.myapplication.models.Evento;
import com.google.android.material.button.MaterialButton;
import java.util.List;

public class EventsActivity extends AppCompatActivity implements EventListener {

    private RecyclerView rv;
    private CommunityManager communityManager;
    private List<Evento> listaEventos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_events);

        communityManager = new CommunityManager();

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
            // Ya estamos en esta activity, pero si quieres refrescar:
            loadEvents();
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
        communityManager.obtenerEventos(new CommunityManager.CommunityCallback<List<Evento>>() {
            @Override
            public void onSuccess(List<Evento> result) {
                listaEventos = result;
                // He quitado el usuarioDao del constructor del adapter porque ya no existe
                EventoAdapter adapter = new EventoAdapter(listaEventos, EventsActivity.this);
                rv.setAdapter(adapter);
            }

            @Override
            public void onError(String error) {
                Toast.makeText(EventsActivity.this, "Error al cargar eventos: " + error, Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public void onEventClick(int position) {
        if (listaEventos != null && position < listaEventos.size()) {
            Evento e = listaEventos.get(position);
            Intent i = new Intent(this, ViewEventActivity.class);
            // Pasamos el ID del evento (ahora es Long por el modelo nuevo)
            i.putExtra("ID_EVENTO", e.getIdEvento());
            startActivity(i);
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
        }
    }

    @Override
    public void onStarClick(int position) {
        Toast.makeText(this, "Evento guardado en favoritos", Toast.LENGTH_SHORT).show();
    }
}