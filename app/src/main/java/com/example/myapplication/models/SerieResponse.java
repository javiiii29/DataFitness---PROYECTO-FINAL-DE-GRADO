package com.example.myapplication.models;

import com.google.gson.annotations.SerializedName;

public class SerieResponse {
    @SerializedName("id_serie")
    private int idSerie;

    public int getIdSerie() {
        return idSerie;
    }
}