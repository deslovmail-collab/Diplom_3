package com.stellar.burgers.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ForgotPasswordPage extends BasePage {

    public ForgotPasswordPage(WebDriver driver) {
        super(driver);
    }

    // Локаторы для страницы восстановления пароля
    @FindBy(xpath = "//label[text()='Email']/following::input[1]")
    private WebElement emailField;

    @FindBy(xpath = "//button[text()='Восстановить']")
    private WebElement restoreButton;

    @FindBy(xpath = "//a[text()='Войти']")
    private WebElement loginLink;

    @FindBy(xpath = "//h2[contains(text(),'Восстановление пароля')]")
    private WebElement forgotPasswordHeader;

    // Методы
    public void setEmail(String email) {
        waitAndSendKeys(emailField, email);
    }

    public void clickRestoreButton() {
        waitAndClick(restoreButton);
    }

    public void clickLoginLink() {
        waitAndClick(loginLink);
    }

    public boolean isForgotPasswordPageLoaded() {
        return isElementVisible(forgotPasswordHeader);
    }
}