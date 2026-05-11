package com.example.myapplication.manager;

import com.example.myapplication.dao.EntrenamientoDAO;
import com.example.myapplication.models.Entrenamiento;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class WorkoutManager {
    private final EntrenamientoDAO entrenamientoDao;
    private Entrenamiento currentWorkout;

    public WorkoutManager(EntrenamientoDAO dao) {
        this.entrenamientoDao = dao;
    }

    public boolean iniciarEntrenamiento(int userId) {
        this.currentWorkout = new Entrenamiento();
        this.currentWorkout.setIdUsuario(userId);
        String fechaActual = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(new Date());
        this.currentWorkout.setFecha(fechaActual);
        this.currentWorkout.setComentarios("");

        boolean insertado = entrenamientoDao.insert(currentWorkout);

        if (insertado) {
            Entrenamiento guardado = entrenamientoDao.findLastByUserId(userId);
            if (guardado != null) {
                this.currentWorkout.setIdEntrenamiento(guardado.getIdEntrenamiento());
                return true;
            }
        }
        return false;
    }

    public boolean finalizarEntrenamiento(String nombre, String comentarios) {
        if (currentWorkout != null) {
            currentWorkout.setComentarios(comentarios);
            boolean actualizado = entrenamientoDao.update(currentWorkout);
            if (actualizado) {
                this.currentWorkout = null;
                return true;
            }
        }
        return false;
    }

    public void cancelarEntrenamiento() {
        if (currentWorkout != null) {
            entrenamientoDao.delete(currentWorkout.getIdEntrenamiento());
            this.currentWorkout = null;
        }
    }

    public Entrenamiento getCurrentWorkout() {
        return currentWorkout;
    }
}