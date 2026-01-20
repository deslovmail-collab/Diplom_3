package com.stellar.burgers.tests;

import com.stellar.burgers.BaseTest;
import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;
import org.openqa.selenium.JavascriptExecutor;
import static org.junit.Assert.assertTrue;

public class ConstructorTest extends BaseTest {

    @Test
    @DisplayName("Проверка активации табов при скролле вниз")
    @Description("Тест проверяет, что при скролле к разделам 'Соусы' и 'Начинки' соответствующие табы становятся активными")
    public void testScrollDownAndCheckTabActivation() {
        ensureLoggedOut();

        // 1. Проверяем начальное состояние - активны "Булки"
        assertTrue("Начальное состояние: таб 'Булки' должен быть активным",
                mainPage.isBunsTabActive());

        // 2. Скроллим до раздела "Соусы"
        JavascriptExecutor js = (JavascriptExecutor) driver;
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
    @DisplayName("Проверка активации табов при скролле вверх")
    @Description("Тест проверяет, что при скролле от 'Начинок' к 'Соусам' и 'Булкам' соответствующие табы становятся активными")
    public void testScrollUpAndCheckTabActivation() {
        ensureLoggedOut();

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