package com.bankbot.pages;

import com.bankbot.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class NewAccountPage extends BasePage {

    public NewAccountPage(WebDriver driver) {

        super(driver);
    }

    // Navigation
    private final By newAccountLink =
            By.linkText("New Account");

    // Form Locators
    private final By customerIdField =
            By.name("cusid");

    private final By accountTypeDropdown =
            By.name("selaccount");

    private final By initialDepositField =
            By.name("inideposit");

    private final By submitButton =
            By.name("button2");

    // Success Message
    private final By successMessage =
            By.xpath("//p[@class='heading3']");

    // Actions

    public void clickNewAccount() {

        click(newAccountLink);
    }

    public void enterCustomerId(String customerId) {

        type(customerIdField, customerId);
    }

    public void selectAccountType(String accountType) {

        Select select =
                new Select(waitForVisibility(accountTypeDropdown));

        select.selectByVisibleText(accountType);
    }

    public void enterInitialDeposit(String amount) {

        type(initialDepositField, amount);
    }

    public void clickSubmit() {

        click(submitButton);
    }

    // Complete Account Creation
    public void createNewAccount(
            String customerId,
            String accountType,
            String initialDeposit) {

        clickNewAccount();

        enterCustomerId(customerId);

        selectAccountType(accountType);

        enterInitialDeposit(initialDeposit);

        clickSubmit();
    }

    // Validation
    public boolean isAccountCreated() {

        return getText(successMessage)
                .contains("Account Generated Successfully");
    }
}