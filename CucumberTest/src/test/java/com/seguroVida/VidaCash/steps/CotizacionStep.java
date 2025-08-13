package com.seguroVida.VidaCash.steps;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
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

    /** Escenario 1 **/
    @Given("el usuario está en la pantalla de ingreso de inicio")
    public void el_usuario_esta_en_la_pantalla_de_ingreso_de_inicio() {
        driver.get("https://test.interseguro.pe/seguro-de-vida/vida-cash-plus/");

    }
    @When("ingresa un DNI inválido {string}")
    public void ingresa_un_dni_inválido(String numDocInvalido) {
        WebElement txtDni = driver.findElement(By.id("numeroDocumento"));
        txtDni.sendKeys(numDocInvalido);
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


    @After
    public void tearDown(){
        if (driver != null){
            driver.quit();
        }
    }

    @And("permanece en la pantalla de ingresar datos")
    public void permaneceEnLaPantallaDeIngresarDatos() {
        String tituloEsperado = "Contrata hoy tu seguro de vida con devolución - Interseguro";
        String tituloActual = driver.getTitle();
        Assert.assertTrue(tituloActual.contains(tituloEsperado));
    }
}
