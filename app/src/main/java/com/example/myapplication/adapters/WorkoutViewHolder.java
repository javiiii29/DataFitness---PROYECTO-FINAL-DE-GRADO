package com.example.myapplication.adapters;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.myapplication.R;

public class WorkoutViewHolder extends RecyclerView.ViewHolder {
    public TextView tvTitle, tvDescription, tvSeries, tvTime;
    public ImageView ivDelete, ivStar, ivEdit;

    public WorkoutViewHolder(@NonNull View itemView) {
        super(itemView);
        tvTitle = itemView.findViewById(R.id.titleWorkout);
        tvDescription = itemView.findViewById(R.id.workoutDescription);
        tvSeries = itemView.findViewById(R.id.numberSeries);
        tvTime = itemView.findViewById(R.id.tiempoEntreno);
        ivDelete = itemView.findViewById(R.id.ivDeleteWorkout);
        ivStar = itemView.findViewById(R.id.ivStarWorkout);
        ivEdit = itemView.findViewById(R.id.ivEditWorkout);
    }
}