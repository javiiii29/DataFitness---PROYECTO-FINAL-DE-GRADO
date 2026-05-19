package com.example.myapplication.activities;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.myapplication.R;
import com.example.myapplication.manager.WorkoutManager;
import com.example.myapplication.models.Serie;
import com.example.myapplication.models.SerieResponse;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

import java.util.Objects;

public class SetFormActivity extends AppCompatActivity {

    private TextInputEditText etName, etWeight, etReps, etTime, etRecovery;
    private MaterialButton btnAdd;
    private ImageView btnBack;
    private WorkoutManager workoutManager;
    private int trainingId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_set_form);

        trainingId = getIntent().getIntExtra("TRAINING_ID", -1);

        initDependencies();
        initViews();
        setupListeners();
    }

    private void initDependencies() {
        workoutManager = new WorkoutManager();
    }

    private void initViews() {
        etName = findViewById(R.id.etNameExercise);
        etWeight = findViewById(R.id.etNameWeight);
        etReps = findViewById(R.id.etRepetitions);
        etTime = findViewById(R.id.etTime);
        etRecovery = findViewById(R.id.etRecovery);
        btnAdd = findViewById(R.id.setRegisterBtn);
        btnBack = findViewById(R.id.btnBack);
    }

    private void setupListeners() {
        btnAdd.setOnClickListener(v -> {
            guardarSerie();
        });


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
            nuevaSerie.setPeso(Double.parseDouble(Objects.requireNonNull(etWeight.getText()).toString()));
            nuevaSerie.setRepeticiones(Integer.parseInt(Objects.requireNonNull(etReps.getText()).toString()));

            nuevaSerie.setTiempo(Objects.requireNonNull(etTime.getText()).toString());
            nuevaSerie.setRecuperacion(Objects.requireNonNull(etRecovery.getText()).toString());

            workoutManager.añadirSerie(nuevaSerie, new WorkoutManager.WorkoutCallback<>() {
                @Override
                public void onSuccess(SerieResponse result) {
                    Toast.makeText(SetFormActivity.this, "Serie añadida correctamente", Toast.LENGTH_SHORT).show();
                    limpiarFormulario();
                    overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
                    finish();
                }

                @Override
                public void onError(String error) {
                    Toast.makeText(SetFormActivity.this, "Error al guardar: " + error, Toast.LENGTH_SHORT).show();
                }
            });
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