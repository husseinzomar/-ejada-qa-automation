package com.hussein.qa.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;
import com.hussein.qa.utils.CsvDataReader;
import com.hussein.qa.pages.LoginPage;
import static org.junit.jupiter.api.Assertions.assertEquals;

import com.hussein.qa.context.ScenarioContext;

public class LoginSteps {
    private final ScenarioContext context;

    private LoginPage loginPage;
    private WebDriverWait wait;
    private String expectedError;

    public LoginSteps(ScenarioContext context) {
        this.context = context;
    }

    @Given("I am on the login page")
    public void iAmOnTheLoginPage() {
        WebDriver driver = context.getDriver();
        int timeout = context.getConfig().getTimeout();
        wait = new WebDriverWait(
                driver, Duration.ofSeconds(timeout));
        loginPage = new LoginPage(driver, timeout);
        driver.get(context.getConfig().getBaseUrl());
    }

    @When("I enter valid credentials")
    public void iEnterValidCredentials() {
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
    }

    @When("I enter credentials from test data {string}")
    public void iEnterCredentialsFromTestData(String caseId) {
        String[] data = CsvDataReader.getTestData(caseId);
        loginPage.enterUsername(data[0]);
        loginPage.enterPassword(data[1]);
        expectedError = data[2];
    }

    @When("I click the login button")
    public void iClickTheLoginButton() {
        loginPage.clickLoginButton();
    }

    @Then("I should see the products page")
    public void iShouldBeLoggedInSuccessfully() {

        wait.until(ExpectedConditions.urlContains("inventory.html"));

        assertEquals(
                "https://www.saucedemo.com/inventory.html",
                context.getDriver().getCurrentUrl());
    }

    @Then("I should see the expected error message")
    public void iShouldSeeTheExpectedErrorMessage() {
        String actualError = loginPage.getErrorMessage();
        assertEquals(expectedError, actualError);
    }

}