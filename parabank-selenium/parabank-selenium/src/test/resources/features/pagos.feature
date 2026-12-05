# Pregunta 3: Pago de servicios (Bill Pay)
@pagos
Feature: Pago de servicios con Bill Pay

  Background:
    Given que Ana es un cliente registrado en ParaBank

  @regresion
  Scenario Outline: Pagar un servicio a un beneficiario desde la cuenta principal
    When paga el monto de "<monto>" al siguiente beneficiario desde su cuenta principal:
      | nombre         | <beneficiario>   |
      | direccion      | Av. España 321   |
      | ciudad         | Trujillo         |
      | estado         | La Libertad      |
      | codigoPostal   | 13001            |
      | telefono       | 993210465        |
      | cuenta         | 12345            |
      | verificarCuenta| 12345            |
    Then debería ver el título del pago "Bill Payment Complete"
    And debería ver la confirmación del pago a "<beneficiario>" por "<monto>" desde su cuenta principal

    Examples:
      | beneficiario | monto  |
      | Luz del Sur  | 120.50 |
      | Sedapal      | 45     |

  @validaciones
  Scenario: Las cuentas del beneficiario no coinciden
    When paga el monto de "30" al siguiente beneficiario desde su cuenta principal:
      | nombre         | Sedapal          |
      | direccion      | Av. España 321   |
      | ciudad         | Trujillo         |
      | estado         | La Libertad      |
      | codigoPostal   | 13001            |
      | telefono       | 993210465        |
      | cuenta         | 12345            |
      | verificarCuenta| 54321            |
    Then debería ver el mensaje de error del pago "The account numbers do not match."
