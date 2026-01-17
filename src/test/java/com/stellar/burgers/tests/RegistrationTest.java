package com.stellar.burgers.tests;

import com.stellar.burgers.BaseTest;
import com.stellar.burgers.utils.TestDataGenerator;
import org.junit.Test;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertFalse;

public class RegistrationTest extends BaseTest {

    @Test
    public void testSuccessfulRegistration() {
        ensureLoggedOut();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Генерация тестовых данных
        String name = TestDataGenerator.generateName();
        String email = TestDataGenerator.generateEmail();
        String password = TestDataGenerator.generatePassword(8);

        // Переходим на страницу регистрации
        mainPage.clickLoginButton();
        loginPage.clickRegisterLink();

        // Ожидаем загрузки страницы регистрации
        wait.until(ExpectedConditions.urlContains("/register"));

        // Проверка, что страница регистрации открыта
        assertTrue("Страница регистрации не загружена",
                registerPage.isRegisterPageLoaded());

        // Регистрация
        registerPage.register(name, email, password);

        // Ожидаем перенаправления на страницу входа
        wait.until(ExpectedConditions.urlContains("/login"));

        // Проверка успешной регистрации
        assertTrue("После регистрации не произошло перенаправление на страницу входа",
                loginPage.isLoginPageLoaded());
    }

    @Test
    public void testRegistrationWithInvalidPassword() {
        ensureLoggedOut();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Генерация тестовых данных
        String name = TestDataGenerator.generateName();
        String email = TestDataGenerator.generateEmail();
        String invalidPassword = TestDataGenerator.generateInvalidPassword();

        // Переходим на страницу регистрации
        mainPage.clickLoginButton();
        loginPage.clickRegisterLink();

        // Ожидаем загрузки страницы регистрации
        wait.until(ExpectedConditions.urlContains("/register"));

        // Проверка, что страница регистрации открыта
        assertTrue("Страница регистрации не загружена",
                registerPage.isRegisterPageLoaded());

        // Заполняем форму с некорректным паролем
        registerPage.setName(name);
        registerPage.setEmail(email);
        registerPage.setPassword(invalidPassword);

        // Нажимаем кнопку регистрации
        registerPage.clickRegisterButton();

        // Ждем возможной валидации
        wait.until(ExpectedConditions.urlContains("/register"));

        // Проверка, что ошибка отображается
        wait.until(d -> registerPage.isPasswordErrorDisplayed());

        assertTrue("Ошибка для некорректного пароля не отображается",
                registerPage.isPasswordErrorDisplayed());
        assertFalse("Сообщение об ошибке пустое",
                registerPage.getErrorMessage().isEmpty());
    }
}