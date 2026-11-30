package com.hussein.qa.mobile.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class MobileProductsPage {

    private final WebDriverWait wait;

    private final By productsTitle = AppiumBy.xpath("//android.widget.TextView[@text='PRODUCTS']");

    private final By productsContainer = AppiumBy.accessibilityId("test-PRODUCTS");

    public MobileProductsPage(AndroidDriver driver, int timeout) {

        this.wait = new WebDriverWait(
                driver, Duration.ofSeconds(timeout));
    }

    public String getProductsTitle() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(productsTitle)).getText();
    }

    public boolean isProductsPageDisplayed() {
        return "PRODUCTS".equals(getProductsTitle());
    }

    public boolean isProductsContainerDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(productsContainer)).isDisplayed();
    }

}