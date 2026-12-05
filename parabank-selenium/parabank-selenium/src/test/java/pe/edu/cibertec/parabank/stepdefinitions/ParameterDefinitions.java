package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.DataTableType;
import io.cucumber.java.ParameterType;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import pe.edu.cibertec.parabank.models.Beneficiario;
import pe.edu.cibertec.parabank.models.Cliente;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ParameterDefinitions {

    @ParameterType(".*")
    public Actor actor(String nombre) {
        return OnStage.theActorCalled(nombre);
    }

    @DataTableType
    public Cliente cliente(DataTable tabla) {
        Map<String, String> datos = tablaVerticalAMap(tabla);
        return new Cliente(
                datos.get("firstName"),
                datos.get("lastName"),
                datos.get("address"),
                datos.get("city"),
                datos.get("state"),
                datos.get("zipCode"),
                datos.get("phone"),
                datos.get("ssn"),
                datos.get("username"),
                datos.get("password"),
                datos.get("confirmPassword")
        );
    }

    @DataTableType
    public Beneficiario beneficiario(DataTable tabla) {
        Map<String, String> datos = tablaVerticalAMap(tabla);
        return new Beneficiario(
                datos.get("nombre"),
                datos.get("direccion"),
                datos.get("ciudad"),
                datos.get("estado"),
                datos.get("codigoPostal"),
                datos.get("telefono"),
                datos.get("cuenta"),
                datos.get("verificarCuenta")
        );
    }

    private Map<String, String> tablaVerticalAMap(DataTable tabla) {
        Map<String, String> datos = new LinkedHashMap<>();
        for (List<String> fila : tabla.cells()) {
            if (fila.size() >= 2) {
                datos.put(fila.get(0), fila.get(1));
            }
        }
        return datos;
    }
}
