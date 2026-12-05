package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import java.time.Duration;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isPresent;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.parabank.userinterfaces.MenuServicios.ENLACE_TRANSFER_FUNDS;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaTransferencia.*;

public class TransferirFondos implements Task {

    private final String monto;

    public TransferirFondos(String monto) {
        this.monto = monto;
    }

    public static Performable desdeCuentaPrincipalANuevaCuenta(String monto) {
        return instrumented(TransferirFondos.class, monto);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        String cuentaPrincipal = actor.recall(ClavesMemoria.CUENTA_PRINCIPAL);
        String nuevaCuenta = actor.recall(ClavesMemoria.NUEVA_CUENTA);

        actor.attemptsTo(
                Click.on(ENLACE_TRANSFER_FUNDS),
                WaitUntil.the(OPCION_CUENTA_ORIGEN.of(cuentaPrincipal), isPresent()).forNoMoreThan(Duration.ofSeconds(15)),
                WaitUntil.the(OPCION_CUENTA_DESTINO.of(nuevaCuenta), isPresent()).forNoMoreThan(Duration.ofSeconds(15)),
                Enter.theValue(monto).into(CAMPO_MONTO),
                SelectFromOptions.byVisibleText(cuentaPrincipal).from(SELECT_CUENTA_ORIGEN),
                SelectFromOptions.byVisibleText(nuevaCuenta).from(SELECT_CUENTA_DESTINO),
                Click.on(BOTON_TRANSFERIR),
                WaitUntil.the(TITULO_RESULTADO, isVisible()).forNoMoreThan(Duration.ofSeconds(15))
        );
    }
}
