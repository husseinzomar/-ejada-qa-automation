package com.hussein.qa.mobile.tests;

import io.appium.java_client.android.AndroidDriver;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import com.hussein.qa.config.ConfigReader;
import com.hussein.qa.mobile.pages.MobileLoginPage;
import com.hussein.qa.mobile.pages.MobileProductsPage;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.hussein.qa.mobile.driver.MobileDriverFactory;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MobileLoginTest {

    private AndroidDriver driver;
    private MobileLoginPage loginPage;
    private MobileProductsPage productsPage;
    private final ConfigReader config = new ConfigReader();

    @BeforeEach
    public void setUp() {

        driver = MobileDriverFactory.createDriver();

        loginPage = new MobileLoginPage(
                driver, config.getTimeout());

        productsPage = new MobileProductsPage(
                driver, config.getTimeout());
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void verifyAppLaunch() {

        String actualPackage = driver.getCurrentPackage();

        System.out.println("Current package: " + actualPackage);

        assertEquals("com.swaglabsmobileapp", actualPackage);
    }

    @Test
    public void verifySuccessfulLogin() {

        assertTrue(loginPage.isLoginPageDisplayed());

        loginPage.login("standard_user", "secret_sauce");

        assertTrue(productsPage.isProductsPageDisplayed());

        assertTrue(productsPage.isProductsContainerDisplayed());
    }

    @Test
    public void verifyInvalidLogin() {

        assertTrue(loginPage.isLoginPageDisplayed());

        loginPage.login("invalid_user", "invalid_password");

        String actualError = loginPage.getErrorMessage();

        assertEquals(
                "Username and password do not match any user in this service.",
                actualError);

        assertTrue(loginPage.isLoginPageDisplayed());
    }
}