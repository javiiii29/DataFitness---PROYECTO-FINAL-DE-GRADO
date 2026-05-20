package com.example.myapplication;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

import com.example.myapplication.manager.CommunityManager;
import com.example.myapplication.models.AsistenciaResponse;
import com.example.myapplication.models.Evento;
import com.example.myapplication.network.EventoApi;
import com.example.myapplication.network.ParticipacionApi;

import org.junit.Before;
import org.junit.Test;
import org.mockito.ArgumentCaptor;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CommunityManagerTest {

    private EventoApi mockEventApi;
    private ParticipacionApi mockParticipacionApi;
    private CommunityManager communityManager;

    @Before
    public void setUp() {
        mockEventApi = mock(EventoApi.class);
        mockParticipacionApi = mock(ParticipacionApi.class);
        communityManager = new CommunityManager(mockEventApi, mockParticipacionApi);
    }

    @Test
    public void testObtenerEventos_Exito() {
        List<Evento> listaSimulada = new ArrayList<>();
        Evento evento = new Evento();
        evento.setNombre("Quedada Calistenia");
        listaSimulada.add(evento);

        Call<List<Evento>> mockCall = mock(Call.class);
        org.mockito.Mockito.when(mockEventApi.obtenerEventos()).thenReturn(mockCall);

        CommunityManager.CommunityCallback<List<Evento>> mockCallback = mock(CommunityManager.CommunityCallback.class);

        communityManager.obtenerEventos(mockCallback);

        ArgumentCaptor<Callback<List<Evento>>> captor = ArgumentCaptor.forClass(Callback.class);
        verify(mockCall).enqueue(captor.capture());

        Response<List<Evento>> responseExito = Response.success(listaSimulada);
        captor.getValue().onResponse(mockCall, responseExito);

        verify(mockCallback).onSuccess(listaSimulada);
    }

    @Test
    public void testVerificarAsistencia_Exito() {
        AsistenciaResponse mockResponseData = new AsistenciaResponse();
        mockResponseData.setAsiste(true);

        Call<AsistenciaResponse> mockCall = mock(Call.class);
        org.mockito.Mockito.when(mockParticipacionApi.verificar(1, 15)).thenReturn(mockCall);

        CommunityManager.CommunityCallback<Boolean> mockCallback = mock(CommunityManager.CommunityCallback.class);

        communityManager.verificarAsistencia(1, 15, mockCallback);

        ArgumentCaptor<Callback<AsistenciaResponse>> captor = ArgumentCaptor.forClass(Callback.class);
        verify(mockCall).enqueue(captor.capture());

        Response<AsistenciaResponse> responseExito = Response.success(mockResponseData);
        captor.getValue().onResponse(mockCall, responseExito);

        verify(mockCallback).onSuccess(true);
    }
}