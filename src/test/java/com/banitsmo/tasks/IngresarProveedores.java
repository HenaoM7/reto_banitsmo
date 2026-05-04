package com.banitsmo.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

import static com.banitsmo.userinterface.InformacionCoorporativaPage.BTN_PROVEEDORES;

public class IngresarProveedores {

    public static Performable yDescargarDocumento() {
        return Task.where("{0} selecciona Proveedores y descarga el documento de políticas",
                Click.on(BTN_PROVEEDORES)
                //Click.on(BTN_DESCARGAR_DOCUMENTO)
        );
    }
}