package com.stellar.burgers.tests;

import com.stellar.burgers.BaseTest;
import io.qameta.allure.Description;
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
        // Создаем тестового пользователя через API
        createUserViaApi();
    }

    @Test
    @DisplayName("Авторизация пользователя из разных мест приложения")
    @Description("Тест проверяет возможность авторизации с главной страницы, из личного кабинета, со страницы регистрации и восстановления пароля")
    public void testLoginFromDifferentLocations() {
        ensureLoggedOut();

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
                wait.until(d -> driver.getCurrentUrl().contains("/register"));
                registerPage.clickLoginLink();
                break;
            case "forgot_password_form":
                mainPage.clickLoginButton();
                loginPage.clickForgotPasswordLink();
                wait.until(d -> driver.getCurrentUrl().contains("/forgot-password"));
                forgotPasswordPage.clickLoginLink();
                break;
        }

        // Ожидаем загрузки страницы входа
        wait.until(d -> driver.getCurrentUrl().contains("/login"));

        // Проверка, что страница входа открыта
        assertTrue("Страница входа не загружена",
                loginPage.isLoginPageLoaded());

        // Выполнение входа
        loginPage.login(testEmail, testPassword);

        // Ожидаем перенаправления на главную страницу
        wait.until(d -> driver.getCurrentUrl().equals(BASE_URL + "/"));

        // Проверка успешного входа
        assertTrue("После входа не произошло перенаправление на главную страницу",
                mainPage.isMainPageLoaded());
    }
}