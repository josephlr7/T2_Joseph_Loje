package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import java.time.Duration;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isPresent;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.parabank.userinterfaces.MenuServicios.ENLACE_OPEN_NEW_ACCOUNT;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaAperturaCuenta.*;

public class AbrirNuevaCuenta implements Task {

    private final String tipoCuenta;

    public AbrirNuevaCuenta(String tipoCuenta) {
        this.tipoCuenta = tipoCuenta;
    }

    public static Performable deTipo(String tipoCuenta) {
        return instrumented(AbrirNuevaCuenta.class, tipoCuenta);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        String cuentaPrincipal = actor.recall(ClavesMemoria.CUENTA_PRINCIPAL);

        actor.attemptsTo(
                Click.on(ENLACE_OPEN_NEW_ACCOUNT),
                WaitUntil.the(OPCION_CUENTA_ORIGEN.of(cuentaPrincipal), isPresent()).forNoMoreThan(Duration.ofSeconds(15)),
                SelectFromOptions.byVisibleText(tipoCuenta).from(SELECT_TIPO_CUENTA),
                SelectFromOptions.byVisibleText(cuentaPrincipal).from(SELECT_CUENTA_ORIGEN),
                Click.on(BOTON_ABRIR_CUENTA),
                WaitUntil.the(TITULO_RESULTADO, isVisible()).forNoMoreThan(Duration.ofSeconds(15)),
                WaitUntil.the(NUEVA_CUENTA_ID, isVisible()).forNoMoreThan(Duration.ofSeconds(15))
        );

        String nuevaCuenta = NUEVA_CUENTA_ID.resolveFor(actor).getText().trim();
        actor.remember(ClavesMemoria.NUEVA_CUENTA, nuevaCuenta);
    }
}
