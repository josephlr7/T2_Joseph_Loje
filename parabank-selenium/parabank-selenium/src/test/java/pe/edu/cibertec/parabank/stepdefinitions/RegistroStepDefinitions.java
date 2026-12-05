package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.models.Cliente;
import pe.edu.cibertec.parabank.questions.ElMensajeDeBienvenida;
import pe.edu.cibertec.parabank.questions.ElMensajeDeErrorRegistro;
import pe.edu.cibertec.parabank.questions.ElTitulo;
import pe.edu.cibertec.parabank.tasks.AbrirParaBank;
import pe.edu.cibertec.parabank.tasks.IrAlRegistro;
import pe.edu.cibertec.parabank.tasks.RegistrarCliente;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import java.time.Duration;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.containsText;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaPrincipal.TITULO;

public class RegistroStepDefinitions {

    @Dado("que el usuario está en la página de registro de ParaBank")
    public void queElUsuarioEstaEnLaPaginaDeRegistro() {
        OnStage.theActorCalled("Usuario").wasAbleTo(
                AbrirParaBank.enLaPaginaPrincipal(),
                IrAlRegistro.desdeLaPaginaPrincipal()
        );
    }

    @Cuando("registra un nuevo cliente con los siguientes datos:")
    public void registraUnNuevoCliente(Cliente cliente) {
        theActorInTheSpotlight().attemptsTo(
                RegistrarCliente.conDatos(cliente)
        );
    }

    @Entonces("debería ver el título de bienvenida para el usuario registrado")
    public void deberiaVerElTituloDeBienvenidaParaElUsuarioRegistrado() {
        String usuario = theActorInTheSpotlight().recall(ClavesMemoria.USUARIO);
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(TITULO, containsText("Welcome " + usuario)).forNoMoreThan(Duration.ofSeconds(15)),
                Ensure.that(ElTitulo.deLaPagina()).isEqualTo("Welcome " + usuario)
        );
    }

    @Entonces("debería ver el mensaje de bienvenida {string}")
    public void deberiaVerElMensajeDeBienvenida(String mensajeEsperado) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElMensajeDeBienvenida.delRegistro()).isEqualTo(mensajeEsperado)
        );
    }

    @Entonces("debería ver el mensaje de error {string}")
    public void deberiaVerElMensajeDeError(String mensajeError) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElMensajeDeErrorRegistro.enPantalla()).isEqualTo(mensajeError)
        );
    }
}
