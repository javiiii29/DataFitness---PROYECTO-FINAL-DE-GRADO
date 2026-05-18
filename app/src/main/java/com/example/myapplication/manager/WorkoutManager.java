package com.example.myapplication.manager;

import androidx.annotation.NonNull;

import com.example.myapplication.models.Entrenamiento;
import com.example.myapplication.models.Serie;
import com.example.myapplication.models.SerieResponse;
import com.example.myapplication.models.VerificarHoyResponse;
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
        api.obtenerEntrenamientos(idUsuario).enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<List<Entrenamiento>> call, @NonNull Response<List<Entrenamiento>> r) {
                if (r.isSuccessful() && r.body() != null) {
                    cb.onSuccess(r.body());
                } else {
                    cb.onError("Error al obtener entrenamientos");
                }
            }

            @Override
            public void onFailure(@NonNull Call<List<Entrenamiento>> call, @NonNull Throwable t) {
                cb.onError(t.getMessage());
            }
        });
    }

    public void crearEntrenamiento(Entrenamiento e, WorkoutCallback<Entrenamiento> cb) {
        api.crearEntrenamiento(e).enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<Entrenamiento> call, @NonNull Response<Entrenamiento> r) {
                if (r.isSuccessful() && r.body() != null) {
                    current = r.body();
                    cb.onSuccess(current);
                } else {
                    cb.onError("Error al crear entrenamiento");
                }
            }

            @Override
            public void onFailure(@NonNull Call<Entrenamiento> call, @NonNull Throwable t) {
                cb.onError(t.getMessage());
            }
        });
    }

    public void obtenerEjerciciosUnicos(long idUsuario, WorkoutCallback<List<Serie>> cb) {
        api.obtenerEjerciciosUnicos(idUsuario).enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<List<Serie>> call, @NonNull Response<List<Serie>> r) {
                if (r.isSuccessful() && r.body() != null) {
                    cb.onSuccess(r.body());
                } else {
                    cb.onError("No se encontró historial de ejercicios");
                }
            }

            @Override
            public void onFailure(@NonNull Call<List<Serie>> call, @NonNull Throwable t) {
                cb.onError(t.getMessage());
            }
        });
    }

    public void añadirSerie(Serie s, WorkoutCallback<SerieResponse> cb) {
        if (current != null) {
            s.setIdEntrenamiento(current.getIdEntrenamiento());
        }
        api.añadirSerie(s).enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<SerieResponse> call, @NonNull Response<SerieResponse> r) {
                if (r.isSuccessful() && r.body() != null) {
                    cb.onSuccess(r.body());
                } else {
                    cb.onError("Error al añadir serie");
                }
            }

            @Override
            public void onFailure(@NonNull Call<SerieResponse> call, @NonNull Throwable t) {
                cb.onError(t.getMessage());
            }
        });
    }

    public void finalizarEntrenamiento(Entrenamiento e, WorkoutCallback<Void> cb) {
        api.finalizarEntrenamiento(e).enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<Void> call, @NonNull Response<Void> r) {
                if (r.isSuccessful()) {
                    current = null;
                    cb.onSuccess(null);
                } else {
                    cb.onError("Error al finalizar entrenamiento");
                }
            }

            @Override
            public void onFailure(@NonNull Call<Void> call, @NonNull Throwable t) {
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
        api.obtenerSeries(idEntrenamiento).enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<List<Serie>> call, @NonNull Response<List<Serie>> r) {
                if (r.isSuccessful() && r.body() != null) cb.onSuccess(r.body());
                else cb.onError("Error al obtener series");
            }

            @Override
            public void onFailure(@NonNull Call<List<Serie>> call, @NonNull Throwable t) {
                cb.onError(t.getMessage());
            }
        });
    }

    public void verificarHoy(long idUsuario, String fecha, WorkoutCallback<Boolean> cb) {
        api.verificarHoy(idUsuario, fecha).enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<VerificarHoyResponse> call, @NonNull Response<VerificarHoyResponse> r) {
                if (r.isSuccessful() && r.body() != null) {
                    cb.onSuccess(r.body().isEntrenado());
                } else {
                    cb.onError("Error al verificar entrenamiento de hoy");
                }
            }

            @Override
            public void onFailure(@NonNull Call<VerificarHoyResponse> call, @NonNull Throwable t) {
                cb.onError(t.getMessage());
            }
        });
    }

    public void eliminarEntrenamiento(int idEntrenamiento, WorkoutCallback<Void> cb) {
        api.eliminarEntrenamiento(idEntrenamiento).enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<Void> call, @NonNull Response<Void> r) {
                if (r.isSuccessful()) {
                    cb.onSuccess(null);
                } else {
                    cb.onError("Error al eliminar entrenamiento");
                }
            }

            @Override
            public void onFailure(@NonNull Call<Void> call, @NonNull Throwable t) {
                cb.onError(t.getMessage());
            }
        });
    }

    public void eliminarSerie(int idSerie, WorkoutCallback<Void> cb) {
        api.eliminarSerie(idSerie).enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<Void> call, @NonNull Response<Void> r) {
                if (r.isSuccessful()) {
                    cb.onSuccess(null);
                } else {
                    cb.onError("Error al eliminar serie");
                }
            }

            @Override
            public void onFailure(@NonNull Call<Void> call, @NonNull Throwable t) {
                cb.onError(t.getMessage());
            }
        });
    }

    public interface WorkoutCallback<T> {
        void onSuccess(T result);

        void onError(String error);
    }
}