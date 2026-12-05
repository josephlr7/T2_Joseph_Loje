# language: es
@registro @regresion
Característica: Registro de clientes en ParaBank

  Antecedentes:
    Dado que el usuario está en la página de registro de ParaBank

  @smoke
  Escenario: Registro exitoso de un nuevo cliente
    Cuando registra un nuevo cliente con los siguientes datos:
      | firstName       | Joseph       |
      | lastName        | Loje         |
      | address         | Av España 321|
      | city            | Trujillo     |
      | state           | La libertad  |
      | zipCode         | 13001        |
      | phone           | 993210465    |
      | ssn             | 123-45-6789  |
      | username        | ALEATORIO    |
      | password        | Pasword123   |
      | confirmPassword | Pasword123   |
    Entonces debería ver el título de bienvenida para el usuario registrado
    Y debería ver el mensaje de bienvenida "Your account was created successfully. You are now logged in."

  @validaciones
  Esquema del escenario: Validaciones al registrar un cliente con datos inválidos o incompletos
    Cuando registra un nuevo cliente con los siguientes datos:
      | firstName       | <firstName>       |
      | lastName        | Loje              |
      | address         | Av España 321     |
      | city            | Trujillo          |
      | state           | La esperanza       |
      | zipCode         | 13012             |
      | phone           | 993210465         |
      | ssn             | <ssn>             |
      | username        | ALEATORIO         |
      | password        | <password>        |
      | confirmPassword | <confirmPassword> |
    Entonces debería ver el mensaje de error "<mensajeError>"

    Ejemplos:
      | firstName | ssn         | password   | confirmPassword | mensajeError                          |
      |           | 123-45-6789 | Pasword123 | Pasword123      | First name is required.               |
      | Joseph    |             | Pasword123 | Pasword123      | Social Security Number is required.   |
      | Joseph    | 123-45-6789 | Pasword123 | OtraClave123    | Passwords did not match.              |