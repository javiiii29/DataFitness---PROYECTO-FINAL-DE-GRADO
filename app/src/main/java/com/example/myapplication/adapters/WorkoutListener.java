package com.example.myapplication.adapters;

public interface WorkoutListener {
    void onWorkoutClick(int position);
    void onWorkoutDelete(int position);
    void onWorkoutEdit(int position);
    void onWorkoutStar(int position);
}