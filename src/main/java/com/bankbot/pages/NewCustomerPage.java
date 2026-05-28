package com.bankbot.pages;

import com.bankbot.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class NewCustomerPage extends BasePage {

    public NewCustomerPage(WebDriver driver) {

        super(driver);
    }

    // Navigation
    private final By newCustomerLink =
            By.linkText("New Customer");

    // Customer Form Locators
    private final By customerNameField =
            By.name("name");

    private final By maleGenderRadio =
            By.xpath("//input[@value='m']");

    private final By femaleGenderRadio =
            By.xpath("//input[@value='f']");

    private final By dobField =
            By.name("dob");

    private final By addressField =
            By.name("addr");

    private final By cityField =
            By.name("city");

    private final By stateField =
            By.name("state");

    private final By pinField =
            By.name("pinno");

    private final By mobileField =
            By.name("telephoneno");

    private final By emailField =
            By.name("emailid");

    private final By passwordField =
            By.name("password");

    private final By submitButton =
            By.name("sub");

    // Success Message
    private final By successMessage =
            By.xpath("//p[@class='heading3']");

    // Actions

    public void clickNewCustomer() {

        click(newCustomerLink);
    }

    public void enterCustomerName(String customerName) {

        type(customerNameField, customerName);
    }

    public void selectMaleGender() {

        click(maleGenderRadio);
    }

    public void selectFemaleGender() {

        click(femaleGenderRadio);
    }

    public void enterDateOfBirth(String dob) {

        type(dobField, dob);
    }

    public void enterAddress(String address) {

        type(addressField, address);
    }

    public void enterCity(String city) {

        type(cityField, city);
    }

    public void enterState(String state) {

        type(stateField, state);
    }

    public void enterPin(String pin) {

        type(pinField, pin);
    }

    public void enterMobileNumber(String mobile) {

        type(mobileField, mobile);
    }

    public void enterEmail(String email) {

        type(emailField, email);
    }

    public void enterPassword(String password) {

        type(passwordField, password);
    }

    public void clickSubmit() {

        click(submitButton);
    }

    // Complete Customer Creation
    public void createNewCustomer(
            String customerName,
            String dob,
            String address,
            String city,
            String state,
            String pin,
            String mobile,
            String email,
            String password) {

        clickNewCustomer();

        enterCustomerName(customerName);

        selectMaleGender();

        enterDateOfBirth(dob);

        enterAddress(address);

        enterCity(city);

        enterState(state);

        enterPin(pin);

        enterMobileNumber(mobile);

        enterEmail(email);

        enterPassword(password);

        clickSubmit();
    }

    // Validation
    public boolean isCustomerCreated() {

        return getText(successMessage)
                .contains("Customer Registered Successfully");
    }
}