package com.stellar.burgers.tests;

import com.stellar.burgers.BaseTest;
import com.stellar.burgers.utils.TestDataGenerator;
import io.qameta.allure.Description;
import io.qameta.allure.Step;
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
        navigateToRegistrationPage();
        verifyRegistrationPageLoaded();
        performRegistration();
        verifyRedirectToLoginPage();
        cleanupTestUser();
    }

    @Test
    @DisplayName("Регистрация с некорректным паролем")
    @Description("Тест проверяет валидацию пароля при регистрации")
    public void testRegistrationWithInvalidPassword() {
        ensureLoggedOut();
        String invalidPassword = TestDataGenerator.generateInvalidPassword();
        navigateToRegistrationPage();
        verifyRegistrationPageLoaded();
        fillRegistrationFormWithInvalidPassword(invalidPassword);
        submitRegistrationForm();
        verifyPasswordErrorDisplayed();
    }

    @Step("Переход на страницу регистрации")
    private void navigateToRegistrationPage() {
        mainPage.clickLoginButton();
        loginPage.clickRegisterLink();
        registerPage.waitForUrlContains("/register");
    }

    @Step("Проверка загрузки страницы регистрации")
    private void verifyRegistrationPageLoaded() {
        assertTrue("Страница регистрации не загружена",
                registerPage.isRegisterPageLoaded());
    }

    @Step("Выполнение регистрации пользователя")
    private void performRegistration() {
        registerPage.register(testName, testEmail, testPassword);
    }

    @Step("Проверка перенаправления на страницу входа")
    private void verifyRedirectToLoginPage() {
        loginPage.waitForUrlContains("/login");
        assertTrue("После регистрации не произошло перенаправление на страницу входа",
                loginPage.isLoginPageLoaded());
    }

    @Step("Очистка тестового пользователя")
    private void cleanupTestUser() {
        loginUserViaApi();
        deleteUserViaApi();
    }

    @Step("Заполнение формы регистрации с некорректным паролем")
    private void fillRegistrationFormWithInvalidPassword(String invalidPassword) {
        registerPage.setName(testName);
        registerPage.setEmail(testEmail);
        registerPage.setPassword(invalidPassword);
    }

    @Step("Отправка формы регистрации")
    private void submitRegistrationForm() {
        registerPage.clickRegisterButton();
    }

    @Step("Проверка отображения ошибки пароля")
    private void verifyPasswordErrorDisplayed() {
        assertTrue("Ошибка для некорректного пароля не отображается",
                registerPage.isPasswordErrorDisplayed());
        assertFalse("Сообщение об ошибке пустое",
                registerPage.getErrorMessage().isEmpty());
    }
}