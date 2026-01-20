package com.stellar.burgers;

import com.stellar.burgers.api.UserApiClient;
import com.stellar.burgers.pages.*;
import com.stellar.burgers.utils.AuthHelper;
import com.stellar.burgers.utils.BrowserFactory;
import com.stellar.burgers.utils.TestDataGenerator;
import io.restassured.response.Response;
import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class BaseTest {
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected MainPage mainPage;
    protected LoginPage loginPage;
    protected RegisterPage registerPage;
    protected ForgotPasswordPage forgotPasswordPage;
    protected ProfilePage profilePage;
    protected AuthHelper authHelper;
    protected UserApiClient userApiClient;

    protected String testEmail;
    protected String testPassword;
    protected String testName;
    protected String accessToken;

    protected final String BASE_URL = "https://stellarburgers.education-services.ru";
    protected final String LOGIN_URL = BASE_URL + "/login";
    protected final String REGISTER_URL = BASE_URL + "/register";
    protected final String FORGOT_PASSWORD_URL = BASE_URL + "/forgot-password";
    protected final String PROFILE_URL = BASE_URL + "/account/profile";

    @Before
    public void setUp() {
        driver = BrowserFactory.createChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        userApiClient = new UserApiClient();

        initializePages();
        authHelper = new AuthHelper(driver, mainPage, profilePage);

        // Генерируем тестовые данные
        testName = TestDataGenerator.generateName();
        testEmail = TestDataGenerator.generateEmail();
        testPassword = TestDataGenerator.generatePassword(8);

        // Очищаем состояние перед каждым тестом
        authHelper.clearBrowserData();
        driver.get(BASE_URL);
    }

    @After
    public void tearDown() {
        // Удаляем тестового пользователя через API, если он был создан
        if (accessToken != null && !accessToken.isEmpty()) {
            userApiClient.deleteUser(accessToken);
        }

        if (driver != null) {
            driver.quit();
        }
    }

    private void initializePages() {
        mainPage = new MainPage(driver);
        loginPage = new LoginPage(driver);
        registerPage = new RegisterPage(driver);
        forgotPasswordPage = new ForgotPasswordPage(driver);
        profilePage = new ProfilePage(driver);
    }

    // Хелпер методы для тестов
    protected void ensureLoggedOut() {
        authHelper.clearBrowserData();
        driver.get(BASE_URL);
    }

    protected void createUserViaApi() {
        Response response = userApiClient.createUser(testEmail, testPassword, testName);
        if (response.statusCode() == 200) {
            accessToken = response.path("accessToken");
        }
    }

    protected void loginUserViaApi() {
        Response response = userApiClient.loginUser(testEmail, testPassword);
        if (response.statusCode() == 200) {
            accessToken = response.path("accessToken");
        }
    }

    protected void deleteUserViaApi() {
        if (accessToken != null && !accessToken.isEmpty()) {
            userApiClient.deleteUser(accessToken);
            accessToken = null;
        }
    }
}