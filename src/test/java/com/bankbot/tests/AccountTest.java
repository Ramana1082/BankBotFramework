package com.bankbot.tests;

import com.bankbot.pages.LoginPage;
import com.bankbot.pages.NewAccountPage;
import com.bankbot.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AccountTest extends BaseTest {

    @Test
    public void verifyAccountCreation() {

        // Login
        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.login(
                ConfigReader.getProperty("username"),
                ConfigReader.getProperty("password")
        );

        // Account Page
        NewAccountPage accountPage =
                new NewAccountPage(driver);

        // IMPORTANT:
        // Replace with valid customer ID
        String customerId = "80928";

        // Create Account
        accountPage.createNewAccount(
                customerId,
                "Savings",
                "5000"
        );

        // Validation
        Assert.assertTrue(
                accountPage.isAccountCreated(),
                "Account creation failed!"
        );
    }
}