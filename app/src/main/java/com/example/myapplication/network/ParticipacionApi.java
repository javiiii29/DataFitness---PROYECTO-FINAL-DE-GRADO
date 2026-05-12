package com.example.myapplication.network;

import com.example.myapplication.models.Participacion;
import com.example.myapplication.models.AsistenciaResponse;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface ParticipacionApi {
    @POST("api.php?accion=apuntarse_evento")
    Call<Void> apuntarse(@Body Participacion participacion);

    @GET("api.php?accion=verificar_asistencia")
    Call<AsistenciaResponse> verificar(@Query("id_evento") int idEvento, @Query("id_usuario") long idUsuario);

    @DELETE("api.php?accion=desapuntarse_evento")
    Call<Void> desapuntarse(@Query("id_evento") int idEvento, @Query("id_usuario") long idUsuario);
}