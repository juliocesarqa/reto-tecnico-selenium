package com.seguroVida.VidaCash.steps;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.*;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;

import java.sql.Time;
import java.time.Duration;


public class CotizacionStep {

    WebDriver driver;
    int TIME_OUT = 10;

    @Before
    public void setUp(){
        driver = new EdgeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(TIME_OUT));
        driver.manage().window().maximize();
        driver.get("https://test.interseguro.pe/seguro-de-vida/vida-cash-plus/");
    }
    @After
    public void tearDown(){
        if (driver != null){
            driver.quit();
        }
    }



    /** Escenario 1 **/
    @Given("el usuario está en la pantalla de ingreso de inicio")
    public void el_usuario_esta_en_la_pantalla_de_ingreso_de_inicio() {

        driver.get("https://test.interseguro.pe/seguro-de-vida/vida-cash-plus/");

    }


    @When("presiona el botón Cotizar")
    public void presiona_el_botón_Cotizar() {
        WebElement buttonSolicitar = driver.findElement(By.xpath("//button[text()='COTIZAR']"));
        buttonSolicitar.click();
    }
    @Then("se muestra un mensaje de error {string}")
    public void se_muestra_un_mensaje_de_error(String mensajeError) {

        Wait<WebDriver> wait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(TIME_OUT))
                .pollingEvery(Duration.ofSeconds(1))
                .ignoring(NoSuchElementException.class);
        WebElement txtFail = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("swal2-content")));
        Assert.assertEquals(txtFail.getText(), mensajeError);

    }


    /** Escenario 2 **/
    @When("deja en blanco la casilla para el documento")
    public void dejaEnBlancoLaCasillaParaElDocumento() {
        WebElement txtDni = driver.findElement(By.id("numeroDocumento"));
        txtDni.clear();
    }




    @And("permanece en la pantalla de ingresar datos")
    public void permaneceEnLaPantallaDeIngresarDatos() {
        String tituloEsperado = "Contrata hoy tu seguro de vida con devolución - Interseguro";
        String tituloActual = driver.getTitle();
        Assert.assertTrue(tituloActual.contains(tituloEsperado));
    }


    @When("ingresa un documento invalido{string}")
    public void ingresaUnDocumentoInvalido(String numDoc) {
        WebElement txtDoc = driver.findElement(By.id("numeroDocumento"));
        txtDoc.sendKeys(numDoc);
    }
}
