package com.banitsmo.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

import static com.banitsmo.userinterface.InicioBanistmoPage.BTN_ACEPTAR_PRIVACIDAD;
import static com.banitsmo.userinterface.InicioBanistmoPage.BTN_ACERCA_DE_NOSOTROS;

public class IngresarAcercaNosotros {

    public static Performable enBanistmo() {
        return Task.where("{0} acepta privacidad y navega a Acerca de Nosotros",
                Click.on(BTN_ACEPTAR_PRIVACIDAD),
                Click.on(BTN_ACERCA_DE_NOSOTROS)
        );
    }
}