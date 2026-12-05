package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.en.Given;
import net.serenitybdd.screenplay.Actor;
import pe.edu.cibertec.parabank.tasks.RegistrarseComoClienteNuevo;

/** Pasos compartidos por cuentas.feature y pagos.feature (Background). */
public class ComunStepDefinitions {

    @Given("que {actor} es un cliente registrado en ParaBank")
    public void esUnClienteRegistrado(Actor actor) {
        actor.wasAbleTo(RegistrarseComoClienteNuevo.enParaBank());
    }
}
