package com.hussein.qa.config;

import java.util.Properties;
import java.io.InputStream;
import java.io.IOException;



public class ConfigReader {

    private final Properties properties;

    public ConfigReader() {
        properties = new Properties();
        try (InputStream input = getClass().getClassLoader().getResourceAsStream("config/config.properties")) {
            if (input == null) {
                throw new IOException("Unable to find config.properties");
            }
            properties.load(input);
        } catch (IOException ex) {
            throw new IllegalStateException("Failed to load configuration properties", ex);
        }
    }

    public String getBrowser() {
        return properties.getProperty("browser");
    }

    public String getBaseUrl() {
        return properties.getProperty("base.url");
    }

    public int getTimeout() {
        return Integer.parseInt(properties.getProperty("timeout"));
    }

    public String getApiBaseUrl() {
        return properties.getProperty("api.base.url");
    }

    public String getMobileServerUrl() {
        return properties.getProperty("mobile.server.url");
    }

    public String getMobileDeviceName() {
        return properties.getProperty("mobile.device.name");
    }

    public String getMobilePlatformName() {
        return properties.getProperty("mobile.platform.name");
    }

    public String getMobileAutomationName() {
        return properties.getProperty("mobile.automation.name");
    }

    public String getMobileAppPath() {
        return properties.getProperty("mobile.app.path");
    }

    public String getMobileAppWaitActivity() {
        return properties.getProperty("mobile.app.wait.activity");
    }
}