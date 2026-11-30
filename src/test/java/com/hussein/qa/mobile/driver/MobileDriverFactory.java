package com.hussein.qa.mobile.driver;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import com.hussein.qa.config.ConfigReader;

import java.net.URI;
import java.nio.file.Path;

public class MobileDriverFactory {

    public static AndroidDriver createDriver() {

        ConfigReader config = new ConfigReader();

        UiAutomator2Options options = new UiAutomator2Options();

        options.setPlatformName(config.getMobilePlatformName());

        options.setAutomationName(config.getMobileAutomationName());

        options.setDeviceName(config.getMobileDeviceName());

        options.setApp(
                Path.of(config.getMobileAppPath())
                        .toAbsolutePath()
                        .toString());

        options.setAppWaitActivity(
                config.getMobileAppWaitActivity());

        options.setNoReset(false);
        options.setCapability("appium:settings[waitForIdleTimeout]", 0);

        try {
            return new AndroidDriver(
                    URI.create(config.getMobileServerUrl()).toURL(),
                    options);

        } catch (Exception e) {
            throw new IllegalStateException(
                    "Failed to create AndroidDriver", e);
        }
    }
}