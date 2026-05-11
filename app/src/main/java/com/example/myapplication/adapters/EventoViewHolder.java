package com.example.myapplication.adapters;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.R;

public class EventoViewHolder extends RecyclerView.ViewHolder {
    public TextView tvTitulo, tvFechaHora, tvOrganizador, tvDesc, tvParticipantes, tvLocalizacion;
    public ImageView ivStar;

    public EventoViewHolder(@NonNull View v) {
        super(v);
        tvTitulo = v.findViewById(R.id.tituloEvent);
        tvFechaHora = v.findViewById(R.id.etFechaHora);
        tvOrganizador = v.findViewById(R.id.nombreOrganizadorTv);
        tvDesc = v.findViewById(R.id.eventDescriptionTv);
        tvParticipantes = v.findViewById(R.id.maxParticipantesTv);
        tvLocalizacion = v.findViewById(R.id.localizacionTv);
        ivStar = v.findViewById(R.id.saveEventIv);
    }
}