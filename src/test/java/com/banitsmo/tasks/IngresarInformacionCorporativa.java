package com.banitsmo.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

import static com.banitsmo.userinterface.AcercaNosotrosPage.BTN_INFORMACION_CORPORATIVA;

    public class IngresarInformacionCorporativa {
    public static Performable enBanistmo() {
        return Task.where("{0} selecciona Información Corporativa del submenú",
                Click.on(BTN_INFORMACION_CORPORATIVA)
        );
    }
}
