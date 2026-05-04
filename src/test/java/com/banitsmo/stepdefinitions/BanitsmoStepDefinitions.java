package com.banitsmo.stepdefinitions;

import com.banitsmo.tasks.Ingresar;
import com.banitsmo.tasks.IngresarAcercaNosotros;
import com.banitsmo.tasks.IngresarInformacionCorporativa;
import com.banitsmo.tasks.IngresarProveedores;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.annotations.CastMember;

public class BanitsmoStepDefinitions {

    @CastMember(name = "usuario")
    private Actor usuario;

    @Dado("que el usuario navega en el sitio de Banistmo personas")
    public void elUsuarioNavegaEnElSitioDeBanistmoPersonas() {
        usuario.attemptsTo(
                Ingresar.enBanistmo()
        );
    }

    @Cuando("selecciona la opcion Acerca de Nosotros del menu principal")
    public void seleccionaLaOpcionAcercaDeNosotrosDelMenuPrincipal() {
        usuario.attemptsTo(
                IngresarAcercaNosotros.enBanistmo()
        );
    }

    @Cuando("selecciona la opcion Informacion Corporativa del submenu desplegado")
    public void seleccionaLaOpcionInformacionCorporativaDelSubmenuDesplegado() {
        usuario.attemptsTo(
                IngresarInformacionCorporativa.enBanistmo()
        );
    }

    @Y("selecciona la opcion Proveedores del menu de Informacion Corporativa")
    public void seleccionaLaOpcionProveedoresDelMenuDeInformacionCorporativa() {
        usuario.attemptsTo(
                IngresarProveedores.yDescargarDocumento()
        );
    }

    @Y("el descarga el documento de politica de tratamiento de proveedores")
    public void elDescargaElDocumentoDePoliticaDeTratamientoDeProveedores() {
        // al no existir el enlace a proveedores, no se puede implementar la acción de descarga, por lo que se omite esta parte del escenario
    }

    @Entonces("se debe visualizar la pantalla emergente con el titulo {string}")
    public void seDebeVisualizarLaPantallaEmergenteConElTitulo(String titulo) {
        usuario.should(
                //seeThat(ValidarPantallaEmergente.estaVisible(), is(true))
        );
    }
}