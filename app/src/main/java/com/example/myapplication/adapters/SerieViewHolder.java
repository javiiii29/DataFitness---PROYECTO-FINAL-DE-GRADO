package com.example.myapplication.adapters;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.R;

public class SerieViewHolder extends RecyclerView.ViewHolder {
    public TextView tvNombre;
    public ImageView ivEdit, ivDelete;

    public SerieViewHolder(@NonNull View itemView) {
        super(itemView);
        tvNombre = itemView.findViewById(R.id.tvNombreSerie);
        ivDelete = itemView.findViewById(R.id.imageView2);
    }
}