package com.stellar.burgers.tests;

import com.stellar.burgers.BaseTest;
import io.qameta.allure.Description;
import io.qameta.allure.Step;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;
import static org.junit.Assert.assertTrue;

public class SimpleTabClickTests extends BaseTest {

    @Test
    @DisplayName("Проверка клика по табу 'Соусы'")
    @Description("Тест проверяет переключение на таб 'Соусы' кликом по нему")
    public void testSimpleSaucesTabClick() {
        ensureLoggedOut();
        verifyInitialBunsTabActive();
        clickSaucesTab();
        verifySaucesSectionDisplayed();
    }

    @Test
    @DisplayName("Проверка клика по табу 'Начинки'")
    @Description("Тест проверяет переключение на таб 'Начинки' кликом по нему")
    public void testSimpleFillingsTabClick() {
        ensureLoggedOut();
        verifyInitialBunsTabActive();
        clickFillingsTab();
        verifyFillingsSectionDisplayed();
    }

    @Test
    @DisplayName("Проверка клика по табу 'Булки'")
    @Description("Тест проверяет переключение на таб 'Булки' после перехода на другой таб")
    public void testSimpleBunsTabClick() {
        ensureLoggedOut();
        navigateToSaucesTab();
        clickBunsTab();
        verifyBunsSectionDisplayed();
    }

    @Step("Проверка начального состояния: таб 'Булки' активен")
    private void verifyInitialBunsTabActive() {
        assertTrue("Таб 'Булки' должен быть активен в начале",
                mainPage.isBunsTabActive());
    }

    @Step("Клик по табу 'Соусы'")
    private void clickSaucesTab() {
        mainPage.clickSaucesTab(); // Метод уже содержит ожидание активации внутри
    }

    @Step("Проверка отображения раздела 'Соусы'")
    private void verifySaucesSectionDisplayed() {
        assertTrue("Раздел 'Соусы' должен отображаться",
                mainPage.isSaucesSectionDisplayed());
    }

    @Step("Клик по табу 'Начинки'")
    private void clickFillingsTab() {
        mainPage.clickFillingsTab();
    }

    @Step("Проверка отображения раздела 'Начинки'")
    private void verifyFillingsSectionDisplayed() {
        assertTrue("Раздел 'Начинки' должен отображаться",
                mainPage.isFillingsSectionDisplayed());
    }

    @Step("Переход на таб 'Соусы'")
    private void navigateToSaucesTab() {
        mainPage.clickSaucesTab();
    }

    @Step("Клик по табу 'Булки'")
    private void clickBunsTab() {
        mainPage.clickBunsTab();
    }

    @Step("Проверка отображения раздела 'Булки'")
    private void verifyBunsSectionDisplayed() {
        assertTrue("Раздел 'Булки' должен отображаться",
                mainPage.isBunsSectionDisplayed());
    }
}