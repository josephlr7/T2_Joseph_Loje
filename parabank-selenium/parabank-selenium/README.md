# ParaBank - Serenity BDD + Screenplay

Proyecto base para automatizar pruebas de interfaz sobre la banca en línea **ParaBank**:
<https://parabank.parasoft.com/parabank>

Las pruebas se escriben en **Cucumber (Gherkin)**, se implementan con el patrón **Screenplay** de **Serenity BDD** y se ejecutan en **Chrome** con Selenium WebDriver.

El proyecto ya viene configurado y con un escenario de ejemplo funcionando. Tu trabajo es completar las funcionalidades marcadas con `TODO`.

## Tecnologías

| Herramienta              | Versión | Uso                                              |
|--------------------------|---------|--------------------------------------------------|
| Java                     | 21      | Lenguaje del proyecto                            |
| Maven                    | 3.9+    | Dependencias, compilación y ejecución            |
| Serenity BDD             | 5.4.2   | Screenplay, esperas y reportes                   |
| Cucumber                 | 8.0.4   | Escenarios en Gherkin                            |
| JUnit Platform (JUnit 6) | 6.1.3   | Motor que lanza la suite de Cucumber             |
| Maven Failsafe           | 3.5.4   | Ejecuta las pruebas en la fase `integration-test` |

## Requisitos previos

- JDK 21 configurado en el proyecto (en IntelliJ: File > Project Structure > SDK).
- Maven 3.9 o superior, o el Maven que trae IntelliJ.
- Google Chrome. No hace falta descargar `chromedriver`, Selenium lo gestiona solo.

## Cómo ejecutar

Desde la raíz del proyecto:

```bash
mvn clean verify
```

Solo un grupo de escenarios (en PowerShell las comillas son obligatorias):

```bash
mvn clean verify "-Dcucumber.filter.tags=@registro"
```

Sin abrir la ventana del navegador:

```bash
mvn clean verify "-Dheadless.mode=true"
```

El reporte queda en `target/site/serenity/index.html`.

Antes de empezar, ejecuta `mvn clean verify` una vez. El escenario `@inicio` debe pasar en verde. Si pasa, tu entorno está listo.

## Estructura del proyecto

```
parabank-selenium
├── pom.xml
└── src/test
    ├── java/pe/edu/cibertec/parabank
    │   ├── runners/          CucumberTestSuite (punto de entrada)
    │   ├── stepdefinitions/  Hooks, ParameterDefinitions y los steps de cada feature
    │   ├── tasks/            Acciones de negocio del actor
    │   ├── interactions/     Acciones pequeñas y reutilizables (EscribirSiHayValor)
    │   ├── questions/        Lo que el actor lee de la pantalla
    │   ├── userinterfaces/   Localizadores (Target) de cada página
    │   ├── models/           Datos de prueba (Cliente)
    │   └── utils/            ClavesMemoria y DatosDePrueba
    └── resources
        ├── features/         inicio, registro, cuentas y pagos
        ├── serenity.conf     Navegador, esperas y URLs por entorno
        ├── junit-platform.properties
        ├── cucumber.properties
        ├── logging.properties
        └── simplelogger.properties
```

## Lo que ya está listo

- `pom.xml` con todas las dependencias.
- `serenity.conf` con la URL de ParaBank y las páginas `home.page`, `register.page` y `overview.page`.
- `Hooks` que preparan el escenario (`OnStage` + `OnlineCast`) y cierran el navegador al final.
- `ParameterDefinitions` con el tipo `{actor}`.
- Escenario de ejemplo `inicio.feature` con su Task, Question y UserInterface. Úsalo como modelo.
- `EscribirSiHayValor`: escribe en un campo solo si el valor no está vacío. Sirve para los escenarios de validación.
- `Cliente`: modelo con los campos del formulario de registro.
- `DatosDePrueba.usuarioAleatorio()`: genera un usuario distinto en cada ejecución.
- `ClavesMemoria`: nombres de las claves para `actor.remember(...)` y `actor.recall(...)`.

## Lo que debes completar

### 1. Registro de clientes (`registro.feature`)

- Escribir la Feature con el escenario de registro exitoso y el Scenario Outline de validaciones. Los textos esperados están en los comentarios del archivo.
- Completar `PaginaRegistro`, el `@DataTableType` de `Cliente`, la Task de registro, las Questions y los steps.
- El usuario debe generarse con `DatosDePrueba.usuarioAleatorio()` y mostrarse en la consola.

### 2. Apertura de cuentas y transferencias (`cuentas.feature`)

- El Gherkin ya está escrito. Quita la etiqueta `@pendiente` e implementa los steps.
- El Background registra un cliente nuevo: reutiliza la Task de la parte 1.
- Guarda en la memoria del actor la cuenta principal, la nueva cuenta y su saldo antes de transferir.

### 3. Pago de servicios (`pagos.feature`)

- Escribir la Feature de Bill Pay con un Scenario Outline de pagos y un escenario de validación.
- Los textos esperados están en los comentarios del archivo.

## Tags

| Tag             | Uso                                                          |
|-----------------|--------------------------------------------------------------|
| `@inicio`       | Escenario de ejemplo                                         |
| `@registro`     | Registro de clientes                                         |
| `@cuentas`      | Apertura de cuentas y transferencias                         |
| `@pagos`        | Pago de servicios                                            |
| `@smoke`        | Flujos principales                                           |
| `@regresion`    | Todos los casos funcionales                                  |
| `@validaciones` | Mensajes de error de formularios                             |
| `@pendiente`    | Escenarios sin implementar. Se excluyen al ejecutar sin filtro |

## Consideraciones sobre ParaBank

- Es un sitio de demostración compartido. Los usuarios registrados pueden desaparecer cuando el sitio se reinicia, por eso cada ejecución registra su propio cliente.
- Los saldos dependen de la configuración del sitio, que puede cambiar. No escribas montos de saldo fijos en el código; compara contra lo que el actor recordó.
- Las listas de cuentas de los formularios se cargan después de que se abre la página. Usa `WaitUntil` en lugar de `Thread.sleep`.
- En Bill Pay algunos campos generan su `id` de forma aleatoria. Elige un localizador estable.

## Problemas comunes

| Síntoma | Solución |
|---------|----------|
| `Undefined step` | El texto del step no coincide con la anotación (tildes, espacios). |
| `NullPointerException` en `theActorInTheSpotlight` | Falta el paso `Given` que crea al actor. |
| Los cambios no se reflejan | Ejecuta con `mvn clean verify`, no con el botón Rerun. |
| Caracteres raros en la consola | En IntelliJ: Settings > Editor > General > Console, codificación UTF-8. |
