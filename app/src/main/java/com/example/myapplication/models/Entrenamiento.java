package com.example.myapplication.models;

import com.google.gson.annotations.SerializedName;

public class Entrenamiento {
    @SerializedName("id_entrenamiento")
    private Integer idEntrenamiento;

    @SerializedName("nombre_entrenamiento")
    private String nombre;

    @SerializedName("id_usuario")
    private Integer idUsuario;

    @SerializedName("fecha")
    private String fecha;

    @SerializedName("comentarios")
    private String comentarios;

    @SerializedName("num_series")
    private int numSeries;

    @SerializedName("tiempo_total")
    private int tiempoTotal;

    public Entrenamiento() {
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getIdEntrenamiento() {
        return idEntrenamiento;
    }

    public void setIdEntrenamiento(Integer idEntrenamiento) {
        this.idEntrenamiento = idEntrenamiento;
    }

    public Integer getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Integer idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getComentarios() {
        return comentarios;
    }

    public void setComentarios(String comentarios) {
        this.comentarios = comentarios;
    }

    public int getNumSeries() {
        return numSeries;
    }

    public void setNumSeries(int numSeries) {
        this.numSeries = numSeries;
    }

    public int getTiempoTotal() {
        return tiempoTotal;
    }

    public void setTiempoTotal(int tiempoTotal) {
        this.tiempoTotal = tiempoTotal;
    }
}