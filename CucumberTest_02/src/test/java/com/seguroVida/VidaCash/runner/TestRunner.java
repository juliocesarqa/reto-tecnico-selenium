package com.seguroVida.VidaCash.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = "com.seguroVida.VidaCash.steps",
        plugin = {"pretty","summary",
            "html:target/cucumber.html",
            "json:target/cucumber.json",
            "junit:target/cucumber.xml"},
        dryRun = false, //verifica los step definition
        monochrome = false,
        publish = true


)

public class TestRunner extends AbstractTestNGCucumberTests {


}
