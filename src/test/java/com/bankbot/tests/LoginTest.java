package com.bankbot.tests;

import com.bankbot.pages.LoginPage;
import com.bankbot.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void verifyValidLogin() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login(
                ConfigReader.getProperty("username"),
                ConfigReader.getProperty("password")
        );

        Assert.assertTrue(
                loginPage.isLogoutLinkDisplayed(),
                "Valid Login Failed!"
        );
    }

    @Test
    public void verifyInvalidLogin() {

        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.login(
                "invalidUser",
                "invalidPassword"
        );

        try {

            String alertText =
                    loginPage.getAlertText();

            Assert.assertTrue(
                    alertText.contains(
                            "User or Password"
                    )
            );

            loginPage.acceptAlert();

        } catch (Exception e) {

            Assert.assertTrue(
                    loginPage.getPageTitle()
                            .contains("Guru99")
            );
        }
    }

    @Test
    public void verifyBlankLogin() {

        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.login("", "");

        try {

            String alertText =
                    loginPage.getAlertText();

            System.out.println(
                    "ALERT MESSAGE: "
                            + alertText
            );

            Assert.assertTrue(
                    alertText.contains("User or Password")
            );

            loginPage.acceptAlert();

        } catch (Exception e) {

            Assert.assertTrue(
                    loginPage.getPageTitle()
                            .contains("Guru99 Bank")
            );
        }
    }

    @Test
    public void verifyLogout() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login(
                ConfigReader.getProperty("username"),
                ConfigReader.getProperty("password")
        );

        loginPage.clickLogout();

        loginPage.acceptAlert();

        Assert.assertTrue(
                loginPage.getPageTitle().contains("Guru99 Bank"),
                "Logout failed!"
        );
    }
}