package com.hussein.qa.steps;

import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import com.hussein.qa.context.ScenarioContext;
import com.hussein.qa.models.Product;

import com.hussein.qa.pages.ProductsPage;
import com.hussein.qa.pages.CartPage;
import com.hussein.qa.pages.CheckoutInfoPage;
import com.hussein.qa.pages.CheckoutOverviewPage;
import com.hussein.qa.pages.CheckoutCompletePage;

import java.util.List;
import java.math.BigDecimal;
import java.util.Comparator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CheckoutSteps {

    private final ScenarioContext context;

    private ProductsPage productsPage;
    private CartPage cartPage;
    private CheckoutInfoPage checkoutInfoPage;
    private CheckoutOverviewPage checkoutOverviewPage;
    private CheckoutCompletePage checkoutCompletePage;

    public CheckoutSteps(ScenarioContext context) {
        this.context = context;
    }

    private BigDecimal calculateExpectedSubtotal() {

        return context.getSelectedProducts()
                .stream()
                .map(Product::price)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    @When("I add the two most expensive products to the cart")
    public void iAddTheTwoMostExpensiveProductsToTheCart() {

        productsPage = new ProductsPage(
                context.getDriver(),
                context.getConfig().getTimeout());

        assertTrue(productsPage.isProductsDisplayed());

        List<Product> selectedProducts = productsPage.addTwoMostExpensiveProducts();

        context.setSelectedProducts(selectedProducts);
    }

    @When("I open the shopping cart")
    public void iOpenTheShoppingCart() {
        productsPage.openCart();
        cartPage = new CartPage(
                context.getDriver(),
                context.getConfig().getTimeout());
    }

    @Then("I should see the cart page")
    public void iShouldSeeTheCartPage() {

        String actualTitle = cartPage.getPageTitle();

        System.out.println("Actual title: " + actualTitle);

        System.out.println(
                "Current URL: " + context.getDriver().getCurrentUrl());

        assertEquals("Your Cart", actualTitle);
    }

    @Then("the cart should contain the selected products")
    public void theCartShouldContainTheSelectedProducts() {
        List<Product> expectedProducts = context.getSelectedProducts();
        List<Product> actualProducts = cartPage.getCartProducts();
        assertEquals(2, actualProducts.size());
        Comparator<Product> comparator = Comparator.comparing(Product::name);
        assertEquals(
                expectedProducts.stream().sorted(comparator).toList(),
                actualProducts.stream().sorted(comparator).toList());
    }

    @When("I click the checkout button")
    public void iClickTheCheckoutButton() {
        cartPage.clickCheckoutButton();
        checkoutInfoPage = new CheckoutInfoPage(
                context.getDriver(),
                context.getConfig().getTimeout());
    }

    @Then("I should see the checkout information page")
    public void iShouldSeeTheCheckoutInformationPage() {
        assertTrue(checkoutInfoPage.isCheckoutInfoPageDisplayed());
    }

    @When("I enter checkout information {string} {string} {string}")
    public void iEnterCheckoutInformation(
            String firstName,
            String lastName,
            String postalCode) {

        checkoutInfoPage.enterFirstName(firstName);
        checkoutInfoPage.enterLastName(lastName);
        checkoutInfoPage.enterPostalCode(postalCode);
    }

    @When("I click the continue button")
    public void iClickTheContinueButton() {

        checkoutInfoPage.clickContinueButton();
        checkoutOverviewPage = new CheckoutOverviewPage(
                context.getDriver(),
                context.getConfig().getTimeout());

    }

    @Then("the item subtotal should match the selected products prices")
    public void theItemSubtotalShouldMatchTheSelectedProductsPrices() {
        BigDecimal expectedSubtotal = calculateExpectedSubtotal();
        BigDecimal actualSubtotal = checkoutOverviewPage.getItemSubtotal();
        assertEquals(
                0,
                expectedSubtotal.compareTo(actualSubtotal),
                "Item subtotal does not match expected prices");
    }

    @Then("I should see the checkout overview page")
    public void iShouldSeeTheCheckoutOverviewPage() {
        assertTrue(checkoutOverviewPage.isCheckoutOverviewPageDisplayed());
    }

    @Then("the checkout overview URL should be correct")
    public void theCheckoutOverviewURLShouldBeCorrect() {
        String expectedUrl = "https://www.saucedemo.com/checkout-step-two.html";
        String actualUrl = checkoutOverviewPage.getCurrentUrl();
        assertEquals(expectedUrl, actualUrl);
    }

    @When("I click the finish button")
    public void iClickTheFinishButton() {

        checkoutOverviewPage.clickFinishButton();

        checkoutCompletePage = new CheckoutCompletePage(
                context.getDriver(),
                context.getConfig().getTimeout());
    }

    @Then("I should see the checkout complete page")
    public void iShouldSeeTheCheckoutCompletePage() {

        assertTrue(checkoutCompletePage.isCheckoutCompletePageDisplayed());

    }

    @Then("I should see the order success message")
    public void iShouldSeeTheOrderSuccessMessage() {

        assertEquals(
                "Thank you for your order!",
                checkoutCompletePage.getSuccessMessage());
    }

    @Then("I should see the order dispatch message")
    public void iShouldSeeTheOrderDispatchMessage() {

        assertEquals(
                "Your order has been dispatched, and will arrive just as fast as the pony can get there!",
                checkoutCompletePage.getDispatchMessage());
    }

}