package com.stellar.burgers;

import com.stellar.burgers.pages.*;
import com.stellar.burgers.utils.AuthHelper;
import com.stellar.burgers.utils.BrowserFactory;
import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.WebDriver;

public class BaseTest {
    protected WebDriver driver;
    protected MainPage mainPage;
    protected LoginPage loginPage;
    protected RegisterPage registerPage;
    protected ForgotPasswordPage forgotPasswordPage;
    protected ProfilePage profilePage;
    protected AuthHelper authHelper;

    protected final String BASE_URL = "https://stellarburgers.education-services.ru";

    @Before
    public void setUp() {
        driver = BrowserFactory.createChromeDriver();

        initializePages();
        authHelper = new AuthHelper(driver, mainPage, profilePage);

        // Очищаем состояние перед каждым тестом
        authHelper.clearBrowserData();
        driver.get(BASE_URL);
    }

    private void initializePages() {
        mainPage = new MainPage(driver);
        loginPage = new LoginPage(driver);
        registerPage = new RegisterPage(driver);
        forgotPasswordPage = new ForgotPasswordPage(driver);
        profilePage = new ProfilePage(driver);
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    // Хелпер методы для тестов
    protected void ensureLoggedOut() {
        authHelper.clearBrowserData();
        driver.get(BASE_URL);
    }

    protected void registerTestUser(String name, String email, String password) {
        ensureLoggedOut();
        mainPage.clickLoginButton();
        loginPage.clickRegisterLink();
        registerPage.register(name, email, password);
    }
}