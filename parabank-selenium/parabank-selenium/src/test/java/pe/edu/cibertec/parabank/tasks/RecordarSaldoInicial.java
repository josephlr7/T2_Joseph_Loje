package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;
import pe.edu.cibertec.parabank.utils.Moneda;

import java.math.BigDecimal;
import java.time.Duration;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaResumenCuentas.SALDO_DE_CUENTA;

public class RecordarSaldoInicial implements Task {

    public static Performable deLaNuevaCuenta() {
        return instrumented(RecordarSaldoInicial.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        String nuevaCuenta = actor.recall(ClavesMemoria.NUEVA_CUENTA);
        actor.attemptsTo(
                IrAlResumenDeCuentas.desdeElMenu(),
                WaitUntil.the(SALDO_DE_CUENTA.of(nuevaCuenta), isVisible()).forNoMoreThan(Duration.ofSeconds(15))
        );
        String saldoTexto = SALDO_DE_CUENTA.of(nuevaCuenta).resolveFor(actor).getText().trim();
        BigDecimal saldoInicial = Moneda.aBigDecimal(saldoTexto);
        actor.remember(ClavesMemoria.SALDO_INICIAL, saldoInicial);
    }
}
