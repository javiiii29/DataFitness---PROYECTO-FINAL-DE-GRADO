package com.example.myapplication.manager;

import androidx.annotation.NonNull;

import com.example.myapplication.models.AsistenciaResponse;
import com.example.myapplication.models.Evento;
import com.example.myapplication.models.Participacion;
import com.example.myapplication.network.EventoApi;
import com.example.myapplication.network.ParticipacionApi;
import com.example.myapplication.network.RetrofitClient;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CommunityManager {
    private final EventoApi eventApi;
    private final ParticipacionApi participacionApi;

    public CommunityManager() {
        this.eventApi = RetrofitClient.getInstance().create(EventoApi.class);
        this.participacionApi = RetrofitClient.getInstance().create(ParticipacionApi.class);
    }
    public CommunityManager(EventoApi eventApi, ParticipacionApi participacionApi) {
        this.eventApi = eventApi;
        this.participacionApi = participacionApi;
    }

    public void obtenerEventos(CommunityCallback<List<Evento>> callback) {
        eventApi.obtenerEventos().enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<List<Evento>> call, @NonNull Response<List<Evento>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    callback.onSuccess(response.body());
                } else {
                    callback.onError("Error al obtener eventos");
                }
            }

            @Override
            public void onFailure(@NonNull Call<List<Evento>> call, @NonNull Throwable t) {
                callback.onError(t.getMessage());
            }
        });
    }

    public void crearEvento(Evento e, CommunityCallback<Evento> callback) {
        eventApi.crearEvento(e).enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<Evento> call, @NonNull Response<Evento> response) {
                if (response.isSuccessful() && response.body() != null) {
                    callback.onSuccess(response.body());
                } else {
                    callback.onError("Error al crear el evento");
                }
            }

            @Override
            public void onFailure(@NonNull Call<Evento> call, @NonNull Throwable t) {
                callback.onError(t.getMessage());
            }
        });
    }

    public void apuntarseAEvento(int idEvento, long idUsuario, CommunityCallback<Void> callback) {
        Participacion p = new Participacion(idEvento, idUsuario);
        participacionApi.apuntarse(p).enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<Void> call, @NonNull Response<Void> response) {
                if (response.isSuccessful()) {
                    callback.onSuccess(null);
                } else {
                    callback.onError("Error al inscribirse");
                }
            }

            @Override
            public void onFailure(@NonNull Call<Void> call, @NonNull Throwable t) {
                callback.onError(t.getMessage());
            }
        });
    }

    public void verificarAsistencia(int idEvento, long idUsuario, CommunityCallback<Boolean> callback) {
        participacionApi.verificar(idEvento, idUsuario).enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<AsistenciaResponse> call, @NonNull Response<AsistenciaResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    callback.onSuccess(response.body().isAsiste());
                } else {
                    callback.onError("Error al verificar");
                }
            }

            @Override
            public void onFailure(@NonNull Call<AsistenciaResponse> call, @NonNull Throwable t) {
                callback.onError(t.getMessage());
            }
        });
    }


    public interface CommunityCallback<T> {
        void onSuccess(T result);
        void onError(String error);
    }
}