package com.bankbot.base;

import com.bankbot.utils.ConfigReader;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

public class DriverFactory {

    private static WebDriver driver;

    public static WebDriver initializeDriver() {

        String browser = ConfigReader.getProperty("browser");

        boolean headless = Boolean.parseBoolean(
                ConfigReader.getProperty("headless"));

        if (browser.equalsIgnoreCase("chrome")) {

            WebDriverManager.chromedriver().setup();

            ChromeOptions options = new ChromeOptions();

            if (headless) {

                options.addArguments("--headless=new");
            }

            options.addArguments("--start-maximized");

            driver = new ChromeDriver(options);

        } else {

            throw new RuntimeException("Browser not supported: " + browser);
        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0));

        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));

        driver.get(ConfigReader.getProperty("url"));

        return driver;
    }

    public static WebDriver getDriver() {

        return driver;
    }

    public static void quitDriver() {

        if (driver != null) {

            driver.quit();

            driver = null;
        }
    }
}