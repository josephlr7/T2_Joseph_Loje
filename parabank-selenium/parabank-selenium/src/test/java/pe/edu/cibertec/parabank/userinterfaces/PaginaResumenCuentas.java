package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaResumenCuentas {

    public static final Target PRIMERA_CUENTA = Target.the("número de cuenta principal")
            .locatedBy("//table[@id='accountTable']/tbody/tr[1]/td[1]/a");

    public static final Target SALDO_DE_CUENTA = Target.the("saldo de la cuenta {0}")
            .locatedBy("//table[@id='accountTable']/tbody/tr[td/a[normalize-space()='{0}']]/td[2]");

    private PaginaResumenCuentas() {
    }
}
