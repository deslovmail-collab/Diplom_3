package com.stellar.burgers.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.TimeoutException;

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
    public void setEmail(String email) {
        waitAndSendKeys(emailField, email);
    }

    public void setPassword(String password) {
        waitAndSendKeys(passwordField, password);
    }

    public void clickLoginButton() {
        waitAndClick(loginButton);
    }

    public void clickRegisterLink() {
        waitAndClick(registerLink);
    }

    public void clickForgotPasswordLink() {
        waitAndClick(forgotPasswordLink);
    }

    public void login(String email, String password) {
        setEmail(email);
        setPassword(password);
        clickLoginButton();
    }

    public boolean isLoginPageLoaded() {
        return isElementVisible(loginHeader);
    }

    public String getErrorMessage() {
        if (isErrorDisplayed()) {
            return waitAndGetText(errorMessage);
        }
        return "";
    }

    public boolean isErrorDisplayed() {
        return isElementVisibleWithTimeout(errorMessage, 3);
    }
}