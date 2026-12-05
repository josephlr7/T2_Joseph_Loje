package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;

import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagoServicios.TITULO_PAGO;

public class ElTituloDelPago {

    public static Question<String> enPantalla() {
        return Question.about("el título del pago")
                .answeredBy(actor -> TITULO_PAGO.resolveFor(actor).waitUntilVisible().getText().trim());
    }

    private ElTituloDelPago() {
    }
}
