package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaAperturaCuenta {

    public static final Target SELECT_TIPO_CUENTA = Target.the("selector tipo de cuenta")
            .locatedBy("//select[@id='type']");

    public static final Target SELECT_CUENTA_ORIGEN = Target.the("selector cuenta de origen")
            .locatedBy("//select[@id='fromAccountId']");

    public static final Target OPCION_CUENTA_ORIGEN = Target.the("opción cuenta de origen {0}")
            .locatedBy("//select[@id='fromAccountId']/option[@value='{0}']");

    public static final Target BOTON_ABRIR_CUENTA = Target.the("botón Open New Account")
            .locatedBy("//div[@id='openAccountForm']//input[@type='button' and @value='Open New Account']");

    public static final Target TITULO_RESULTADO = Target.the("título de apertura de cuenta")
            .locatedBy("//div[@id='openAccountResult']/h1[@class='title']");

    public static final Target NUEVA_CUENTA_ID = Target.the("número de la nueva cuenta")
            .locatedBy("//a[@id='newAccountId']");

    private PaginaAperturaCuenta() {
    }
}
