package com.example.myapplication.network;

import com.example.myapplication.models.Usuario;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface UserApi {
    @GET("api.php?accion=login")
    Call<Usuario> login(@Query("email") String email, @Query("password") String password);

    @POST("api.php?accion=registro")
    Call<Usuario> registrar(@Body Usuario usuario);
}