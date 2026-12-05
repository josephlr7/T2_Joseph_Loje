package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;

import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagoServicios.MENSAJE_PAGO;

public class ElMensajeDelPago {

    public static Question<String> enPantalla() {
        return Question.about("el mensaje de confirmación del pago")
                .answeredBy(actor -> MENSAJE_PAGO.resolveFor(actor).waitUntilVisible().getText().trim());
    }

    private ElMensajeDelPago() {
    }
}
