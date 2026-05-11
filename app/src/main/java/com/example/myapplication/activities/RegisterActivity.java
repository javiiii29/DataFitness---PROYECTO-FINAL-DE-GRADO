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
import com.example.myapplication.database.DatabaseHelper;
import com.example.myapplication.dao.UsuarioDAO;
import com.example.myapplication.models.Usuario;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

import java.util.Calendar;
import java.util.Objects;

public class RegisterActivity extends AppCompatActivity {

    private TextInputEditText etName;
    private TextInputEditText etSurnameOne;
    private TextInputEditText etUsername;
    private TextInputEditText etEmail;
    private TextInputEditText etCity;
    private TextInputEditText etCP;
    private TextInputEditText etYear;
    private TextInputEditText etHeight;
    private TextInputEditText etWeight;
    private TextInputEditText etPassword;
    private Spinner spinnerNivel, spinnerObjetivos;
    private MaterialButton btnReg;
    private AuthManager authManager;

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
        DatabaseHelper dbHelper = new DatabaseHelper(this);
        UsuarioDAO usuarioDAO = new UsuarioDAO(dbHelper);
        authManager = new AuthManager(usuarioDAO);
    }

    private void initViews() {
        etName = findViewById(R.id.etName);
        etSurnameOne = findViewById(R.id.etSurnameOne);
        etUsername = findViewById(R.id.etSurnameTwo);
        etEmail = findViewById(R.id.etEmailReg);
        etCity = findViewById(R.id.etCiudadResidencia);
        etCP = findViewById(R.id.etCodigoPostal);
        //TextInputEditText etDay = findViewById(R.id.etDiaNacimiento);
        //TextInputEditText etMonth = findViewById(R.id.etMesNacimiento);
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
        nuevoUsuario.setEstatura(Float.parseFloat(Objects.requireNonNull(etHeight.getText()).toString()));
        nuevoUsuario.setPeso(Float.parseFloat(Objects.requireNonNull(etWeight.getText()).toString()));
        int edad = calcularEdad(Integer.parseInt(Objects.requireNonNull(etYear.getText()).toString()));
        nuevoUsuario.setEdad(edad);
        String passwordPlana = Objects.requireNonNull(etPassword.getText()).toString();

        if (authManager.registrar(nuevoUsuario, passwordPlana)) {
            Toast.makeText(this, "Registro completado con éxito", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(RegisterActivity.this, WorkoutMenuActivity.class);
            startActivity(intent);
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
            finish();
        } else {
            Toast.makeText(this, "Error al registrar. El email podría estar duplicado.", Toast.LENGTH_SHORT).show();
        }
    }

    private boolean camposVacios() {
        return Objects.requireNonNull(etName.getText()).toString().isEmpty() || Objects.requireNonNull(etEmail.getText()).toString().isEmpty() ||
                Objects.requireNonNull(etPassword.getText()).toString().isEmpty() || Objects.requireNonNull(etHeight.getText()).toString().isEmpty() ||
                Objects.requireNonNull(etWeight.getText()).toString().isEmpty();
    }

    private int calcularEdad(int anioNacimiento) {
        int anioActual = Calendar.getInstance().get(Calendar.YEAR);
        return anioActual - anioNacimiento;
    }
}