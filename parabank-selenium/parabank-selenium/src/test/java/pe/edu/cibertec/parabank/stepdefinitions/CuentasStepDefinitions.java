package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.ensure.Ensure;
import pe.edu.cibertec.parabank.questions.ElMensajeDeResultado;
import pe.edu.cibertec.parabank.questions.ElSaldoDeLaCuenta;
import pe.edu.cibertec.parabank.questions.LaConfirmacionDeTransferencia;
import pe.edu.cibertec.parabank.tasks.AbrirNuevaCuenta;
import pe.edu.cibertec.parabank.tasks.IrAlResumenDeCuentas;
import pe.edu.cibertec.parabank.tasks.RecordarSaldoInicial;
import pe.edu.cibertec.parabank.tasks.TransferirFondos;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;
import pe.edu.cibertec.parabank.utils.Moneda;

import java.math.BigDecimal;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class CuentasStepDefinitions {

    @When("abre una nueva cuenta de tipo {string}")
    public void abreUnaNuevaCuentaDeTipo(String tipoCuenta) {
        theActorInTheSpotlight().attemptsTo(AbrirNuevaCuenta.deTipo(tipoCuenta));
    }

    @Then("debería ver el mensaje {string}")
    public void deberiaVerElMensaje(String mensaje) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElMensajeDeResultado.enPantalla()).isEqualTo(mensaje)
        );
    }

    @When("transfiere {string} dólares de su cuenta principal a la nueva cuenta")
    public void transfiereDolares(String monto) {
        // Se guarda el saldo de la nueva cuenta ANTES de transferir (varía en cada ejecución)
        theActorInTheSpotlight().attemptsTo(
                RecordarSaldoInicial.deLaNuevaCuenta(),
                TransferirFondos.desdeCuentaPrincipalANuevaCuenta(monto)
        );
    }

    @Then("debería ver que se transfirieron {string} de su cuenta principal a la nueva cuenta")
    public void deberiaVerQueSeTransfirieron(String monto) {
        String origen = theActorInTheSpotlight().recall(ClavesMemoria.CUENTA_PRINCIPAL);
        String destino = theActorInTheSpotlight().recall(ClavesMemoria.NUEVA_CUENTA);
        String esperado = monto + " has been transferred from account #" + origen + " to account #" + destino + ".";

        theActorInTheSpotlight().attemptsTo(
                Ensure.that(LaConfirmacionDeTransferencia.enPantalla()).isEqualTo(esperado)
        );
    }

    @Then("el saldo de la nueva cuenta en el resumen de cuentas debería aumentar en {string}")
    public void elSaldoDeberiaAumentarEn(String monto) {
        String nuevaCuenta = theActorInTheSpotlight().recall(ClavesMemoria.NUEVA_CUENTA);
        BigDecimal saldoInicial = theActorInTheSpotlight().recall(ClavesMemoria.SALDO_INICIAL);
        String saldoEsperado = saldoInicial.add(Moneda.aBigDecimal(monto)).toPlainString();

        theActorInTheSpotlight().attemptsTo(
                IrAlResumenDeCuentas.desdeElMenu(),
                Ensure.that(ElSaldoDeLaCuenta.numero(nuevaCuenta)).isEqualTo(saldoEsperado)
        );
    }
}
