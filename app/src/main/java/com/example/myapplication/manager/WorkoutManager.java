package com.example.myapplication.manager;

import com.example.myapplication.models.Entrenamiento;
import com.example.myapplication.models.Serie;
import com.example.myapplication.models.SerieResponse;
import com.example.myapplication.network.RetrofitClient;
import com.example.myapplication.network.WorkoutApi;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class WorkoutManager {
    private final WorkoutApi api;
    private Entrenamiento current;

    public WorkoutManager() {
        this.api = RetrofitClient.getInstance().create(WorkoutApi.class);
    }

    public void obtenerEntrenamientos(long idUsuario, WorkoutCallback<List<Entrenamiento>> cb) {
        api.obtenerEntrenamientos(idUsuario).enqueue(new Callback<List<Entrenamiento>>() {
            @Override
            public void onResponse(Call<List<Entrenamiento>> call, Response<List<Entrenamiento>> r) {
                if (r.isSuccessful() && r.body() != null) {
                    cb.onSuccess(r.body());
                } else {
                    cb.onError("Error al obtener entrenamientos");
                }
            }

            @Override
            public void onFailure(Call<List<Entrenamiento>> call, Throwable t) {
                cb.onError(t.getMessage());
            }
        });
    }

    public void crearEntrenamiento(Entrenamiento e, WorkoutCallback<Entrenamiento> cb) {
        api.crearEntrenamiento(e).enqueue(new Callback<Entrenamiento>() {
            @Override
            public void onResponse(Call<Entrenamiento> call, Response<Entrenamiento> r) {
                if (r.isSuccessful() && r.body() != null) {
                    current = r.body();
                    cb.onSuccess(current);
                } else {
                    cb.onError("Error al crear entrenamiento");
                }
            }

            @Override
            public void onFailure(Call<Entrenamiento> call, Throwable t) {
                cb.onError(t.getMessage());
            }
        });
    }

    public void añadirSerie(Serie s, WorkoutCallback<SerieResponse> cb) {
        if (current != null) {
            s.setIdEntrenamiento(current.getIdEntrenamiento());
        }
        api.añadirSerie(s).enqueue(new Callback<SerieResponse>() {
            @Override
            public void onResponse(Call<SerieResponse> call, Response<SerieResponse> r) {
                if (r.isSuccessful() && r.body() != null) {
                    cb.onSuccess(r.body());
                } else {
                    cb.onError("Error al añadir serie");
                }
            }

            @Override
            public void onFailure(Call<SerieResponse> call, Throwable t) {
                cb.onError(t.getMessage());
            }
        });
    }

    public void finalizar() {
        current = null;
    }

    public Entrenamiento getCurrent() {
        return current;
    }

    public void obtenerSeries(int idEntrenamiento, WorkoutCallback<List<Serie>> cb) {
        api.obtenerSeries(idEntrenamiento).enqueue(new Callback<List<Serie>>() {
            @Override
            public void onResponse(Call<List<Serie>> call, Response<List<Serie>> r) {
                if (r.isSuccessful() && r.body() != null) cb.onSuccess(r.body());
                else cb.onError("Error al obtener series");
            }
            @Override
            public void onFailure(Call<List<Serie>> call, Throwable t) { cb.onError(t.getMessage()); }
        });
    }

    public interface WorkoutCallback<T> {
        void onSuccess(T result);
        void onError(String error);
    }
}