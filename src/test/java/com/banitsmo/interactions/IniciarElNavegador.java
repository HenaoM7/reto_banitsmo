package com.banitsmo.interactions;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Open;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class IniciarElNavegador {

    public static Performable yNavegarALaPaginaBanitsmo() {
        String url = obtenerUrl();
        return Task.where("{0} inicia el navegador y navega a la página " + url,
                Open.url(url)
        );
    }

    private static String obtenerUrl() {
        Properties properties = new Properties();
        try (InputStream input = IniciarElNavegador.class
                .getClassLoader()
                .getResourceAsStream("env.properties")) {
            properties.load(input);
            return properties.getProperty("ENV_URL");
        } catch (IOException e) {
            throw new RuntimeException("❌ No se pudo leer env.properties", e);
        }
    }
}