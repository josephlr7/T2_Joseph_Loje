package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.models.Beneficiario;
import pe.edu.cibertec.parabank.questions.ElMensajeDeErrorDelPago;
import pe.edu.cibertec.parabank.questions.ElMensajeDelPago;
import pe.edu.cibertec.parabank.questions.ElTituloDelPago;
import pe.edu.cibertec.parabank.tasks.PagarServicio;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;
import pe.edu.cibertec.parabank.utils.Moneda;

import java.time.Duration;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagoServicios.MENSAJE_ERROR;

public class PagosStepDefinitions {

    @When("paga el monto de {string} al siguiente beneficiario desde su cuenta principal:")
    public void pagaAlBeneficiario(String monto, Beneficiario beneficiario) {
        theActorInTheSpotlight().attemptsTo(PagarServicio.aBeneficiario(beneficiario, monto));
    }

    @Then("debería ver el título del pago {string}")
    public void deberiaVerElTituloDelPago(String titulo) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElTituloDelPago.enPantalla()).isEqualTo(titulo)
        );
    }

    @Then("debería ver la confirmación del pago a {string} por {string} desde su cuenta principal")
    public void deberiaVerLaConfirmacionDelPago(String beneficiario, String monto) {
        String cuentaPrincipal = theActorInTheSpotlight().recall(ClavesMemoria.CUENTA_PRINCIPAL);
        // El monto se muestra con dos decimales: 45 -> $45.00
        String esperado = "Bill Payment to " + beneficiario + " in the amount of $"
                + Moneda.aBigDecimal(monto).toPlainString()
                + " from account " + cuentaPrincipal + " was successful.";

        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElMensajeDelPago.enPantalla()).isEqualTo(esperado)
        );
    }

    @Then("debería ver el mensaje de error del pago {string}")
    public void deberiaVerElMensajeDeErrorDelPago(String mensaje) {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(MENSAJE_ERROR.of(mensaje), isVisible()).forNoMoreThan(Duration.ofSeconds(15)),
                Ensure.that(ElMensajeDeErrorDelPago.visible(mensaje)).isEqualTo(mensaje)
        );
    }
}
