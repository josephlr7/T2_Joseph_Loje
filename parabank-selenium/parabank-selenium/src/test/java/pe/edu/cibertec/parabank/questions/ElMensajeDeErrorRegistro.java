package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;

import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.MENSAJE_ERROR;

public class ElMensajeDeErrorRegistro {

    public static Question<String> enPantalla() {
        return Question.about("el mensaje de error del registro")
                .answeredBy(actor -> MENSAJE_ERROR.resolveFor(actor).waitUntilVisible().getText().trim());
    }

    private ElMensajeDeErrorRegistro() {
    }
}
