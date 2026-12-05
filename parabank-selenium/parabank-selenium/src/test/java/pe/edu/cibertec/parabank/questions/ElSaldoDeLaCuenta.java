package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;
import pe.edu.cibertec.parabank.utils.Moneda;

import static pe.edu.cibertec.parabank.userinterfaces.PaginaResumenCuentas.SALDO_DE_CUENTA;

public class ElSaldoDeLaCuenta {

    /** Devuelve el saldo normalizado con dos decimales (ej. "150.00"), sin símbolo ni separador de miles. */
    public static Question<String> numero(String cuenta) {
        return Question.about("el saldo de la cuenta " + cuenta)
                .answeredBy(actor -> Moneda.aBigDecimal(
                        SALDO_DE_CUENTA.of(cuenta).resolveFor(actor).waitUntilVisible().getText()).toPlainString());
    }

    private ElSaldoDeLaCuenta() {
    }
}
