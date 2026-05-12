package com.example.myapplication.models;

import com.google.gson.annotations.SerializedName;

public class Serie {
    @SerializedName("id_serie")
    private Integer idSerie;

    @SerializedName("id_entrenamiento")
    private Integer idEntrenamiento;

    @SerializedName("nombre_ejercicio")
    private String nombreEjercicio;

    @SerializedName("peso")
    private Double peso;

    @SerializedName("repeticiones")
    private Integer repeticiones;

    @SerializedName("tiempo")
    private String tiempo;

    @SerializedName("recuperacion")
    private String recuperacion;

    public Serie() {
    }

    public Integer getIdSerie() {
        return idSerie;
    }

    public void setIdSerie(Integer idSerie) {
        this.idSerie = idSerie;
    }

    public Integer getIdEntrenamiento() {
        return idEntrenamiento;
    }

    public void setIdEntrenamiento(Integer idEntrenamiento) {
        this.idEntrenamiento = idEntrenamiento;
    }

    public String getNombreEjercicio() {
        return nombreEjercicio;
    }

    public void setNombreEjercicio(String nombreEjercicio) {
        this.nombreEjercicio = nombreEjercicio;
    }

    public Double getPeso() {
        return peso;
    }

    public void setPeso(Double peso) {
        this.peso = peso;
    }

    public Integer getRepeticiones() {
        return repeticiones;
    }

    public void setRepeticiones(Integer repeticiones) {
        this.repeticiones = repeticiones;
    }

    public String getTiempo() {
        return tiempo;
    }

    public void setTiempo(String tiempo) {
        this.tiempo = tiempo;
    }

    public String getRecuperacion() {
        return recuperacion;
    }

    public void setRecuperacion(String recuperacion) {
        this.recuperacion = recuperacion;
    }
}