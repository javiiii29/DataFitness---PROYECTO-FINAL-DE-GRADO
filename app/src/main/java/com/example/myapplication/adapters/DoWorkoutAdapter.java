package com.example.myapplication.adapters;

import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.R;
import com.example.myapplication.models.Serie;

import java.util.ArrayList;
import java.util.List;

public class DoWorkoutAdapter extends RecyclerView.Adapter<DoWorkoutViewHolder> {

    private List<Serie> listaSeries;
    private SparseBooleanArray checkStates;
    private final DoWorkoutListener listener;

    public DoWorkoutAdapter(List<Serie> listaSeries, DoWorkoutListener listener) {
        this.listaSeries = listaSeries;
        this.listener = listener;
        this.checkStates = new SparseBooleanArray();
    }

    @NonNull
    @Override
    public DoWorkoutViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_do_workout, parent, false);
        return new DoWorkoutViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull DoWorkoutViewHolder holder, int position) {
        Serie s = listaSeries.get(position);

        String nombre;
        if (s.getNombreEjercicio() != null) {
            nombre = s.getNombreEjercicio();
        } else {
            nombre = "Ejercicio";
        }

        String peso;
        if (s.getPeso() != null) {
            peso = String.valueOf(s.getPeso());
        } else {
            peso = "0";
        }

        String reps;
        if (s.getRepeticiones() != null) {
            reps = String.valueOf(s.getRepeticiones());
        } else {
            reps = "0";
        }

        holder.tvNombre.setText(nombre);
        holder.tvDatos.setText(peso + " kg x " + reps + " reps");

        holder.cbCompletada.setOnCheckedChangeListener(null);
        holder.cbCompletada.setChecked(checkStates.get(position, false));

        holder.cbCompletada.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                checkStates.put(position, true);
            } else {
                checkStates.delete(position);
            }
            if (listener != null) {
                listener.onSerieChecked(position, isChecked);
            }
        });
    }

    @Override
    public int getItemCount() {
        return listaSeries.size();
    }

    public List<Serie> getSeriesCompletadas() {
        List<Serie> completadas = new ArrayList<>();
        for (int i = 0; i < listaSeries.size(); i++) {
            if (checkStates.get(i)) {
                completadas.add(listaSeries.get(i));
            }
        }
        return completadas;
    }
}