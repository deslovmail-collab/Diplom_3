package com.stellar.burgers.tests;

import com.stellar.burgers.BaseTest;
import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;
import static org.junit.Assert.assertTrue;

public class SimpleTabClickTests extends BaseTest {

    @Test
    @DisplayName("Проверка клика по табу 'Соусы'")
    @Description("Тест проверяет переключение на таб 'Соусы' кликом по нему")
    public void testSimpleSaucesTabClick() {
        ensureLoggedOut();

        // 1. Проверяем, что таб 'Булки' активен в начале
        assertTrue("Таб 'Булки' должен быть активен в начале",
                mainPage.isBunsTabActive());

        // 2. Выполняем клик по табу 'Соусы'
        mainPage.clickSaucesTab();

        // 3. Ждем активации таба 'Соусы'
        wait.until(d -> mainPage.isSaucesTabActive());
        assertTrue("Таб 'Соусы' должен стать активным после клика",
                mainPage.isSaucesTabActive());

        // 4. Проверяем, что раздел 'Соусы' виден
        wait.until(d -> mainPage.isSectionInViewport(mainPage.getSaucesSection()));
        assertTrue("Раздел 'Соусы' должен отображаться",
                mainPage.isSaucesSectionDisplayed());
    }

    @Test
    @DisplayName("Проверка клика по табу 'Начинки'")
    @Description("Тест проверяет переключение на таб 'Начинки' кликом по нему")
    public void testSimpleFillingsTabClick() {
        ensureLoggedOut();

        // 1. Проверяем, что таб 'Булки' активен в начале
        assertTrue("Таб 'Булки' должен быть активен в начале",
                mainPage.isBunsTabActive());

        // 2. Выполняем клик по табу 'Начинки'
        mainPage.clickFillingsTab();

        // 3. Ждем активации таба 'Начинки'
        wait.until(d -> mainPage.isFillingsTabActive());
        assertTrue("Таб 'Начинки' должен стать активным после клика",
                mainPage.isFillingsTabActive());

        // 4. Проверяем, что раздел 'Начинки' виден
        wait.until(d -> mainPage.isSectionInViewport(mainPage.getFillingsSection()));
        assertTrue("Раздел 'Начинки' должен отображаться",
                mainPage.isFillingsSectionDisplayed());
    }

    @Test
    @DisplayName("Проверка клика по табу 'Булки'")
    @Description("Тест проверяет переключение на таб 'Булки' после перехода на другой таб")
    public void testSimpleBunsTabClick() {
        ensureLoggedOut();

        // 1. Сначала переходим на таб 'Соусы'
        mainPage.clickSaucesTab();
        wait.until(d -> mainPage.isSaucesTabActive());
        assertTrue("Таб 'Соусы' должен быть активен",
                mainPage.isSaucesTabActive());

        // 2. Выполняем клик по табу 'Булки'
        mainPage.clickBunsTab();

        // 3. Ждем активации таба 'Булки'
        wait.until(d -> mainPage.isBunsTabActive());
        assertTrue("Таб 'Булки' должен стать активным после клика",
                mainPage.isBunsTabActive());

        // 4. Проверяем, что раздел 'Булки' виден
        wait.until(d -> mainPage.isSectionInViewport(mainPage.getBunsSection()));
        assertTrue("Раздел 'Булки' должен отображаться",
                mainPage.isBunsSectionDisplayed());
    }
}