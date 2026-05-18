package com.example.myapplication.network;

import com.example.myapplication.models.Entrenamiento;
import com.example.myapplication.models.Serie;
import com.example.myapplication.models.SerieResponse;
import com.example.myapplication.models.VerificarHoyResponse;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface WorkoutApi {
    @GET("api.php?accion=obtener_entrenamientos")
    Call<List<Entrenamiento>> obtenerEntrenamientos(@Query("id_usuario") long idUsuario);

    @POST("api.php?accion=crear_entrenamiento")
    Call<Entrenamiento> crearEntrenamiento(@Body Entrenamiento entrenamiento);

    @GET("api.php?accion=obtener_series")
    Call<List<Serie>> obtenerSeries(@Query("id_entrenamiento") int idEntrenamiento);

    @POST("api.php?accion=añadir_serie")
    Call<SerieResponse> añadirSerie(@Body Serie serie);

    @GET("api.php?accion=obtener_ejercicios_unicos")
    Call<List<Serie>> obtenerEjerciciosUnicos(@Query("id_usuario") long idUsuario);

    @POST("api.php?accion=finalizar_entrenamiento")
    Call<Void> finalizarEntrenamiento(@Body Entrenamiento entrenamiento);

    @GET("api.php?accion=verificar_hoy")
    Call<VerificarHoyResponse> verificarHoy(
            @Query("id_usuario") long idUsuario,
            @Query("fecha") String fecha
    );

    @DELETE("api.php?accion=eliminar_entrenamiento")
    Call<Void> eliminarEntrenamiento(@Query("id_entrenamiento") int idEntrenamiento);

    @DELETE("api.php?accion=eliminar_serie")
    Call<Void> eliminarSerie(@Query("id_serie") int idSerie);
}