package pe.edu.cibertec.parabank.utils;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class Moneda {

    public static BigDecimal aBigDecimal(String monto) {
        String limpio = monto.replace("$", "").replace(",", "").trim();
        return new BigDecimal(limpio).setScale(2, RoundingMode.HALF_UP);
    }

    public static String formatear(String monto) {
        return "$" + aBigDecimal(monto).toPlainString();
    }

    private Moneda() {
    }
}
