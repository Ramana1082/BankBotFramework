package com.bankbot.tests;

import com.bankbot.pages.FundTransferPage;
import com.bankbot.pages.LoginPage;
import com.bankbot.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FundTransferTest extends BaseTest {

    @Test
    public void verifyFundTransfer() {

        // Login
        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.login(
                ConfigReader.getProperty("username"),
                ConfigReader.getProperty("password")
        );

        // Fund Transfer Page
        FundTransferPage fundTransferPage =
                new FundTransferPage(driver);

        // IMPORTANT:
        // Replace with valid account numbers
        String payerAccount = "182483";

        String payeeAccount = "182485";

        // Perform Transfer
        fundTransferPage.performFundTransfer(
                payerAccount,
                payeeAccount,
                "1000",
                "Test Transfer"
        );

        // Validation
        Assert.assertTrue(
                fundTransferPage.isTransferSuccessful(),
                "Fund transfer failed!"
        );
    }
}