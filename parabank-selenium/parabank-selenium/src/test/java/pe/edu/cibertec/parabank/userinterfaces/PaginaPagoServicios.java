package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

/**
 * Bill Pay: los id de los campos se generan dinámicamente, por eso se localizan por el atributo name (estable).
 */
public class PaginaPagoServicios {

    public static final Target CAMPO_BENEFICIARIO = Target.the("campo Payee Name")
            .locatedBy("//input[@name='payee.name']");

    public static final Target CAMPO_DIRECCION = Target.the("campo Address")
            .locatedBy("//input[@name='payee.address.street']");

    public static final Target CAMPO_CIUDAD = Target.the("campo City")
            .locatedBy("//input[@name='payee.address.city']");

    public static final Target CAMPO_ESTADO = Target.the("campo State")
            .locatedBy("//input[@name='payee.address.state']");

    public static final Target CAMPO_CODIGO_POSTAL = Target.the("campo Zip Code")
            .locatedBy("//input[@name='payee.address.zipCode']");

    public static final Target CAMPO_TELEFONO = Target.the("campo Phone #")
            .locatedBy("//input[@name='payee.phoneNumber']");

    public static final Target CAMPO_CUENTA = Target.the("campo Account #")
            .locatedBy("//input[@name='payee.accountNumber']");

    public static final Target CAMPO_VERIFICAR_CUENTA = Target.the("campo Verify Account")
            .locatedBy("//input[@name='verifyAccount']");

    public static final Target CAMPO_MONTO = Target.the("campo Amount")
            .locatedBy("//input[@name='amount']");

    public static final Target SELECT_CUENTA_ORIGEN = Target.the("selector From account")
            .locatedBy("//select[@name='fromAccountId']");

    public static final Target OPCION_CUENTA_ORIGEN = Target.the("opción cuenta origen {0}")
            .locatedBy("//select[@name='fromAccountId']/option[@value='{0}']");

    public static final Target BOTON_ENVIAR_PAGO = Target.the("botón Send Payment")
            .locatedBy("//input[@type='button' and @value='Send Payment']");

    public static final Target TITULO_PAGO = Target.the("título del pago")
            .locatedBy("//div[@id='billpayResult']/h1[@class='title']");

    public static final Target MENSAJE_PAGO = Target.the("mensaje de confirmación del pago")
            .locatedBy("//div[@id='billpayResult']/p[1]");

    public static final Target MENSAJE_ERROR = Target.the("mensaje de error {0}")
            .locatedBy("//span[contains(@class,'error') and normalize-space()='{0}']");

    private PaginaPagoServicios() {
    }
}
