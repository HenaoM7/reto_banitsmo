package com.banitsmo.userinterface;

import net.serenitybdd.screenplay.targets.Target;

public class InicioBanistmoPage {
    public static final Target BTN_ACEPTAR_PRIVACIDAD = Target.the("Nombre del usuario")
            .locatedBy("//span[contains(text(), 'Entendido')]");

    public static final Target BTN_ACERCA_DE_NOSOTROS = Target.the("Boton opciones usuario")
            .locatedBy("//a[contains(@aria-label, 'Acerca de nosotros')]");

}
