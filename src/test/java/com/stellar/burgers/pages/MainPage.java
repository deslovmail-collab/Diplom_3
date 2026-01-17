package com.stellar.burgers.pages;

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

    // Контейнер для скролла
    @FindBy(className = "BurgerIngredients_ingredients__menuContainer__Xu3Mo")
    private WebElement ingredientsContainer;

    // Заголовки разделов
    @FindBy(xpath = "//h2[text()='Булки']")
    private WebElement bunsSection;

    @FindBy(xpath = "//h2[text()='Соусы']")
    private WebElement saucesSection;

    @FindBy(xpath = "//h2[text()='Начинки']")
    private WebElement fillingsSection;

    // Методы
    public void clickPersonalAccountButton() {
        waitAndClick(personalAccountButton);
    }

    public void clickLoginButton() {
        waitAndClick(loginButton);
    }

    public void clickConstructorButton() {
        waitAndClick(constructorButton);
    }

    public void clickOrderFeedButton() {
        waitAndClick(orderFeedButton);
    }

    public void clickBunsTab() {
        waitAndClick(bunsTab);
        // После клика ждем скролла к разделу
        waitUntilSectionIsVisible(bunsSection);
    }

    public void clickSaucesTab() {
        waitAndClick(saucesTab);
        // После клика ждем скролла к разделу
        waitUntilSectionIsVisible(saucesSection);
    }

    public void clickFillingsTab() {
        waitAndClick(fillingsTab);
        // После клика ждем скролла к разделу
        waitUntilSectionIsVisible(fillingsSection);
    }

    // Метод для ожидания видимости раздела после скролла
    private void waitUntilSectionIsVisible(WebElement section) {
        wait.until(d -> {
            try {
                return section.isDisplayed() && section.getLocation().getY() > 0;
            } catch (Exception e) {
                return false;
            }
        });
    }

    public boolean isBunsSectionDisplayed() {
        return isElementVisible(bunsSection);
    }

    public boolean isSaucesSectionDisplayed() {
        return isElementVisible(saucesSection);
    }

    public boolean isFillingsSectionDisplayed() {
        return isElementVisible(fillingsSection);
    }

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

    // Проверка активности табов
    public boolean isBunsTabActive() {
        String className = bunsTab.getAttribute("class");
        return className != null && className.contains("tab_tab_type_current__");
    }

    public boolean isSaucesTabActive() {
        String className = saucesTab.getAttribute("class");
        return className != null && className.contains("tab_tab_type_current__");
    }

    public boolean isFillingsTabActive() {
        String className = fillingsTab.getAttribute("class");
        return className != null && className.contains("tab_tab_type_current__");
    }

    // Метод для проверки, что раздел находится в видимой области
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