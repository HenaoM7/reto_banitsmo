package com.banitsmo.userinterface;

import net.serenitybdd.screenplay.targets.Target;

public class AcercaNosotrosPage {

    public static final Target BTN_INFORMACION_CORPORATIVA = Target.the("Boton opciones usuario")
            .locatedBy("//button[contains(text(), 'Información Corporativa')]");
}
