package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaTransferencia {

    public static final Target CAMPO_MONTO = Target.the("campo monto a transferir")
            .locatedBy("//input[@id='amount']");

    public static final Target SELECT_CUENTA_ORIGEN = Target.the("selector cuenta origen")
            .locatedBy("//select[@id='fromAccountId']");

    public static final Target SELECT_CUENTA_DESTINO = Target.the("selector cuenta destino")
            .locatedBy("//select[@id='toAccountId']");

    public static final Target OPCION_CUENTA_ORIGEN = Target.the("opción cuenta origen {0}")
            .locatedBy("//select[@id='fromAccountId']/option[@value='{0}']");

    public static final Target OPCION_CUENTA_DESTINO = Target.the("opción cuenta destino {0}")
            .locatedBy("//select[@id='toAccountId']/option[@value='{0}']");

    public static final Target BOTON_TRANSFERIR = Target.the("botón Transfer")
            .locatedBy("//form[@id='transferForm']//input[@type='submit' and @value='Transfer']");

    public static final Target TITULO_RESULTADO = Target.the("título de transferencia")
            .locatedBy("//div[@id='showResult']/h1[@class='title']");

    public static final Target MENSAJE_CONFIRMACION = Target.the("mensaje de confirmación de transferencia")
            .locatedBy("//div[@id='showResult']/p[1]");

    private PaginaTransferencia() {
    }
}
