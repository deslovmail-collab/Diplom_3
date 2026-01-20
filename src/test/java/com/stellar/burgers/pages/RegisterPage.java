package com.stellar.burgers.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegisterPage extends BasePage {

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    // Локаторы для страницы регистрации
    @FindBy(xpath = "//label[text()='Имя']/following::input[1]")
    private WebElement nameField;

    @FindBy(xpath = "//label[text()='Email']/following::input[1]")
    private WebElement emailField;

    @FindBy(xpath = "//label[text()='Пароль']/following::input[1]")
    private WebElement passwordField;

    @FindBy(xpath = "//button[text()='Зарегистрироваться']")
    private WebElement registerButton;

    @FindBy(xpath = "//a[text()='Войти']")
    private WebElement loginLink;

    @FindBy(xpath = "//h2[text()='Регистрация']")
    private WebElement registerHeader;

    @FindBy(xpath = "//p[contains(@class,'input__error')]")
    private WebElement errorMessage;

    // Методы
    @Step("Ввод имени: {name}")
    public void setName(String name) {
        waitAndSendKeys(nameField, name);
    }

    @Step("Ввод email: {email}")
    public void setEmail(String email) {
        waitAndSendKeys(emailField, email);
    }

    @Step("Ввод пароля")
    public void setPassword(String password) {
        waitAndSendKeys(passwordField, password);
    }

    @Step("Клик по кнопке 'Зарегистрироваться'")
    public void clickRegisterButton() {
        waitAndClick(registerButton);
    }

    @Step("Клик по ссылке 'Войти'")
    public void clickLoginLink() {
        waitAndClick(loginLink);
    }

    @Step("Регистрация пользователя с именем: {name}, email: {email}")
    public void register(String name, String email, String password) {
        setName(name);
        setEmail(email);
        setPassword(password);
        clickRegisterButton();
    }

    @Step("Проверка загрузки страницы регистрации")
    public boolean isRegisterPageLoaded() {
        return isElementVisible(registerHeader);
    }

    @Step("Получение текста ошибки")
    public String getErrorMessage() {
        if (isPasswordErrorDisplayed()) {
            return waitAndGetText(errorMessage);
        }
        return "";
    }

    @Step("Проверка отображения ошибки пароля")
    public boolean isPasswordErrorDisplayed() {
        return isElementVisibleWithTimeout(errorMessage, 3);
    }
}