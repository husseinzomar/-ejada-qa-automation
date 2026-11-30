package com.hussein.qa.mobile.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class MobileLoginPage {

    private final WebDriverWait wait;

    private final By usernameField = AppiumBy.accessibilityId("test-Username");

    private final By passwordField = AppiumBy.accessibilityId("test-Password");

    private final By loginButton = AppiumBy.accessibilityId("test-LOGIN");

    private final By errorMessage = By.xpath("//*[@content-desc='test-Error message']//android.widget.TextView");

    public MobileLoginPage(AndroidDriver driver, int timeout) {

        this.wait = new WebDriverWait(
                driver, Duration.ofSeconds(timeout));
    }

    public void enterUsername(String username) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameField))
                .sendKeys(username);
    }

    public void enterPassword(String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField))
                .sendKeys(password);
    }

    public void clickLoginButton() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
    }

    public String getErrorMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessage)).getText();
    }

    public boolean isLoginPageDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(usernameField)).isDisplayed();
    }

    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
    }

}