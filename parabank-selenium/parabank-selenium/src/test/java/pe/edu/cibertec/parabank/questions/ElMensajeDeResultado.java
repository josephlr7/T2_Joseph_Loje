package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;

import static pe.edu.cibertec.parabank.userinterfaces.PaginaResultado.TITULO_RESULTADO;

public class ElMensajeDeResultado {

    public static Question<String> enPantalla() {
        return Question.about("el mensaje de resultado de la operación")
                .answeredBy(actor -> TITULO_RESULTADO.resolveFor(actor).waitUntilVisible().getText().trim());
    }

    private ElMensajeDeResultado() {
    }
}
