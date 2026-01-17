package com.stellar.burgers.utils;

import com.stellar.burgers.pages.MainPage;
import com.stellar.burgers.pages.ProfilePage;
import org.openqa.selenium.WebDriver;

public class AuthHelper {
    private WebDriver driver;
    private MainPage mainPage;
    private ProfilePage profilePage;

    public AuthHelper(WebDriver driver, MainPage mainPage, ProfilePage profilePage) {
        this.driver = driver;
        this.mainPage = mainPage;
        this.profilePage = profilePage;
    }

    public boolean isUserLoggedIn() {
        driver.get("https://stellarburgers.education-services.ru");
        return mainPage.isMainPageLoaded();
    }

    public void logoutIfNeeded() {
        if (isUserLoggedIn()) {
            mainPage.clickPersonalAccountButton();
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            driver.get("https://stellarburgers.education-services.ru");
        }
    }

    public void clearBrowserData() {
        driver.manage().deleteAllCookies();
        driver.get("https://stellarburgers.education-services.ru");
    }
}