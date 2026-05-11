package com.example.myapplication.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.R;
import com.example.myapplication.dao.UsuarioDAO;
import com.example.myapplication.models.Evento;
import com.example.myapplication.models.Usuario;

import java.util.List;

public class EventoAdapter extends RecyclerView.Adapter<EventoViewHolder> {

    private final List<Evento> lista;
    private final EventListener listener;
    private final UsuarioDAO usuarioDao;

    public EventoAdapter(List<Evento> lista, EventListener listener, UsuarioDAO usuarioDao) {
        this.lista = lista;
        this.listener = listener;
        this.usuarioDao = usuarioDao;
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

        // Buscamos el nombre del organizador
        Usuario organzador = usuarioDao.findById(e.getIdUsuario());
        if (organzador != null) {
            holder.tvOrganizador.setText("Org: " + organzador.getNombre());
        }

        holder.itemView.setOnClickListener(v -> listener.onEventClick(holder.getAdapterPosition()));
        holder.ivStar.setOnClickListener(v -> listener.onStarClick(holder.getAdapterPosition()));
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }
}