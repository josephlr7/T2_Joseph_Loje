package pe.edu.cibertec.parabank.utils;

import pe.edu.cibertec.parabank.models.Cliente;

import java.util.concurrent.ThreadLocalRandom;

public final class DatosDePrueba {

    public static String usuarioAleatorio() {
        return "alumno" + ThreadLocalRandom.current().nextInt(100_000, 1_000_000);
    }

    public static Cliente clienteValido() {
        return new Cliente(
                "Ana",
                "Torres",
                "Av. Javier Prado 123",
                "Lima",
                "Lima",
                "15001",
                "987654321",
                "123-45-6789",
                "ALEATORIO",
                "ClaveSegura123",
                "ClaveSegura123"
        );
    }

    private DatosDePrueba() {
    }
}
