package com.example.myapplication.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.example.myapplication.R;
import com.example.myapplication.manager.AuthManager;
import com.example.myapplication.models.Usuario;
import com.example.myapplication.network.RetrofitClient;
import com.example.myapplication.network.UserApi;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

import java.util.Calendar;
import java.util.Objects;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class RegisterActivity extends AppCompatActivity {

    private TextInputEditText etName, etSurnameOne, etUsername, etEmail, etCity, etCP, etYear, etHeight, etWeight, etPassword;
    private Spinner spinnerNivel, spinnerObjetivos;
    private MaterialButton btnReg;
    private AuthManager authManager;
    private UserApi userApi;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        initDependencies();
        initViews();
        setupSpinners();

        btnReg.setOnClickListener(v -> ejecutarRegistro());
    }

    private void initDependencies() {
        authManager = new AuthManager(this);
        userApi = RetrofitClient.getInstance().create(UserApi.class);
    }

    private void initViews() {
        etName = findViewById(R.id.etName);
        etSurnameOne = findViewById(R.id.etSurnameOne);
        etUsername = findViewById(R.id.etSurnameTwo);
        etEmail = findViewById(R.id.etEmailReg);
        etCity = findViewById(R.id.etCiudadResidencia);
        etCP = findViewById(R.id.etCodigoPostal);
        etYear = findViewById(R.id.etAnioNacimiento);
        etHeight = findViewById(R.id.etAltura);
        etWeight = findViewById(R.id.etPeso);
        etPassword = findViewById(R.id.etPasswordReg);
        spinnerNivel = findViewById(R.id.spinnerNivel);
        spinnerObjetivos = findViewById(R.id.spinnerObjetivos);
        btnReg = findViewById(R.id.btnReg);
    }

    private void setupSpinners() {
        String[] opciones = {"Principiante", "Intermedio", "Avanzado", "Profesional"};
        String[] listaObjetivos = {"Perder peso", "Ganar masa muscular", "Resistencia", "Mantenimiento", "Movilidad"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, opciones);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerNivel.setAdapter(adapter);

        ArrayAdapter<String> adapterObj = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, listaObjetivos);
        adapterObj.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerObjetivos.setAdapter(adapterObj);
    }

    private void ejecutarRegistro() {
        if (camposVacios()) {
            Toast.makeText(this, "Por favor, rellena todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        Usuario nuevoUsuario = new Usuario();
        nuevoUsuario.setNombre(Objects.requireNonNull(etName.getText()).toString());
        nuevoUsuario.setApellidos(Objects.requireNonNull(etSurnameOne.getText()).toString());
        nuevoUsuario.setUsername(Objects.requireNonNull(etUsername.getText()).toString());
        nuevoUsuario.setEmail(Objects.requireNonNull(etEmail.getText()).toString());
        nuevoUsuario.setCiudadResidencia(Objects.requireNonNull(etCity.getText()).toString());
        nuevoUsuario.setCodigoPostal(Objects.requireNonNull(etCP.getText()).toString());
        nuevoUsuario.setNivelExperiencia(spinnerNivel.getSelectedItem().toString());
        nuevoUsuario.setObjetivos(spinnerObjetivos.getSelectedItem().toString());
        nuevoUsuario.setEstatura(Double.parseDouble(Objects.requireNonNull(etHeight.getText()).toString()));
        nuevoUsuario.setPeso(Double.parseDouble(Objects.requireNonNull(etWeight.getText()).toString()));
        nuevoUsuario.setEdad(calcularEdad(Integer.parseInt(Objects.requireNonNull(etYear.getText()).toString())));
        nuevoUsuario.setPasswordHash(Objects.requireNonNull(etPassword.getText()).toString());

        userApi.registrar(nuevoUsuario).enqueue(new Callback<Usuario>() {
            @Override
            public void onResponse(Call<Usuario> call, Response<Usuario> response) {
                if (response.isSuccessful() && response.body() != null) {
                    authManager.saveSession(response.body());
                    Toast.makeText(RegisterActivity.this, "Registro completado con éxito", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(RegisterActivity.this, EventsActivity.class);
                    startActivity(intent);
                    overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
                    finish();
                } else {
                    Toast.makeText(RegisterActivity.this, "Error: El email ya existe o datos inválidos", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Usuario> call, Throwable t) {
                Toast.makeText(RegisterActivity.this, "Error de red: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private boolean camposVacios() {
        return Objects.requireNonNull(etName.getText()).toString().isEmpty() ||
                Objects.requireNonNull(etEmail.getText()).toString().isEmpty() ||
                Objects.requireNonNull(etPassword.getText()).toString().isEmpty() ||
                Objects.requireNonNull(etHeight.getText()).toString().isEmpty() ||
                Objects.requireNonNull(etWeight.getText()).toString().isEmpty();
    }

    private int calcularEdad(int anioNacimiento) {
        int anioActual = Calendar.getInstance().get(Calendar.YEAR);
        return anioActual - anioNacimiento;
    }
}