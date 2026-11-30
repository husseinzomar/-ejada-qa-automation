package com.hussein.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class CheckoutCompletePage {

    private final WebDriverWait wait;

    private final By pageTitle = By.cssSelector("[data-test='title']");

    private final By successMessage = By.className("complete-header");

    private final By dispatchMessage = By.className("complete-text");

    private final By backHomeButton = By.id("back-to-products");

    public CheckoutCompletePage(WebDriver driver, int timeout) {
        this.wait = new WebDriverWait(
                driver, Duration.ofSeconds(timeout));
    }

    public String getPageTitle() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(pageTitle)).getText();
    }

    public boolean isCheckoutCompletePageDisplayed() {
        return "Checkout: Complete!".equals(getPageTitle());
    }

    public String getSuccessMessage() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(successMessage)).getText();
    }

    public String getDispatchMessage() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(dispatchMessage)).getText();
    }

    public void clickBackHomeButton() {
        wait.until(
                ExpectedConditions.elementToBeClickable(backHomeButton)).click();
    }
}