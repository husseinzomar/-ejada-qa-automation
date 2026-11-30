package com.hussein.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.WebElement;
import java.util.List;
import java.util.Comparator;
import java.math.BigDecimal;
import com.hussein.qa.models.Product;

import java.time.Duration;

public class ProductsPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By pageTitle = By.cssSelector("[data-test='title']");
    private final By sortDropdown = By.className("product_sort_container");
    private final By products = By.className("inventory_item");
    private final By productName = By.className("inventory_item_name");
    private final By productPrice = By.className("inventory_item_price");
    private final By cartButton = By.className("shopping_cart_link");
    private final By addToCartButton = By.cssSelector("button[data-test^='add-to-cart']");

    public ProductsPage(WebDriver driver, int timeout) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
    }

    public String getPageTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(pageTitle)).getText();
    }

    public boolean isProductsDisplayed() {
        return "Products".equals(getPageTitle());
    }

    public void openCart() {

        wait.until(
                ExpectedConditions.elementToBeClickable(cartButton)).click();

        wait.until(
                ExpectedConditions.urlContains("/cart.html"));
    }

    public List<WebElement> getAllProducts() {
        return wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(products));
    }

    private BigDecimal getProductPrice(WebElement product) {

        String price = product.findElement(productPrice).getText();

        return new BigDecimal(price.replace("$", "").trim());
    }

    public List<WebElement> getProductsSortedByPrice() {

        return getAllProducts()
                .stream()
                .sorted(
                        Comparator.comparing(this::getProductPrice)
                                .reversed())
                .toList();
    }

    public String getProductName(WebElement product) {
        return product.findElement(productName).getText();
    }

    public List<WebElement> getTwoMostExpensiveProducts() {
        return getProductsSortedByPrice().stream().limit(2).toList();
    }

    public List<Product> getSelectedProducts() {

        List<WebElement> selected = getTwoMostExpensiveProducts();

        if (selected.size() != 2) {
            throw new IllegalStateException("Expected two products");
        }

        return selected.stream()
                .map(product -> new Product(
                        getProductName(product),
                        getProductPrice(product)))
                .toList();
    }

    public void addProductToCart(String name) {

        WebElement product = getAllProducts()
                .stream()
                .filter(item -> getProductName(item).equals(name))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "Product not found: " + name));

        wait.until(ExpectedConditions.elementToBeClickable(
                product.findElement(addToCartButton))).click();
    }

    public List<Product> addTwoMostExpensiveProducts() {

        List<Product> selectedProducts = getSelectedProducts();
        for (Product product : selectedProducts) {
            addProductToCart(product.name());
        }
        return selectedProducts;
    }

}