package com.banitsmo.tasks;

import com.banitsmo.interactions.IniciarElNavegador;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;

public class Ingresar {
    public static Performable enBanistmo() {
        return Task.where("{0} inicia el navegador",
                IniciarElNavegador.yNavegarALaPaginaBanitsmo()
        );
    }
}
