package com.stellar.burgers.pages;

import io.qameta.allure.Step;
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
    @Step("Ввод email: {email}")
    public void setEmail(String email) {
        waitAndSendKeys(emailField, email);
    }

    @Step("Клик по кнопке 'Восстановить'")
    public void clickRestoreButton() {
        waitAndClick(restoreButton);
    }

    @Step("Клик по ссылке 'Войти'")
    public void clickLoginLink() {
        waitAndClick(loginLink);
    }

    @Step("Проверка загрузки страницы восстановления пароля")
    public boolean isForgotPasswordPageLoaded() {
        return isElementVisible(forgotPasswordHeader);
    }
}