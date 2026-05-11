package com.example.myapplication.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.myapplication.R;
import com.example.myapplication.models.Serie;
import java.util.List;

public class SerieAdapter extends RecyclerView.Adapter<SerieViewHolder> {
    private List<Serie> listaSeries;
    private final SerieListener listener;

    public SerieAdapter(List<Serie> listaSeries, SerieListener listener) {
        this.listaSeries = listaSeries;
        this.listener = listener;
    }

    @NonNull
    @Override
    public SerieViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_set, parent, false);
        return new SerieViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SerieViewHolder holder, int position) {
        Serie serie = listaSeries.get(position);
        holder.tvNombre.setText(serie.getNombreEjercicio() + " - " + serie.getPeso() + "kg");

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onSerieClick(holder.getLayoutPosition());
            }
        });

        holder.ivEdit.setOnClickListener(v -> {
            if (listener != null) {
                listener.onSerieEdit(holder.getLayoutPosition());
            }
        });

        holder.ivDelete.setOnClickListener(v -> {
            if (listener != null) {
                listener.onSerieDelete(holder.getLayoutPosition());
            }
        });
    }

    @Override
    public int getItemCount() {
        return listaSeries.size();
    }

    public void actualizarDatos(List<Serie> nuevasSeries) {
        this.listaSeries = nuevasSeries;
        notifyDataSetChanged();
    }
}