package com.bankbot.tests;

import com.bankbot.pages.LoginPage;
import com.bankbot.pages.NewCustomerPage;
import com.bankbot.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CustomerTest extends BaseTest {

    @Test
    public void verifyCustomerCreation() {

        // Login
        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.login(
                ConfigReader.getProperty("username"),
                ConfigReader.getProperty("password")
        );

        // Customer Page
        NewCustomerPage customerPage =
                new NewCustomerPage(driver);

        // Generate Dynamic Email
        String email =
                "bank" + System.currentTimeMillis()
                        + "@gmail.com";

        // Create Customer
        customerPage.createNewCustomer(
                "Ramana",
                "10-10-1998",
                "Salem Main Road",
                "Salem",
                "Tamil Nadu",
                "636007",
                "9876543210",
                email,
                "test123"
        );

        // Validation
        Assert.assertTrue(
                customerPage.isCustomerCreated(),
                "Customer creation failed!"
        );
    }
}