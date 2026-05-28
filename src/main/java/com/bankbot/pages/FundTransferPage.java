package com.bankbot.pages;

import com.bankbot.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FundTransferPage extends BasePage {

    public FundTransferPage(WebDriver driver) {

        super(driver);
    }

    // Navigation
    private final By fundTransferLink =
            By.linkText("Fund Transfer");

    // Form Locators
    private final By payerAccountField =
            By.name("payersaccount");

    private final By payeeAccountField =
            By.name("payeeaccount");

    private final By amountField =
            By.name("ammount");

    private final By descriptionField =
            By.name("desc");

    private final By submitButton =
            By.name("AccSubmit");

    // Success Message
    private final By successMessage =
            By.xpath("//p[@class='heading3']");

    // Actions

    public void clickFundTransfer() {

        click(fundTransferLink);
    }

    public void enterPayerAccount(String payerAccount) {

        type(payerAccountField, payerAccount);
    }

    public void enterPayeeAccount(String payeeAccount) {

        type(payeeAccountField, payeeAccount);
    }

    public void enterAmount(String amount) {

        type(amountField, amount);
    }

    public void enterDescription(String description) {

        type(descriptionField, description);
    }

    public void clickSubmit() {

        click(submitButton);
    }

    // Complete Transfer
    public void performFundTransfer(
            String payerAccount,
            String payeeAccount,
            String amount,
            String description) {

        clickFundTransfer();

        enterPayerAccount(payerAccount);

        enterPayeeAccount(payeeAccount);

        enterAmount(amount);

        enterDescription(description);

        clickSubmit();
    }

    // Validation
    public boolean isTransferSuccessful() {

        return getText(successMessage)
                .contains("Fund Transfer Details");
    }
}