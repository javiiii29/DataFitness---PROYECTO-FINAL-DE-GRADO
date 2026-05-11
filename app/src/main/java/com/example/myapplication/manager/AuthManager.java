package com.example.myapplication.manager;

import com.example.myapplication.dao.UsuarioDAO;
import com.example.myapplication.models.Usuario;
import com.password4j.Password;

public class AuthManager {
    private final UsuarioDAO usuarioDao;
    private static Usuario currentSession;

    public AuthManager(UsuarioDAO dao) {
        this.usuarioDao = dao;
    }

    public boolean login(String email, String passwordPlana) {
        Usuario u = usuarioDao.findByEmail(email);
        if (u != null) {
            if (Password.check(passwordPlana, u.getPasswordHash()).withBcrypt()) {
                currentSession = u;
                return true;
            }
        }
        return false;
    }

    public boolean registrar(Usuario u, String passwordPlana) {
        String hash = Password.hash(passwordPlana).withBcrypt().getResult();
        u.setPasswordHash(hash);
        boolean insertado = usuarioDao.insert(u);
        if (insertado) {
            Usuario usuarioRecienCreado = usuarioDao.findByEmail(u.getEmail());
            currentSession = usuarioRecienCreado;
        }
        return insertado;
    }

    public void logout() {
        currentSession = null;
    }

    public Usuario getCurrentSession() {
        return currentSession;
    }
}