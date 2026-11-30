package com.hussein.qa.context;

import org.openqa.selenium.WebDriver;
import com.hussein.qa.config.ConfigReader;
import com.hussein.qa.models.Product;

import java.util.List;

public class ScenarioContext {

    private WebDriver driver;
    private ConfigReader config;
    private List<Product> selectedProducts;

    public WebDriver getDriver() {
        return driver;
    }

    public void setDriver(WebDriver driver) {
        this.driver = driver;
    }

    public ConfigReader getConfig() {
        return config;
    }

    public void setConfig(ConfigReader config) {
        this.config = config;
    }

    public List<Product> getSelectedProducts() {
        return selectedProducts;
    }

    public void setSelectedProducts(List<Product> selectedProducts) {
        this.selectedProducts = selectedProducts;
    }

}