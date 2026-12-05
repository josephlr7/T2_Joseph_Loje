package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;
import pe.edu.cibertec.parabank.utils.DatosDePrueba;

import java.time.Duration;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.containsText;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaPrincipal.TITULO;

/**
 * Background compartido (P2 y P3): registra un cliente nuevo reutilizando la Task de la Pregunta 1
 * (RegistrarCliente) y recuerda el número de la cuenta principal.
 */
public class RegistrarseComoClienteNuevo implements Task {

    public static Performable enParaBank() {
        return instrumented(RegistrarseComoClienteNuevo.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                AbrirParaBank.enLaPaginaPrincipal(),
                IrAlRegistro.desdeLaPaginaPrincipal(),
                RegistrarCliente.conDatos(DatosDePrueba.clienteValido())
        );
        String usuario = actor.recall(ClavesMemoria.USUARIO);
        actor.attemptsTo(
                WaitUntil.the(TITULO, containsText("Welcome " + usuario)).forNoMoreThan(Duration.ofSeconds(15)),
                RecordarCuentaPrincipal.desdeElResumen()
        );
    }
}
