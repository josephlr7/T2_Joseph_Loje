package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaResumenCuentas.PRIMERA_CUENTA;

public class RecordarCuentaPrincipal implements Task {

    public static Performable desdeElResumen() {
        return instrumented(RecordarCuentaPrincipal.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(IrAlResumenDeCuentas.desdeElMenu());
        String cuentaPrincipal = PRIMERA_CUENTA.resolveFor(actor).getText().trim();
        actor.remember(ClavesMemoria.CUENTA_PRINCIPAL, cuentaPrincipal);
    }
}
