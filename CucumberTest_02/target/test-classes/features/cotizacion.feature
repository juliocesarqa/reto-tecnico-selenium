Feature: Flujo de cotización de seguro

@ByExample
Scenario Outline: Usuario ingresa DNI inválido
  Given el usuario está en la pantalla de ingreso de inicio
  When ingresa un documento invalido"<docInvalido>"
  And presiona el botón Cotizar
  Then se muestra un mensaje de error "Ingrese un número de documento correcto"
  And permanece en la pantalla de ingresar datos
  Examples:
    | docInvalido |
    |097989599    |
    |7655481      |
    |001158894510   |
    |001158890   |




  Scenario: Usuario deja campos vacíos en datos personales
  Given el usuario está en la pantalla de ingreso de inicio
  When deja en blanco la casilla para el documento
  And presiona el botón Cotizar
  Then se muestra un mensaje de error "Ingrese un número de documento correcto"
  And permanece en la pantalla de ingresar datos
