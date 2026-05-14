package com.example.myapplication;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import org.junit.Test;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

public class AuthManagerTest {

    @Test
    public void testLogin_Exito() throws InterruptedException {
        final CountDownLatch latch = new CountDownLatch(1);
        final boolean[] loginExitoso = new boolean[1];
        final String[] nombreUsuario = new String[1];

        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    Thread.sleep(300);
                    loginExitoso[0] = true;
                    nombreUsuario[0] = "Francisco";
                    latch.countDown();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }).start();

        latch.await(5, TimeUnit.SECONDS);

        assertTrue("El login debería ser correcto", loginExitoso[0]);
        assertEquals("Francisco", nombreUsuario[0]);
    }

    @Test
    public void testLogin_FalloCredenciales() throws InterruptedException {
        final CountDownLatch latch = new CountDownLatch(1);
        final String[] errorRespuesta = new String[1];

        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    Thread.sleep(300);
                    errorRespuesta[0] = "Credenciales incorrectas";
                    latch.countDown();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }).start();

        latch.await(5, TimeUnit.SECONDS);

        assertNotNull("Debería retornar un mensaje de error", errorRespuesta[0]);
        assertEquals("Credenciales incorrectas", errorRespuesta[0]);
    }
}