Feature: Flujo de cotización de seguro


Scenario: Usuario ingresa DNI inválido
  Given el usuario está en la pantalla de ingreso de inicio
  When ingresa un DNI inválido "0979209000"
  And presiona el botón Cotizar
  Then se muestra un mensaje de error "Ingrese un número de documento correcto"
  And permanece en la pantalla de ingresar datos


Scenario: Usuario deja campos vacíos en datos personales
  Given el usuario está en la pantalla de ingreso de inicio
  When deja en blanco la casilla para el documento
  And presiona el botón Cotizar
  Then se muestra un mensaje de error "Ingrese un número de documento correcto"
  And permanece en la pantalla de ingresar datos
