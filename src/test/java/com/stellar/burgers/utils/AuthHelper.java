package com.stellar.burgers.utils;

import com.stellar.burgers.config.AppConfig;
import com.stellar.burgers.pages.MainPage;
import com.stellar.burgers.pages.ProfilePage;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class AuthHelper {
    private WebDriver driver;
    private MainPage mainPage;
    private ProfilePage profilePage;
    private WebDriverWait wait;

    public AuthHelper(WebDriver driver, MainPage mainPage, ProfilePage profilePage) {
        this.driver = driver;
        this.mainPage = mainPage;
        this.profilePage = profilePage;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Проверка авторизации пользователя")
    public boolean isUserLoggedIn() {
        driver.get(AppConfig.BASE_URL);
        return mainPage.isMainPageLoaded();
    }

    @Step("Выход из системы при необходимости")
    public void logoutIfNeeded() {
        if (isUserLoggedIn()) {
            mainPage.clickPersonalAccountButton();
            wait.until(ExpectedConditions.urlContains("/account/profile"));
            driver.get(AppConfig.BASE_URL);
        }
    }

    @Step("Очистка данных браузера")
    public void clearBrowserData() {
        driver.manage().deleteAllCookies();
        driver.get(AppConfig.BASE_URL);
    }
}