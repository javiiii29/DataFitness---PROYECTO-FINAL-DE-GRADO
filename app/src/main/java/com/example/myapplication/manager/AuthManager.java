package com.example.myapplication.manager;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Patterns;
import com.example.myapplication.models.Usuario;
import com.google.gson.Gson;
import com.password4j.Hash;
import com.password4j.Password;

public class AuthManager {
    private final SharedPreferences prefs;
    private static Usuario currentSession;

    public AuthManager(Context context) {
        this.prefs = context.getSharedPreferences("DataFitnessPrefs", Context.MODE_PRIVATE);
    }

    public String validarFormulario(String email, String pass) {
        if (email == null || email.isEmpty() || pass == null || pass.isEmpty()) {
            return "Todos los campos son obligatorios";
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            return "El formato del correo no es válido";
        }
        if (pass.length() < 6) {
            return "La contraseña debe tener al menos 6 caracteres";
        }
        return null;
    }

    public String generarHash(String pass) {
        Hash hash = Password.hash(pass).withBcrypt();
        return hash.getResult();
    }

    public boolean verificarPassword(String passPlana, String hashDb) {
        return Password.check(passPlana, hashDb).withBcrypt();
    }

    public void saveSession(Usuario u) {
        currentSession = u;
        prefs.edit().putString("user_session", new Gson().toJson(u)).apply();
    }

    public Usuario getCurrentSession() {
        if (currentSession == null) {
            String json = prefs.getString("user_session", null);
            if (json != null) currentSession = new Gson().fromJson(json, Usuario.class);
        }
        return currentSession;
    }

    public void logout() {
        currentSession = null;
        prefs.edit().remove("user_session").apply();
    }
}