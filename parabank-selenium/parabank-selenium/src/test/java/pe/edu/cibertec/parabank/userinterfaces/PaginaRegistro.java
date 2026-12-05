package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaRegistro {

    public static final Target CAMPO_NOMBRE = Target.the("campo First Name")
            .locatedBy("//input[@id='customer.firstName']");

    public static final Target CAMPO_APELLIDO = Target.the("campo Last Name")
            .locatedBy("//input[@id='customer.lastName']");

    public static final Target CAMPO_DIRECCION = Target.the("campo Address")
            .locatedBy("//input[@id='customer.address.street']");

    public static final Target CAMPO_CIUDAD = Target.the("campo City")
            .locatedBy("//input[@id='customer.address.city']");

    public static final Target CAMPO_ESTADO = Target.the("campo State")
            .locatedBy("//input[@id='customer.address.state']");

    public static final Target CAMPO_CODIGO_POSTAL = Target.the("campo Zip Code")
            .locatedBy("//input[@id='customer.address.zipCode']");

    public static final Target CAMPO_TELEFONO = Target.the("campo Phone #")
            .locatedBy("//input[@id='customer.phoneNumber']");

    public static final Target CAMPO_SSN = Target.the("campo SSN")
            .locatedBy("//input[@id='customer.ssn']");

    public static final Target CAMPO_USUARIO = Target.the("campo Username")
            .locatedBy("//input[@id='customer.username']");

    public static final Target CAMPO_CLAVE = Target.the("campo Password")
            .locatedBy("//input[@id='customer.password']");

    public static final Target CAMPO_CONFIRMACION = Target.the("campo Confirm")
            .locatedBy("//input[@id='repeatedPassword']");

    public static final Target BOTON_REGISTRAR = Target.the("botón Register")
            .locatedBy("//form[@id='customerForm']//input[@type='submit' and @value='Register']");

    public static final Target MENSAJE_BIENVENIDA = Target.the("mensaje de bienvenida")
            .locatedBy("//div[@id='rightPanel']/p");

    public static final Target MENSAJE_ERROR = Target.the("mensaje de error del formulario")
            .locatedBy("//form[@id='customerForm']//span[@class='error']");

    private PaginaRegistro() {
    }
}
