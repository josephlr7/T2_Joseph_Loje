package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.screenplay.Question;

import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagoServicios.MENSAJE_ERROR;

public class ElMensajeDeErrorDelPago {

    /** Texto del error visible que coincide con el mensaje buscado ("" si no hay ninguno visible). */
    public static Question<String> visible(String mensaje) {
        return Question.about("el mensaje de error del pago")
                .answeredBy(actor -> MENSAJE_ERROR.of(mensaje).resolveAllFor(actor).stream()
                        .filter(WebElementFacade::isCurrentlyVisible)
                        .map(elemento -> elemento.getText().trim())
                        .findFirst()
                        .orElse(""));
    }

    private ElMensajeDeErrorDelPago() {
    }
}
