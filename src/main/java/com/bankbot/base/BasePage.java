package com.bankbot.base;

import com.bankbot.utils.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver) {

        this.driver = driver;

        wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(
                        Integer.parseInt(
                                ConfigReader.getProperty("timeout")
                        )
                )
        );
    }

    // Wait for visibility
    public WebElement waitForVisibility(By locator) {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator)
        );
    }

    // Wait for clickable
    public WebElement waitForClickable(By locator) {

        return wait.until(
                ExpectedConditions.elementToBeClickable(locator)
        );
    }

    // Click method
    public void click(By locator) {

        try {

            waitForClickable(locator).click();

        } catch (Exception e) {

            JavascriptExecutor js =
                    (JavascriptExecutor) driver;

            js.executeScript(
                    "arguments[0].click();",
                    waitForVisibility(locator)
            );
        }
    }

    // Type text
    public void type(By locator, String text) {

        WebElement element = waitForVisibility(locator);

        element.clear();

        element.sendKeys(text);
    }

    // Get text
    public String getText(By locator) {

        return waitForVisibility(locator).getText();
    }

    // Check displayed
    public boolean isDisplayed(By locator) {

        return waitForVisibility(locator).isDisplayed();
    }
}