package com.example.myapplication.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.R;
import com.example.myapplication.dao.SerieDAO;
import com.example.myapplication.models.Entrenamiento;

import java.util.List;

public class WorkoutAdapter extends RecyclerView.Adapter<WorkoutViewHolder> {
    private List<Entrenamiento> listaEntrenamientos;
    private WorkoutListener listener;
    private SerieDAO serieDao;

    public WorkoutAdapter(List<Entrenamiento> listaEntrenamientos, WorkoutListener listener, SerieDAO serieDao) {
        this.listaEntrenamientos = listaEntrenamientos;
        this.listener = listener;
        this.serieDao = serieDao;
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

        int idEntreno = e.getIdEntrenamiento();
        int numSeries = serieDao.getCantidadSeries(idEntreno);
        int segundosTotales = serieDao.getTiempoTotal(idEntreno);

        int minutos = segundosTotales / 60;
        int segundos = segundosTotales % 60;
        String tiempoFormateado = String.format("%02d:%02d", minutos, segundos);

        holder.tvTitle.setText(e.getFecha());
        holder.tvDescription.setText(e.getComentarios());
        holder.tvSeries.setText(numSeries + " series");
        holder.tvTime.setText(tiempoFormateado);

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onWorkoutClick(holder.getLayoutPosition());
        });

        holder.ivDelete.setOnClickListener(v -> {
            if (listener != null) listener.onWorkoutDelete(holder.getLayoutPosition());
        });

        holder.ivEdit.setOnClickListener(v -> {
            if (listener != null) listener.onWorkoutEdit(holder.getLayoutPosition());
        });

        holder.ivStar.setOnClickListener(v -> {
            if (listener != null) listener.onWorkoutStar(holder.getLayoutPosition());
        });
    }

    @Override
    public int getItemCount() {
        return listaEntrenamientos.size();
    }

    public void actualizarDatos(List<Entrenamiento> nuevosDatos) {
        this.listaEntrenamientos = nuevosDatos;
        notifyDataSetChanged();
    }
}