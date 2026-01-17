package com.stellar.burgers.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import io.qameta.allure.Step;

public class ProfilePage extends BasePage {

    public ProfilePage(WebDriver driver) {
        super(driver);
    }

    // Элементы личного кабинета
    @FindBy(xpath = "//a[contains(text(),'Профиль')]")
    private WebElement profileTab;

    @FindBy(xpath = "//a[contains(text(),'История заказов')]")
    private WebElement orderHistoryTab;

    @FindBy(xpath = "//button[contains(text(),'Выход')]")
    private WebElement logoutButton;

    @FindBy(xpath = "//p[contains(text(),'В этом разделе вы можете изменить свои персональные данные')]")
    private WebElement profileDescription;

    @FindBy(xpath = "//a[contains(text(),'Конструктор')]")
    private WebElement constructorLink;

    @FindBy(xpath = "//div[contains(@class,'header__logo')]")
    private WebElement logo;

    // Методы
    @Step("Клик по кнопке 'Выход'")
    public void clickLogoutButton() {
        waitAndClick(logoutButton);
    }

    @Step("Клик по ссылке 'Конструктор'")
    public void clickConstructorLink() {
        waitAndClick(constructorLink);
    }

    @Step("Клик по логотипу")
    public void clickLogo() {
        waitAndClick(logo);
    }

    @Step("Проверка, что страница профиля загружена")
    public boolean isProfilePageLoaded() {
        return isElementVisible(profileDescription);
    }
}