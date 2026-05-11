package com.example.myapplication.models;

public class Serie {
    private int idSerie;
    private int idEntrenamiento;
    private String nombreEjercicio;
    private float peso;
    private int repeticiones;
    private int tiempo;
    private int recuperacion;

    public Serie() {
    }

    public Serie(int idEntrenamiento, String nombreEjercicio, float peso, int repeticiones, int tiempo, int recuperacion) {
        this.idEntrenamiento = idEntrenamiento;
        this.nombreEjercicio = nombreEjercicio;
        this.peso = peso;
        this.repeticiones = repeticiones;
        this.tiempo = tiempo;
        this.recuperacion = recuperacion;
    }

    public int getIdSerie() {
        return idSerie;
    }

    public void setIdSerie(int idSerie) {
        this.idSerie = idSerie;
    }

    public int getIdEntrenamiento() {
        return idEntrenamiento;
    }

    public void setIdEntrenamiento(int idEntrenamiento) {
        this.idEntrenamiento = idEntrenamiento;
    }

    public String getNombreEjercicio() {
        return nombreEjercicio;
    }

    public void setNombreEjercicio(String nombreEjercicio) {
        this.nombreEjercicio = nombreEjercicio;
    }

    public float getPeso() {
        return peso;
    }

    public void setPeso(float peso) {
        this.peso = peso;
    }

    public int getRepeticiones() {
        return repeticiones;
    }

    public void setRepeticiones(int repeticiones) {
        this.repeticiones = repeticiones;
    }

    public int getTiempo() {
        return tiempo;
    }

    public void setTiempo(int tiempo) {
        this.tiempo = tiempo;
    }

    public int getRecuperacion() {
        return recuperacion;
    }

    public void setRecuperacion(int recuperacion) {
        this.recuperacion = recuperacion;
    }
}