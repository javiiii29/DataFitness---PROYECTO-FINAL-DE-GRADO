package com.example.myapplication.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.R;
import com.example.myapplication.models.Evento;

import java.util.List;

public class EventoAdapter extends RecyclerView.Adapter<EventoViewHolder> {

    private final List<Evento> lista;
    private final EventListener listener;

    public EventoAdapter(List<Evento> lista, EventListener listener) {
        this.lista = lista;
        this.listener = listener;
    }

    @NonNull
    @Override
    public EventoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_event, parent, false);
        return new EventoViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull EventoViewHolder holder, int position) {
        Evento e = lista.get(position);

        holder.tvTitulo.setText(e.getNombre());
        holder.tvFechaHora.setText(e.getFecha() + " - " + e.getHora());
        holder.tvDesc.setText(e.getSubtitulo());
        holder.tvParticipantes.setText("Max: " + e.getMaxParticipantes());
        holder.tvLocalizacion.setText(e.getZona());

        if (e.getNombreOrganizador() != null) {
            holder.tvOrganizador.setText("Org: " + e.getNombreOrganizador());
        } else {
            holder.tvOrganizador.setText("Org: Usuario " + e.getIdUsuario());
        }

        holder.itemView.setOnClickListener(v -> listener.onEventClick(holder.getAdapterPosition()));
        holder.ivStar.setOnClickListener(v -> listener.onStarClick(holder.getAdapterPosition()));
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }
}