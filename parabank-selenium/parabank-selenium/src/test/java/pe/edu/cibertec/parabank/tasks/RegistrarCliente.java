package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.interactions.EscribirSiHayValor;
import pe.edu.cibertec.parabank.models.Cliente;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;
import pe.edu.cibertec.parabank.utils.DatosDePrueba;

import java.time.Duration;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaPrincipal.TITULO;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.*;

public class RegistrarCliente implements Task {

    private final Cliente cliente;

    public RegistrarCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public static Performable conDatos(Cliente cliente) {
        return instrumented(RegistrarCliente.class, cliente);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        String usuario = "ALEATORIO".equalsIgnoreCase(cliente.usuario())
                ? DatosDePrueba.usuarioAleatorio()
                : cliente.usuario();

        actor.remember(ClavesMemoria.USUARIO, usuario);
        System.out.println("Usuario generado: " + usuario);

        actor.attemptsTo(
                EscribirSiHayValor.en(CAMPO_NOMBRE, cliente.nombre()),
                EscribirSiHayValor.en(CAMPO_APELLIDO, cliente.apellido()),
                EscribirSiHayValor.en(CAMPO_DIRECCION, cliente.direccion()),
                EscribirSiHayValor.en(CAMPO_CIUDAD, cliente.ciudad()),
                EscribirSiHayValor.en(CAMPO_ESTADO, cliente.estado()),
                EscribirSiHayValor.en(CAMPO_CODIGO_POSTAL, cliente.codigoPostal()),
                EscribirSiHayValor.en(CAMPO_TELEFONO, cliente.telefono()),
                EscribirSiHayValor.en(CAMPO_SSN, cliente.ssn()),
                EscribirSiHayValor.en(CAMPO_USUARIO, usuario),
                EscribirSiHayValor.en(CAMPO_CLAVE, cliente.clave()),
                EscribirSiHayValor.en(CAMPO_CONFIRMACION, cliente.confirmacion()),
                Click.on(BOTON_REGISTRAR),
                WaitUntil.the(TITULO, isVisible()).forNoMoreThan(Duration.ofSeconds(15))
        );
    }
}
