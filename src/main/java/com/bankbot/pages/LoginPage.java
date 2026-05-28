package com.bankbot.pages;

import com.bankbot.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver) {

        super(driver);
    }

    // Locators
    private final By userIdField = By.name("uid");

    private final By passwordField = By.name("password");

    private final By loginButton = By.name("btnLogin");

    private final By logoutLink = By.linkText("Log out");

    // Actions
    public void enterUserId(String userId) {

        type(userIdField, userId);
    }

    public void enterPassword(String password) {

        type(passwordField, password);
    }

    public void clickLogin() {

        click(loginButton);
    }

    public void login(String userId, String password) {

        enterUserId(userId);

        enterPassword(password);

        clickLogin();
    }

    public boolean isLogoutLinkDisplayed() {

        return isDisplayed(logoutLink);
    }

    public void clickLogout() {

        click(logoutLink);
    }

    public String getPageTitle() {

        return driver.getTitle();
    }

    public String getAlertText() {

        return driver.switchTo().alert().getText();
    }

    public void acceptAlert() {

        driver.switchTo().alert().accept();
    }
}