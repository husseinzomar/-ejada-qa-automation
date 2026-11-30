package com.hussein.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;
import java.math.BigDecimal;

public class CheckoutOverviewPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By pageTitle = By.cssSelector("[data-test='title']");

    private final By subtotalLabel = By.className("summary_subtotal_label");

    private final By finishButton = By.id("finish");

    public CheckoutOverviewPage(WebDriver driver, int timeout) {
        this.driver = driver;
        this.wait = new WebDriverWait(
                driver, Duration.ofSeconds(timeout));
    }

    public BigDecimal getItemSubtotal() {

        String subtotal = wait.until(
                ExpectedConditions.visibilityOfElementLocated(subtotalLabel)).getText();

        return new BigDecimal(
                subtotal.replace("Item total:", "")
                        .replace("$", "")
                        .trim());
    }

    public String getPageTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(pageTitle)).getText();
    }

    public boolean isCheckoutOverviewPageDisplayed() {
        return "Checkout: Overview".equals(getPageTitle());
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public void clickFinishButton() {
        wait.until(ExpectedConditions.elementToBeClickable(finishButton)).click();
    }
}