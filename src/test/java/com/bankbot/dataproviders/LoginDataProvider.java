package com.bankbot.dataproviders;

import org.testng.annotations.DataProvider;

public class LoginDataProvider {

    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {

        return new Object[][]{

                {"validUser", "validPassword"},

                {"invalidUser", "invalidPassword"},

                {"", ""}

        };
    }
}