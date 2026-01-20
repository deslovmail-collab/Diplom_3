package com.stellar.burgers.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.JavascriptExecutor;

public class MainPage extends BasePage {

    public MainPage(WebDriver driver) {
        super(driver);
    }

    // Элементы навигации
    @FindBy(xpath = "//p[text()='Личный Кабинет']")
    private WebElement personalAccountButton;

    @FindBy(xpath = "//button[contains(text(),'Войти в аккаунт')]")
    private WebElement loginButton;

    @FindBy(xpath = "//p[text()='Конструктор']")
    private WebElement constructorButton;

    @FindBy(xpath = "//p[text()='Лента Заказов']")
    private WebElement orderFeedButton;

    @FindBy(xpath = "//h1[contains(text(),'Соберите бургер')]")
    private WebElement mainHeader;

    // Родительские div для клика
    @FindBy(xpath = "//div[contains(@class, 'tab_tab__1SPyG') and ./span[text()='Булки']]")
    private WebElement bunsTab;

    @FindBy(xpath = "//div[contains(@class, 'tab_tab__1SPyG') and ./span[text()='Соусы']]")
    private WebElement saucesTab;

    @FindBy(xpath = "//div[contains(@class, 'tab_tab__1SPyG') and ./span[text()='Начинки']]")
    private WebElement fillingsTab;

    // Заголовки разделов
    @FindBy(xpath = "//h2[text()='Булки']")
    private WebElement bunsSection;

    @FindBy(xpath = "//h2[text()='Соусы']")
    private WebElement saucesSection;

    @FindBy(xpath = "//h2[text()='Начинки']")
    private WebElement fillingsSection;

    // Методы
    @Step("Клик по кнопке 'Личный Кабинет'")
    public void clickPersonalAccountButton() {
        waitAndClick(personalAccountButton);
    }

    @Step("Клик по кнопке 'Войти в аккаунт'")
    public void clickLoginButton() {
        waitAndClick(loginButton);
    }

    @Step("Клик по кнопке 'Конструктор'")
    public void clickConstructorButton() {
        waitAndClick(constructorButton);
    }

    @Step("Клик по кнопке 'Лента Заказов'")
    public void clickOrderFeedButton() {
        waitAndClick(orderFeedButton);
    }

    @Step("Клик по табу 'Булки'")
    public void clickBunsTab() {
        waitAndClick(bunsTab);
        waitUntilSectionIsVisible(bunsSection);
    }

    @Step("Клик по табу 'Соусы'")
    public void clickSaucesTab() {
        waitAndClick(saucesTab);
        waitUntilSectionIsVisible(saucesSection);
    }

    @Step("Клик по табу 'Начинки'")
    public void clickFillingsTab() {
        waitAndClick(fillingsTab);
        waitUntilSectionIsVisible(fillingsSection);
    }

    @Step("Ожидание видимости раздела")
    private void waitUntilSectionIsVisible(WebElement section) {
        wait.until(d -> {
            try {
                return section.isDisplayed() && section.getLocation().getY() > 0;
            } catch (Exception e) {
                return false;
            }
        });
    }

    @Step("Проверка отображения раздела 'Булки'")
    public boolean isBunsSectionDisplayed() {
        return isElementVisible(bunsSection);
    }

    @Step("Проверка отображения раздела 'Соусы'")
    public boolean isSaucesSectionDisplayed() {
        return isElementVisible(saucesSection);
    }

    @Step("Проверка отображения раздела 'Начинки'")
    public boolean isFillingsSectionDisplayed() {
        return isElementVisible(fillingsSection);
    }

    @Step("Проверка загрузки главной страницы")
    public boolean isMainPageLoaded() {
        return isElementVisible(mainHeader);
    }

    // Геттеры для элементов
    public WebElement getBunsSection() {
        return bunsSection;
    }

    public WebElement getSaucesSection() {
        return saucesSection;
    }

    public WebElement getFillingsSection() {
        return fillingsSection;
    }

    @Step("Проверка активности таба 'Булки'")
    public boolean isBunsTabActive() {
        String className = bunsTab.getAttribute("class");
        return className != null && className.contains("tab_tab_type_current__");
    }

    @Step("Проверка активности таба 'Соусы'")
    public boolean isSaucesTabActive() {
        String className = saucesTab.getAttribute("class");
        return className != null && className.contains("tab_tab_type_current__");
    }

    @Step("Проверка активности таба 'Начинки'")
    public boolean isFillingsTabActive() {
        String className = fillingsTab.getAttribute("class");
        return className != null && className.contains("tab_tab_type_current__");
    }

    @Step("Проверка нахождения раздела в области видимости")
    public boolean isSectionInViewport(WebElement section) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        return (Boolean) js.executeScript(
                "var elem = arguments[0];" +
                        "var rect = elem.getBoundingClientRect();" +
                        "return (" +
                        "  rect.top >= 0 &&" +
                        "  rect.left >= 0 &&" +
                        "  rect.bottom <= (window.innerHeight || document.documentElement.clientHeight) &&" +
                        "  rect.right <= (window.innerWidth || document.documentElement.clientWidth)" +
                        ");",
                section
        );
    }
}