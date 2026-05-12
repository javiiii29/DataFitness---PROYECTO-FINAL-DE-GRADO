package com.example.myapplication.manager;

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

    public void obtenerEventos(CommunityCallback<List<Evento>> callback) {
        eventApi.obtenerEventos().enqueue(new Callback<List<Evento>>() {
            @Override
            public void onResponse(Call<List<Evento>> call, Response<List<Evento>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    callback.onSuccess(response.body());
                } else {
                    callback.onError("Error al obtener eventos");
                }
            }

            @Override
            public void onFailure(Call<List<Evento>> call, Throwable t) {
                callback.onError(t.getMessage());
            }
        });
    }

    public void crearEvento(Evento e, CommunityCallback<Evento> callback) {
        eventApi.crearEvento(e).enqueue(new Callback<Evento>() {
            @Override
            public void onResponse(Call<Evento> call, Response<Evento> response) {
                if (response.isSuccessful() && response.body() != null) {
                    callback.onSuccess(response.body());
                } else {
                    callback.onError("Error al crear el evento");
                }
            }

            @Override
            public void onFailure(Call<Evento> call, Throwable t) {
                callback.onError(t.getMessage());
            }
        });
    }

    public void apuntarseAEvento(int idEvento, long idUsuario, CommunityCallback<Void> callback) {
        Participacion p = new Participacion(idEvento, idUsuario);
        participacionApi.apuntarse(p).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.isSuccessful()) {
                    callback.onSuccess(null);
                } else {
                    callback.onError("Error al inscribirse");
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                callback.onError(t.getMessage());
            }
        });
    }

    public void verificarAsistencia(int idEvento, long idUsuario, CommunityCallback<Boolean> callback) {
        participacionApi.verificar(idEvento, idUsuario).enqueue(new Callback<AsistenciaResponse>() {
            @Override
            public void onResponse(Call<AsistenciaResponse> call, Response<AsistenciaResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    callback.onSuccess(response.body().isAsiste());
                } else {
                    callback.onError("Error al verificar");
                }
            }

            @Override
            public void onFailure(Call<AsistenciaResponse> call, Throwable t) {
                callback.onError(t.getMessage());
            }
        });
    }

    public void desapuntarse(int idEvento, long idUsuario, CommunityCallback<Void> callback) {
        participacionApi.desapuntarse(idEvento, idUsuario).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.isSuccessful()) {
                    callback.onSuccess(null);
                } else {
                    callback.onError("Error al desapuntarse");
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                callback.onError(t.getMessage());
            }
        });
    }

    public interface CommunityCallback<T> {
        void onSuccess(T result);
        void onError(String error);
    }
}