package com.example.myapplication.activities;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.myapplication.R;
import com.example.myapplication.dao.SerieDAO;
import com.example.myapplication.database.DatabaseHelper;
import com.example.myapplication.models.Serie;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

import java.util.Objects;

public class SetFormActivity extends AppCompatActivity {

    private TextInputEditText etName, etWeight, etReps, etTime, etRecovery;
    private MaterialButton btnAdd;
    private ImageView btnBack;
    private SerieDAO serieDao;
    private int trainingId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_set_form);

        // Recuperamos el ID del entrenamiento del Intent
        trainingId = getIntent().getIntExtra("TRAINING_ID", -1);

        initDependencies();
        initViews();
        setupListeners();
    }

    private void initDependencies() {
        DatabaseHelper dbHelper = new DatabaseHelper(this);
        serieDao = new SerieDAO(dbHelper);
    }

    private void initViews() {
        etName = findViewById(R.id.etNameExercise);
        etWeight = findViewById(R.id.etNameWeight); // ID según tu XML
        etReps = findViewById(R.id.etRepetitions);
        etTime = findViewById(R.id.etTime);
        etRecovery = findViewById(R.id.etRecovery);
        btnAdd = findViewById(R.id.setRegisterBtn);
        btnBack = findViewById(R.id.btnBack);
    }

    private void setupListeners() {
        btnAdd.setOnClickListener(v -> guardarSerie());
        btnBack.setOnClickListener(v -> {
            finish();
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
        });
    }

    private void guardarSerie() {
        if (validarCampos()) {
            Serie nuevaSerie = new Serie();
            nuevaSerie.setIdEntrenamiento(trainingId);
            nuevaSerie.setNombreEjercicio(Objects.requireNonNull(etName.getText()).toString());
            nuevaSerie.setPeso(Float.parseFloat(Objects.requireNonNull(etWeight.getText()).toString()));
            nuevaSerie.setRepeticiones(Integer.parseInt(Objects.requireNonNull(etReps.getText()).toString()));
            nuevaSerie.setTiempo(Integer.parseInt(Objects.requireNonNull(etTime.getText()).toString()));
            nuevaSerie.setRecuperacion(Integer.parseInt(Objects.requireNonNull(etRecovery.getText()).toString()));

            if (serieDao.insert(nuevaSerie)) {
                Toast.makeText(this, "Serie añadida correctamente", Toast.LENGTH_SHORT).show();
                limpiarFormulario();
                overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
                finish();
            } else {
                Toast.makeText(this, "Error al guardar la serie", Toast.LENGTH_SHORT).show();
            }
        }
    }

    private boolean validarCampos() {
        if (Objects.requireNonNull(etName.getText()).toString().isEmpty() ||
                Objects.requireNonNull(etWeight.getText()).toString().isEmpty() ||
                Objects.requireNonNull(etReps.getText()).toString().isEmpty()) {

            Toast.makeText(this, "Nombre, peso y repeticiones son obligatorios", Toast.LENGTH_SHORT).show();
            return false;
        }

        if (trainingId == -1) {
            Toast.makeText(this, "Error: No hay un entrenamiento activo", Toast.LENGTH_SHORT).show();
            return false;
        }

        return true;
    }

    private void limpiarFormulario() {
        etName.setText("");
        etWeight.setText("");
        etReps.setText("");
        etTime.setText("");
        etRecovery.setText("");
        etName.requestFocus();
    }
}