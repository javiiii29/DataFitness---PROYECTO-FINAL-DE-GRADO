package com.example.myapplication.models;

import com.google.gson.annotations.SerializedName;

public class AsistenciaResponse {
    @SerializedName("asiste")
    private boolean asiste;

    public AsistenciaResponse() {
    }

    public boolean isAsiste() {
        return asiste;
    }

    public void setAsiste(boolean asiste) {
        this.asiste = asiste;
    }
}