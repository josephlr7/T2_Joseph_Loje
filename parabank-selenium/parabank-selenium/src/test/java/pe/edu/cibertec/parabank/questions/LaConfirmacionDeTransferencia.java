package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;

import static pe.edu.cibertec.parabank.userinterfaces.PaginaTransferencia.MENSAJE_CONFIRMACION;

public class LaConfirmacionDeTransferencia {

    public static Question<String> enPantalla() {
        return Question.about("la confirmación de la transferencia")
                .answeredBy(actor -> MENSAJE_CONFIRMACION.resolveFor(actor).waitUntilVisible().getText().trim());
    }

    private LaConfirmacionDeTransferencia() {
    }
}
