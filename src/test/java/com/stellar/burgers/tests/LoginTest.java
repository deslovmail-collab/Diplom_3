package com.stellar.burgers.tests;

import com.stellar.burgers.BaseTest;
import com.stellar.burgers.config.AppConfig;
import io.qameta.allure.Description;
import io.qameta.allure.Step;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import java.util.Arrays;
import java.util.Collection;
import static org.junit.Assert.assertTrue;

@RunWith(Parameterized.class)
public class LoginTest extends BaseTest {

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
        createUserViaApi();
    }

    @Test
    @DisplayName("Авторизация пользователя из разных мест приложения")
    @Description("Тест проверяет возможность авторизации с главной страницы, из личного кабинета, со страницы регистрации и восстановления пароля")
    public void testLoginFromDifferentLocations() {
        ensureLoggedOut();
        navigateToLoginPageBasedOnMethod();
        verifyLoginPageLoaded();
        performLogin();
        verifySuccessfulLogin();
    }

    @Step("Навигация на страницу входа из места: {loginMethod}")
    private void navigateToLoginPageBasedOnMethod() {
        switch (loginMethod) {
            case "main_page_button":
                mainPage.clickLoginButton();
                break;
            case "personal_account_button":
                mainPage.clickPersonalAccountButton();
                break;
            case "registration_form":
                navigateThroughRegistrationForm();
                break;
            case "forgot_password_form":
                navigateThroughForgotPasswordForm();
                break;
        }
    }

    @Step("Навигация через форму регистрации")
    private void navigateThroughRegistrationForm() {
        mainPage.clickLoginButton();
        loginPage.clickRegisterLink();
        registerPage.waitForUrlContains("/register");
        registerPage.clickLoginLink();
    }

    @Step("Навигация через форму восстановления пароля")
    private void navigateThroughForgotPasswordForm() {
        mainPage.clickLoginButton();
        loginPage.clickForgotPasswordLink();
        forgotPasswordPage.waitForUrlContains("/forgot-password");
        forgotPasswordPage.clickLoginLink();
    }

    @Step("Проверка загрузки страницы входа")
    private void verifyLoginPageLoaded() {
        loginPage.waitForUrlContains("/login");
        assertTrue("Страница входа не загружена",
                loginPage.isLoginPageLoaded());
    }

    @Step("Выполнение входа с email: {testEmail}")
    private void performLogin() {
        loginPage.login(testEmail, testPassword);
    }

    @Step("Проверка успешного входа")
    private void verifySuccessfulLogin() {
        mainPage.waitForUrlToBe(AppConfig.BASE_URL + "/");
        assertTrue("После входа не произошло перенаправление на главную страницу",
                mainPage.isMainPageLoaded());
    }
}