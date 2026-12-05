package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;

import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.MENSAJE_BIENVENIDA;

public class ElMensajeDeBienvenida {

    public static Question<String> delRegistro() {
        return Question.about("el mensaje de bienvenida del registro")
                .answeredBy(actor -> MENSAJE_BIENVENIDA.resolveFor(actor).waitUntilVisible().getText().trim());
    }

    private ElMensajeDeBienvenida() {
    }
}
