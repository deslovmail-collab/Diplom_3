package com.stellar.burgers.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BrowserFactory {

    public static WebDriver createChromeDriver() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");

        // ОТКЛЮЧАЕМ DEVTOPS ДЛЯ ИЗБЕЖАНИЯ ОШИБОК
        options.setExperimentalOption("excludeSwitches",
                new String[]{"enable-automation", "enable-logging"});
        options.setExperimentalOption("useAutomationExtension", false);
        options.addArguments("--disable-blink-features=AutomationControlled");

        // Отключаем логирование CDP
        System.setProperty("webdriver.chrome.silentOutput", "true");
        System.setProperty("webdriver.chrome.verboseLogging", "false");

        WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        return driver;
    }

    public static WebDriver createYandexDriver() {
        // Для Яндекс.Браузера нужно указать путь к драйверу и бинарнику
        System.setProperty("webdriver.chrome.driver", getYandexDriverPath());
        ChromeOptions yandexOptions = new ChromeOptions();
        yandexOptions.setBinary(getYandexBrowserPath());
        yandexOptions.addArguments("--remote-allow-origins=*");
        WebDriver driver = new ChromeDriver(yandexOptions);
        driver.manage().window().maximize();
        return driver;
    }

    private static String getYandexDriverPath() {
        String os = System.getProperty("os.name").toLowerCase();
        if (os.contains("win")) {
            return "C:/tools/yandexdriver.exe";
        } else if (os.contains("mac")) {
            return "/usr/local/bin/yandexdriver";
        } else {
            return "/usr/bin/yandexdriver";
        }
    }

    private static String getYandexBrowserPath() {
        String os = System.getProperty("os.name").toLowerCase();
        if (os.contains("win")) {
            return "C:/Program Files (x86)/Yandex/YandexBrowser/Application/browser.exe";
        } else if (os.contains("mac")) {
            return "/Applications/Yandex.app/Contents/MacOS/Yandex";
        } else {
            return "/usr/bin/yandex-browser";
        }
    }
}