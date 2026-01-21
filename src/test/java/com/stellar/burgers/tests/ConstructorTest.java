package com.stellar.burgers.tests;

import com.stellar.burgers.BaseTest;
import io.qameta.allure.Description;
import io.qameta.allure.Step;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;
import static org.junit.Assert.assertTrue;

public class ConstructorTest extends BaseTest {

    @Test
    @DisplayName("Проверка активации табов при скролле вниз")
    @Description("Тест проверяет, что при скролле к разделам 'Соусы' и 'Начинки' соответствующие табы становятся активными")
    public void testScrollDownAndCheckTabActivation() {
        ensureLoggedOut();
        checkInitialBunsTabActive();
        scrollToSaucesAndCheck();
        scrollToFillingsAndCheck();
    }

    @Test
    @DisplayName("Проверка активации табов при скролле вверх")
    @Description("Тест проверяет, что при скролле от 'Начинок' к 'Соусам' и 'Булкам' соответствующие табы становятся активными")
    public void testScrollUpAndCheckTabActivation() {
        ensureLoggedOut();
        scrollToFillingsFirst();
        scrollUpToSaucesAndCheck();
        scrollUpToBunsAndCheck();
    }

    @Step("Проверка начального состояния: таб 'Булки' активен")
    private void checkInitialBunsTabActive() {
        assertTrue("Начальное состояние: таб 'Булки' должен быть активным",
                mainPage.isBunsTabActive());
    }

    @Step("Скролл к разделу 'Соусы' и проверка активации таба")
    private void scrollToSaucesAndCheck() {
        mainPage.scrollToSaucesSection();
        mainPage.waitForSaucesTabActive();
        assertTrue("После скролла к 'Соусам' таб 'Соусы' должен стать активным",
                mainPage.isSaucesTabActive());
    }

    @Step("Скролл к разделу 'Начинки' и проверка активации таба")
    private void scrollToFillingsAndCheck() {
        mainPage.scrollToFillingsSection();
        mainPage.waitForFillingsTabActive();
        assertTrue("После скролла к 'Начинкам' таб 'Начинки' должен стать активным",
                mainPage.isFillingsTabActive());
    }

    @Step("Сначала скроллим вниз до раздела 'Начинки'")
    private void scrollToFillingsFirst() {
        mainPage.scrollToFillingsSection();
        mainPage.waitForFillingsTabActive();
        assertTrue("Таб 'Начинки' должен быть активен после скролла",
                mainPage.isFillingsTabActive());
    }

    @Step("Скролл вверх к разделу 'Соусы' и проверка активации таба")
    private void scrollUpToSaucesAndCheck() {
        mainPage.scrollToSaucesSection();
        mainPage.waitForSaucesTabActive();
        assertTrue("После скролла вверх к 'Соусам' таб 'Соусы' должен стать активным",
                mainPage.isSaucesTabActive());
    }

    @Step("Скролл вверх к разделу 'Булки' и проверка активации таба")
    private void scrollUpToBunsAndCheck() {
        mainPage.scrollToBunsSection();
        mainPage.waitForBunsTabActive();
        assertTrue("После скролла вверх к 'Булкам' таб 'Булки' должен стать активным",
                mainPage.isBunsTabActive());
    }
}