package com.stellar.burgers.tests;

import com.stellar.burgers.BaseTest;
import org.junit.Test;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import static org.junit.Assert.assertTrue;

public class ConstructorTest extends BaseTest {

    @Test
    public void testScrollDownAndCheckTabActivation() {
        ensureLoggedOut();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlToBe("https://stellarburgers.education-services.ru/"));

        JavascriptExecutor js = (JavascriptExecutor) driver;

        // 1. Проверяем начальное состояние - активны "Булки"
        assertTrue("Начальное состояние: таб 'Булки' должен быть активным",
                mainPage.isBunsTabActive());

        // 2. Скроллим до раздела "Соусы"
        js.executeScript("arguments[0].scrollIntoView(true);", mainPage.getSaucesSection());

        // Ждем и проверяем, что таб "Соусы" стал активным
        wait.until(d -> mainPage.isSaucesTabActive());
        assertTrue("После скролла к 'Соусам' таб 'Соусы' должен стать активным",
                mainPage.isSaucesTabActive());

        // 3. Скроллим до раздела "Начинки"
        js.executeScript("arguments[0].scrollIntoView(true);", mainPage.getFillingsSection());

        // Ждем и проверяем, что таб "Начинки" стал активным
        wait.until(d -> mainPage.isFillingsTabActive());
        assertTrue("После скролла к 'Начинкам' таб 'Начинки' должен стать активным",
                mainPage.isFillingsTabActive());
    }

    @Test
    public void testScrollUpAndCheckTabActivation() {
        ensureLoggedOut();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlToBe("https://stellarburgers.education-services.ru/"));

        JavascriptExecutor js = (JavascriptExecutor) driver;

        // 1. Сначала скроллим вниз до "Начинки"
        js.executeScript("arguments[0].scrollIntoView(true);", mainPage.getFillingsSection());
        wait.until(d -> mainPage.isFillingsTabActive());

        // 2. Скроллим вверх до раздела "Соусы"
        js.executeScript("arguments[0].scrollIntoView(true);", mainPage.getSaucesSection());

        // Ждем и проверяем, что таб "Соусы" стал активным
        wait.until(d -> mainPage.isSaucesTabActive());
        assertTrue("После скролла вверх к 'Соусам' таб 'Соусы' должен стать активным",
                mainPage.isSaucesTabActive());

        // 3. Скроллим вверх до раздела "Булки"
        js.executeScript("arguments[0].scrollIntoView(true);", mainPage.getBunsSection());

        // Ждем и проверяем, что таб "Булки" стал активным
        wait.until(d -> mainPage.isBunsTabActive());
        assertTrue("После скролла вверх к 'Булкам' таб 'Булки' должен стать активным",
                mainPage.isBunsTabActive());
    }
    }