package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class MenuServicios {

    public static final Target ENLACE_OPEN_NEW_ACCOUNT = Target.the("enlace Open New Account")
            .locatedBy("//div[@id='leftPanel']//a[normalize-space()='Open New Account']");

    public static final Target ENLACE_ACCOUNTS_OVERVIEW = Target.the("enlace Accounts Overview")
            .locatedBy("//div[@id='leftPanel']//a[normalize-space()='Accounts Overview']");

    public static final Target ENLACE_TRANSFER_FUNDS = Target.the("enlace Transfer Funds")
            .locatedBy("//div[@id='leftPanel']//a[normalize-space()='Transfer Funds']");

    public static final Target ENLACE_BILL_PAY = Target.the("enlace Bill Pay")
            .locatedBy("//div[@id='leftPanel']//a[normalize-space()='Bill Pay']");

    private MenuServicios() {
    }
}
