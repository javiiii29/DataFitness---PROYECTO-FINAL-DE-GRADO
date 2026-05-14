package com.example.myapplication;

import static org.junit.Assert.assertTrue;
import okhttp3.mockwebserver.MockResponse;
import okhttp3.mockwebserver.MockWebServer;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import com.example.myapplication.manager.WorkoutManager;
import java.io.IOException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

public class WorkoutManagerTest {

    private MockWebServer server;
    private WorkoutManager workoutManager;

    @Before
    public void setUp() throws IOException {
        server = new MockWebServer();
        server.start();

        workoutManager = new WorkoutManager();
    }

    @After
    public void tearDown() throws IOException {
        server.shutdown();
    }

    @Test
    public void testVerificarHoy_DevuelveTrue() throws InterruptedException {
        String jsonFalso = "{\"entrenado\": true}";
        server.enqueue(new MockResponse()
                .setResponseCode(200)
                .setBody(jsonFalso));

        CountDownLatch latch = new CountDownLatch(1);
        final boolean[] resultadoReal = new boolean[1];

        workoutManager.verificarHoy(15, "13/05/2026", new WorkoutManager.WorkoutCallback<Boolean>() {
            @Override
            public void onSuccess(Boolean entrenado) {
                resultadoReal[0] = entrenado;
                latch.countDown();
            }

            @Override
            public void onError(String error) {
                latch.countDown();
            }
        });

        latch.await(5, TimeUnit.SECONDS);

        assertTrue("El círculo debería estar en verde (true)", resultadoReal[0]);
    }
}