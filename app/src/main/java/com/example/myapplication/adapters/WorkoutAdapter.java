package com.example.myapplication.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.R;
import com.example.myapplication.models.Entrenamiento;

import java.util.List;

public class WorkoutAdapter extends RecyclerView.Adapter<WorkoutViewHolder> {
    private List<Entrenamiento> listaEntrenamientos;
    private final WorkoutListener listener;

    public WorkoutAdapter(List<Entrenamiento> listaEntrenamientos, WorkoutListener listener) {
        this.listaEntrenamientos = listaEntrenamientos;
        this.listener = listener;
    }

    @NonNull
    @Override
    public WorkoutViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_workout, parent, false);
        return new WorkoutViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull WorkoutViewHolder holder, int position) {
        Entrenamiento e = listaEntrenamientos.get(position);

        int minutos = e.getTiempoTotal() / 60;
        int segundos = e.getTiempoTotal() % 60;
        String tiempoFormateado = String.format("%02d:%02d", minutos, segundos);

        holder.tvTitle.setText(e.getNombre());
        holder.tvDescription.setText(e.getComentarios());
        holder.tvSeries.setText(e.getNumSeries() + " series");
        holder.tvTime.setText(tiempoFormateado);

        holder.itemView.setOnClickListener(v -> {
            int pos = holder.getBindingAdapterPosition();
            if (listener != null && pos != RecyclerView.NO_POSITION) {
                listener.onWorkoutClick(pos);
            }
        });

        holder.ivDelete.setOnClickListener(v -> {
            int pos = holder.getBindingAdapterPosition();
            if (listener != null && pos != RecyclerView.NO_POSITION) {
                listener.onWorkoutDelete(pos);
            }
        });

    }

    @Override
    public int getItemCount() {
        return listaEntrenamientos.size();
    }

}