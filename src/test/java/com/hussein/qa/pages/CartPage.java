package com.hussein.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;
import java.math.BigDecimal;
import java.util.List;

import com.hussein.qa.models.Product;

public class CartPage {

    private final WebDriverWait wait;

    private final By pageTitle = By.cssSelector("[data-test='title']");
    private final By cartItems = By.className("cart_item");
    private final By productName = By.className("inventory_item_name");
    private final By productPrice = By.className("inventory_item_price");
    private final By checkoutButton = By.id("checkout");

    public CartPage(WebDriver driver, int timeout) {
        this.wait = new WebDriverWait(
                driver, Duration.ofSeconds(timeout));
    }

    public List<Product> getCartProducts() {

        List<WebElement> items = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(cartItems));

        return items.stream()
                .map(item -> new Product(
                        item.findElement(productName).getText(),
                        new BigDecimal(
                                item.findElement(productPrice)
                                        .getText()
                                        .replace("$", "")
                                        .trim())))
                .toList();
    }

    public String getPageTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(pageTitle)).getText();
    }

    public boolean isCartPageDisplayed() {
        return "Your Cart".equals(getPageTitle());
    }

    public int getCartItemCount() {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(cartItems)).size();
    }

    public void clickCheckoutButton() {
        wait.until(ExpectedConditions.elementToBeClickable(checkoutButton)).click();
    }
    
}