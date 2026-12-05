package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.models.Beneficiario;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import java.time.Duration;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isPresent;
import static pe.edu.cibertec.parabank.userinterfaces.MenuServicios.ENLACE_BILL_PAY;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagoServicios.*;

public class PagarServicio implements Task {

    private final Beneficiario beneficiario;
    private final String monto;

    public PagarServicio(Beneficiario beneficiario, String monto) {
        this.beneficiario = beneficiario;
        this.monto = monto;
    }

    public static Performable aBeneficiario(Beneficiario beneficiario, String monto) {
        return instrumented(PagarServicio.class, beneficiario, monto);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        String cuentaPrincipal = actor.recall(ClavesMemoria.CUENTA_PRINCIPAL);

        actor.attemptsTo(
                Click.on(ENLACE_BILL_PAY),
                WaitUntil.the(OPCION_CUENTA_ORIGEN.of(cuentaPrincipal), isPresent()).forNoMoreThan(Duration.ofSeconds(15)),
                Enter.theValue(beneficiario.nombre()).into(CAMPO_BENEFICIARIO),
                Enter.theValue(beneficiario.direccion()).into(CAMPO_DIRECCION),
                Enter.theValue(beneficiario.ciudad()).into(CAMPO_CIUDAD),
                Enter.theValue(beneficiario.estado()).into(CAMPO_ESTADO),
                Enter.theValue(beneficiario.codigoPostal()).into(CAMPO_CODIGO_POSTAL),
                Enter.theValue(beneficiario.telefono()).into(CAMPO_TELEFONO),
                Enter.theValue(beneficiario.cuenta()).into(CAMPO_CUENTA),
                Enter.theValue(beneficiario.verificarCuenta()).into(CAMPO_VERIFICAR_CUENTA),
                Enter.theValue(monto).into(CAMPO_MONTO),
                SelectFromOptions.byVisibleText(cuentaPrincipal).from(SELECT_CUENTA_ORIGEN),
                Click.on(BOTON_ENVIAR_PAGO)
        );
    }
}
