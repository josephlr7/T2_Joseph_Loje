package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

/** Título de resultado compartido por Open New Account y Transfer Funds (solo una de las dos existe por página). */
public class PaginaResultado {

    public static final Target TITULO_RESULTADO = Target.the("título del resultado de la operación")
            .locatedBy("//div[@id='openAccountResult' or @id='showResult']/h1[@class='title']");

    private PaginaResultado() {
    }
}
