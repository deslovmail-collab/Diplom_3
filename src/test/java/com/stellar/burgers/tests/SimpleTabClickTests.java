package com.stellar.burgers.tests;

import com.stellar.burgers.BaseTest;
import org.junit.Test;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import static org.junit.Assert.assertTrue;

public class SimpleTabClickTests extends BaseTest {

    @Test
    public void testSimpleSaucesTabClick() {
        System.out.println("=== Начинаем тест клика по табу 'Соусы' ===");

        ensureLoggedOut();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlToBe("https://stellarburgers.education-services.ru/"));

        System.out.println("1. Проверяем, что таб 'Булки' активен в начале");
        assertTrue(mainPage.isBunsTabActive());
        System.out.println("   ✓ Таб 'Булки' активен");

        System.out.println("2. Выполняем клик по табу 'Соусы'");
        mainPage.clickSaucesTab();
        System.out.println("   ✓ Клик выполнен");

        System.out.println("3. Ждем активации таба 'Соусы'");
        wait.until(d -> mainPage.isSaucesTabActive());
        assertTrue(mainPage.isSaucesTabActive());
        System.out.println("   ✓ Таб 'Соусы' стал активным");

        System.out.println("4. Проверяем, что раздел 'Соусы' виден");
        wait.until(d -> mainPage.isSectionInViewport(mainPage.getSaucesSection()));
        assertTrue(mainPage.isSaucesSectionDisplayed());
        System.out.println("   ✓ Раздел 'Соусы' отображается");

        System.out.println("=== Тест успешно завершен ===");
    }

    @Test
    public void testSimpleFillingsTabClick() {
        System.out.println("=== Начинаем тест клика по табу 'Начинки' ===");

        ensureLoggedOut();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlToBe("https://stellarburgers.education-services.ru/"));

        System.out.println("1. Проверяем, что таб 'Булки' активен в начале");
        assertTrue(mainPage.isBunsTabActive());
        System.out.println("   ✓ Таб 'Булки' активен");

        System.out.println("2. Выполняем клик по табу 'Начинки'");
        mainPage.clickFillingsTab();
        System.out.println("   ✓ Клик выполнен");

        System.out.println("3. Ждем активации таба 'Начинки'");
        wait.until(d -> mainPage.isFillingsTabActive());
        assertTrue(mainPage.isFillingsTabActive());
        System.out.println("   ✓ Таб 'Начинки' стал активным");

        System.out.println("4. Проверяем, что раздел 'Начинки' виден");
        wait.until(d -> mainPage.isSectionInViewport(mainPage.getFillingsSection()));
        assertTrue(mainPage.isFillingsSectionDisplayed());
        System.out.println("   ✓ Раздел 'Начинки' отображается");

        System.out.println("=== Тест успешно завершен ===");
    }

    @Test
    public void testSimpleBunsTabClick() {
        System.out.println("=== Начинаем тест клика по табу 'Булки' ===");

        ensureLoggedOut();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlToBe("https://stellarburgers.education-services.ru/"));

        System.out.println("1. Сначала переходим на таб 'Соусы'");
        mainPage.clickSaucesTab();
        wait.until(d -> mainPage.isSaucesTabActive());
        assertTrue(mainPage.isSaucesTabActive());
        System.out.println("   ✓ Таб 'Соусы' активен");

        System.out.println("2. Выполняем клик по табу 'Булки'");
        mainPage.clickBunsTab();
        System.out.println("   ✓ Клик выполнен");

        System.out.println("3. Ждем активации таба 'Булки'");
        wait.until(d -> mainPage.isBunsTabActive());
        assertTrue(mainPage.isBunsTabActive());
        System.out.println("   ✓ Таб 'Булки' стал активным");

        System.out.println("4. Проверяем, что раздел 'Булки' виден");
        wait.until(d -> mainPage.isSectionInViewport(mainPage.getBunsSection()));
        assertTrue(mainPage.isBunsSectionDisplayed());
        System.out.println("   ✓ Раздел 'Булки' отображается");

        System.out.println("=== Тест успешно завершен ===");
    }
}