package com.example.myapplication.activities;

import android.content.ContentValues;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.myapplication.R;
//import com.example.myapplication.MainActivity;
import com.example.myapplication.manager.AuthManager;
import com.example.myapplication.database.DatabaseHelper;
import com.example.myapplication.dao.UsuarioDAO;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.password4j.Password;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Objects;

public class LoginActivity extends AppCompatActivity {

    private static final Logger log = LoggerFactory.getLogger(LoginActivity.class);
    private TextInputEditText etEmail;
    private TextInputEditText etPassword;
    private MaterialButton btnLogin;
    private TextView tvRegisterPrompt;
    private AuthManager authManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        initDependencies();
        initViews();
        setupListeners();
    }

    private void initDependencies() {
        DatabaseHelper dbHelper = new DatabaseHelper(this);
        UsuarioDAO usuarioDAO = new UsuarioDAO(dbHelper);
        authManager = new AuthManager(usuarioDAO);
    }

    private void initViews() {
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        tvRegisterPrompt = findViewById(R.id.tvRegisterPrompt);
    }


    private void setupListeners() {
        btnLogin.setOnClickListener(v -> {
            String email = Objects.requireNonNull(etEmail.getText()).toString().trim();
            String password = Objects.requireNonNull(etPassword.getText()).toString().trim();

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Rellena todos los campos", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                if (authManager.login(email, password)) {
                    Toast.makeText(this, "Bienvenido: " + authManager.getCurrentSession().getNombre(), Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(LoginActivity.this, WorkoutMenuActivity.class);
                    startActivity(intent);

                    overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
                    finish();

                } else {
                    Toast.makeText(this, "Email o contraseña incorrectos", Toast.LENGTH_SHORT).show();
                }
            } catch (Exception e) {

                Toast.makeText(this, "Error en la autenticación " + e.getMessage(), Toast.LENGTH_LONG).show();
            }
        });

        tvRegisterPrompt.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
            startActivity(intent);

            overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
            finish();
        });
    }
}