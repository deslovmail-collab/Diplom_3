package com.stellar.burgers.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    // Локаторы для страницы входа
    @FindBy(xpath = "//label[text()='Email']/following::input[1]")
    private WebElement emailField;

    @FindBy(xpath = "//label[text()='Пароль']/following::input[1]")
    private WebElement passwordField;

    @FindBy(xpath = "//button[text()='Войти']")
    private WebElement loginButton;

    @FindBy(xpath = "//a[text()='Зарегистрироваться']")
    private WebElement registerLink;

    @FindBy(xpath = "//a[text()='Восстановить пароль']")
    private WebElement forgotPasswordLink;

    @FindBy(xpath = "//h2[text()='Вход']")
    private WebElement loginHeader;

    @FindBy(xpath = "//p[contains(@class,'input__error')]")
    private WebElement errorMessage;

    // Методы
    @Step("Ввод email: {email}")
    public void setEmail(String email) {
        waitAndSendKeys(emailField, email);
    }

    @Step("Ввод пароля")
    public void setPassword(String password) {
        waitAndSendKeys(passwordField, password);
    }

    @Step("Клик по кнопке 'Войти'")
    public void clickLoginButton() {
        waitAndClick(loginButton);
    }

    @Step("Клик по ссылке 'Зарегистрироваться'")
    public void clickRegisterLink() {
        waitAndClick(registerLink);
    }

    @Step("Клик по ссылке 'Восстановить пароль'")
    public void clickForgotPasswordLink() {
        waitAndClick(forgotPasswordLink);
    }

    @Step("Авторизация с email: {email}")
    public void login(String email, String password) {
        setEmail(email);
        setPassword(password);
        clickLoginButton();
    }

    @Step("Проверка загрузки страницы входа")
    public boolean isLoginPageLoaded() {
        return isElementVisible(loginHeader);
    }

    @Step("Получение текста ошибки")
    public String getErrorMessage() {
        if (isErrorDisplayed()) {
            return waitAndGetText(errorMessage);
        }
        return "";
    }

    @Step("Проверка отображения ошибки")
    public boolean isErrorDisplayed() {
        return isElementVisibleWithTimeout(errorMessage, 3);
    }

    @Step("Проверка, что текущий URL содержит {urlPart}")
    public boolean isUrlContains(String urlPart) {
        return getCurrentUrl().contains(urlPart);
    }
}