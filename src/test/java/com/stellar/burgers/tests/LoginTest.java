package com.stellar.burgers.tests;

import com.stellar.burgers.BaseTest;
import com.stellar.burgers.utils.TestDataGenerator;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.Arrays;
import java.util.Collection;
import static org.junit.Assert.assertTrue;

@RunWith(Parameterized.class)
public class LoginTest extends BaseTest {

    private String testEmail;
    private final String testPassword = "TestPassword123";
    private final String loginMethod;

    public LoginTest(String loginMethod) {
        this.loginMethod = loginMethod;
    }

    @Parameterized.Parameters(name = "Login from {0}")
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][] {
                {"main_page_button"},
                {"personal_account_button"},
                {"registration_form"},
                {"forgot_password_form"}
        });
    }

    @Before
    public void setUpTest() {
        // Генерируем уникальные данные для этого запуска
        testEmail = "testuser_" + System.currentTimeMillis() + "@example.com";
        String name = "TestUser";
        registerTestUser(name, testEmail, testPassword);
    }

    @Test
    public void testLoginFromDifferentLocations() {
        ensureLoggedOut();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        switch (loginMethod) {
            case "main_page_button":
                mainPage.clickLoginButton();
                break;
            case "personal_account_button":
                mainPage.clickPersonalAccountButton();
                break;
            case "registration_form":
                mainPage.clickLoginButton();
                loginPage.clickRegisterLink();
                wait.until(ExpectedConditions.urlContains("/register"));
                registerPage.clickLoginLink();
                break;
            case "forgot_password_form":
                mainPage.clickLoginButton();
                loginPage.clickForgotPasswordLink();
                wait.until(ExpectedConditions.urlContains("/forgot-password"));
                forgotPasswordPage.clickLoginLink();
                break;
        }

        // Ожидаем загрузки страницы входа
        wait.until(ExpectedConditions.urlContains("/login"));

        // Проверка, что страница входа открыта
        assertTrue("Страница входа не загружена",
                loginPage.isLoginPageLoaded());

        // Выполнение входа
        loginPage.login(testEmail, testPassword);

        // Ожидаем перенаправления на главную страницу
        wait.until(ExpectedConditions.urlToBe("https://stellarburgers.education-services.ru/"));

        // Проверка успешного входа
        assertTrue("После входа не произошло перенаправление на главную страницу",
                mainPage.isMainPageLoaded());
    }
}