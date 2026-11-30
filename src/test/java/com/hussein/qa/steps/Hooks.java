package com.hussein.qa.steps;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;

import com.hussein.qa.context.ScenarioContext;
import com.hussein.qa.config.ConfigReader;
import com.hussein.qa.driver.DriverFactory;

import org.openqa.selenium.WebDriver;

import java.time.LocalTime;

public class Hooks {

    private final ScenarioContext context;

    public Hooks(ScenarioContext context) {
        this.context = context;
    }

    @Before
    public void setUp(Scenario scenario) {

        System.out.println(
                LocalTime.now()
                        + " | START | "
                        + Thread.currentThread().getName()
                        + " | "
                        + scenario.getName());

        ConfigReader config = new ConfigReader();

        context.setConfig(config);

        WebDriver driver = DriverFactory.createDriver(config.getBrowser());

        context.setDriver(driver);
    }

    @After
    public void tearDown(Scenario scenario) {

        WebDriver driver = context.getDriver();

        try {
            if (driver != null) {
                driver.quit();
            }
        } finally {
            context.setDriver(null);

            System.out.println(
                    LocalTime.now()
                            + " | END | "
                            + Thread.currentThread().getName()
                            + " | "
                            + scenario.getName());
        }
    }
}