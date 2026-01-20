package com.stellar.burgers.tests;

import com.stellar.burgers.BaseTest;
import com.stellar.burgers.utils.TestDataGenerator;
import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertFalse;

public class RegistrationTest extends BaseTest {

    @Test
    @DisplayName("Успешная регистрация пользователя")
    @Description("Тест проверяет успешную регистрацию нового пользователя")
    public void testSuccessfulRegistration() {
        ensureLoggedOut();

        // Переходим на страницу регистрации
        mainPage.clickLoginButton();
        loginPage.clickRegisterLink();

        // Ожидаем загрузки страницы регистрации
        wait.until(d -> driver.getCurrentUrl().contains("/register"));

        // Проверка, что страница регистрации открыта
        assertTrue("Страница регистрации не загружена",
                registerPage.isRegisterPageLoaded());

        // Регистрация
        registerPage.register(testName, testEmail, testPassword);

        // Ожидаем перенаправления на страницу входа
        wait.until(d -> driver.getCurrentUrl().contains("/login"));

        // Проверка успешной регистрации
        assertTrue("После регистрации не произошло перенаправление на страницу входа",
                loginPage.isLoginPageLoaded());

        // Удаляем созданного пользователя через API
        loginUserViaApi();
        deleteUserViaApi();
    }

    @Test
    @DisplayName("Регистрация с некорректным паролем")
    @Description("Тест проверяет валидацию пароля при регистрации")
    public void testRegistrationWithInvalidPassword() {
        ensureLoggedOut();

        String invalidPassword = TestDataGenerator.generateInvalidPassword();

        // Переходим на страницу регистрации
        mainPage.clickLoginButton();
        loginPage.clickRegisterLink();

        // Ожидаем загрузки страницы регистрации
        wait.until(d -> driver.getCurrentUrl().contains("/register"));

        // Проверка, что страница регистрации открыта
        assertTrue("Страница регистрации не загружена",
                registerPage.isRegisterPageLoaded());

        // Заполняем форму с некорректным паролем
        registerPage.setName(testName);
        registerPage.setEmail(testEmail);
        registerPage.setPassword(invalidPassword);

        // Нажимаем кнопку регистрации
        registerPage.clickRegisterButton();

        // Проверка, что ошибка отображается
        wait.until(d -> registerPage.isPasswordErrorDisplayed());

        assertTrue("Ошибка для некорректного пароля не отображается",
                registerPage.isPasswordErrorDisplayed());
        assertFalse("Сообщение об ошибке пустое",
                registerPage.getErrorMessage().isEmpty());
    }
}