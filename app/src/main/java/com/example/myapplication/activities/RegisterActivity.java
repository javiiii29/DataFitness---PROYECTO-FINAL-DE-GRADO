package com.example.myapplication.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import android.widget.ArrayAdapter;
import android.widget.DatePicker;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.NonNull;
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

    private TextInputEditText etName, etSurnameOne, etUsername, etEmail, etCity, etCP, etHeight, etWeight, etPassword;
    private DatePicker calendarioDp;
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
        setupDatePicker();

        btnReg.setOnClickListener(v -> {
            ejecutarRegistro();
        });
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
        calendarioDp = findViewById(R.id.calendarioDp);
        etHeight = findViewById(R.id.etAltura);
        etWeight = findViewById(R.id.etPeso);
        etPassword = findViewById(R.id.etPasswordReg);
        spinnerNivel = findViewById(R.id.spinnerNivel);
        spinnerObjetivos = findViewById(R.id.spinnerObjetivos);
        btnReg = findViewById(R.id.btnReg);
    }

    private void setupDatePicker() {
        Calendar c = Calendar.getInstance();
        int year = c.get(Calendar.YEAR) - 18;
        int month = c.get(Calendar.MONTH);
        int day = c.get(Calendar.DAY_OF_MONTH);

        calendarioDp.init(year, month, day, null);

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
        String email = Objects.requireNonNull(etEmail.getText()).toString();
        String password = Objects.requireNonNull(etPassword.getText()).toString();
        String name = Objects.requireNonNull(etName.getText()).toString();

        String errorAuth = authManager.validarFormulario(email, password);

        if (name.isEmpty()) {
            etName.setError("El nombre es obligatorio");
            return;
        }

        if (errorAuth != null) {
            if (errorAuth.contains("correo")) etEmail.setError(errorAuth);
            else if (errorAuth.contains("Contraseña") || errorAuth.contains("caracteres"))
                etPassword.setError(errorAuth);
            else Toast.makeText(this, errorAuth, Toast.LENGTH_SHORT).show();
            return;
        }

        if (Objects.requireNonNull(etHeight.getText()).toString().isEmpty() ||
                Objects.requireNonNull(etWeight.getText()).toString().isEmpty()) {
            Toast.makeText(this, "Completa los datos físicos", Toast.LENGTH_SHORT).show();
            return;
        }

        int selYear = calendarioDp.getYear();
        int selMonth = calendarioDp.getMonth();
        int selDay = calendarioDp.getDayOfMonth();

        Usuario nuevoUsuario = new Usuario();
        nuevoUsuario.setNombre(name);
        nuevoUsuario.setApellidos(Objects.requireNonNull(etSurnameOne.getText()).toString());
        nuevoUsuario.setUsername(Objects.requireNonNull(etUsername.getText()).toString());
        nuevoUsuario.setEmail(email);
        nuevoUsuario.setCiudadResidencia(Objects.requireNonNull(etCity.getText()).toString());
        nuevoUsuario.setCodigoPostal(Objects.requireNonNull(etCP.getText()).toString());
        nuevoUsuario.setNivelExperiencia(spinnerNivel.getSelectedItem().toString());
        nuevoUsuario.setObjetivos(spinnerObjetivos.getSelectedItem().toString());
        nuevoUsuario.setEstatura(Double.parseDouble(etHeight.getText().toString()));
        nuevoUsuario.setPeso(Double.parseDouble(etWeight.getText().toString()));
        nuevoUsuario.setEdad(calcularEdad(selYear, selMonth, selDay));

        nuevoUsuario.setPasswordHash(authManager.generarHash(password));

        userApi.registrar(nuevoUsuario).enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<Usuario> call, @NonNull Response<Usuario> response) {
                if (response.isSuccessful() && response.body() != null) {
                    authManager.saveSession(response.body());
                    Toast.makeText(RegisterActivity.this, "Registro completado con éxito", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(RegisterActivity.this, WorkoutMenuActivity.class);
                    startActivity(intent);
                    overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
                    finish();
                } else {
                    Toast.makeText(RegisterActivity.this, "Error: El email ya existe o datos inválidos", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(@NonNull Call<Usuario> call, @NonNull Throwable t) {
                Toast.makeText(RegisterActivity.this, "Error de red: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private int calcularEdad(int year, int month, int day) {
        Calendar hoy = Calendar.getInstance();
        int edad = hoy.get(Calendar.YEAR) - year;

        if (hoy.get(Calendar.MONTH) < month || (hoy.get(Calendar.MONTH) == month && hoy.get(Calendar.DAY_OF_MONTH) < day)) {
            edad--;
        }

        return edad;
    }
}