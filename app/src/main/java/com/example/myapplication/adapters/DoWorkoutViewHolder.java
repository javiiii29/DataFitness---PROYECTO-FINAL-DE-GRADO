package com.example.myapplication.adapters;

import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.R;

public class DoWorkoutViewHolder extends RecyclerView.ViewHolder {
    public TextView tvNombre;
    public TextView tvDatos;
    public CheckBox cbCompletada;

    public DoWorkoutViewHolder(@NonNull View itemView) {
        super(itemView);
        tvNombre = itemView.findViewById(R.id.tvNombreEjercicioActivo);
        tvDatos = itemView.findViewById(R.id.tvDatosSerieActiva);
        cbCompletada = itemView.findViewById(R.id.cbSerieCompletada);
    }
}
