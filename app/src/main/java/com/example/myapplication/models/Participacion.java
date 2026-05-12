package com.example.myapplication.models;

import com.google.gson.annotations.SerializedName;

public class Participacion {
    @SerializedName("id_evento")
    private int idEvento;

    @SerializedName("id_usuario")
    private long idUsuario;

    public Participacion() {
    }

    public Participacion(int idEvento, long idUsuario) {
        this.idEvento = idEvento;
        this.idUsuario = idUsuario;
    }

    public int getIdEvento() {
        return idEvento;
    }

    public void setIdEvento(int idEvento) {
        this.idEvento = idEvento;
    }

    public long getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(long idUsuario) {
        this.idUsuario = idUsuario;
    }
}