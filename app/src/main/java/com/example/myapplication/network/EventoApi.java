package com.example.myapplication.network;

import com.example.myapplication.models.Evento;
import java.util.List;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

public interface EventoApi {
    @GET("api.php?accion=eventos")
    Call<List<Evento>> obtenerEventos();

    @POST("api.php?accion=crear_evento")
    Call<Evento> crearEvento(@Body Evento evento);
}