package com.example.myapplication.models;

public class Entrenamiento {
    private String nombre;
    private int idEntrenamiento;
    private int idUsuario;
    private String fecha;
    private String comentarios;

    public Entrenamiento() {
    }

    public Entrenamiento(int idUsuario, String fecha, String comentarios) {
        this.idUsuario = idUsuario;
        this.fecha = fecha;
        this.comentarios = comentarios;
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getIdEntrenamiento() {
        return idEntrenamiento;
    }

    public void setIdEntrenamiento(int idEntrenamiento) {
        this.idEntrenamiento = idEntrenamiento;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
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
}