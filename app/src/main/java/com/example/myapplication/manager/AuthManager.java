package com.example.myapplication.manager;

import android.content.Context;
import android.content.SharedPreferences;
import com.example.myapplication.models.Usuario;
import com.google.gson.Gson;

public class AuthManager {
    private final SharedPreferences prefs;
    private static Usuario currentSession;

    public AuthManager(Context context) {
        this.prefs = context.getSharedPreferences("DataFitnessPrefs", Context.MODE_PRIVATE);
    }

    public void saveSession(Usuario u) {
        currentSession = u;
        String userJson = new Gson().toJson(u);
        prefs.edit().putString("user_session", userJson).apply();
    }

    public Usuario getCurrentSession() {
        if (currentSession == null) {
            String userJson = prefs.getString("user_session", null);
            if (userJson != null) {
                currentSession = new Gson().fromJson(userJson, Usuario.class);
            }
        }
        return currentSession;
    }

    public void logout() {
        currentSession = null;
        prefs.edit().remove("user_session").apply();
    }
}