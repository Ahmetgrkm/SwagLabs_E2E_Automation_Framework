package utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DriverFactory {

    // ThreadLocal driver => paralel çalıştırmada her thread kendi driver'ını tutar
    private static final ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();

    // private constructor to prevent instantiation
    private DriverFactory() {}

    // driver oluşturma
    public static WebDriver createDriver(String browser) {
        if (browser == null) {
            browser = "chrome";
        }
        switch (browser.toLowerCase()) {
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                tlDriver.set(new FirefoxDriver());
                break;
            case "chrome":
            default:
                WebDriverManager.chromedriver().setup();
                tlDriver.set(new ChromeDriver());
                break;
        }
        // return thread-local driver
        return getDriver();
    }

    // ThreadLocal'tan driver al
    public static WebDriver getDriver() {
        return tlDriver.get();
    }

    // driver kapat
    public static void quitDriver() {
        WebDriver driver = getDriver();
        if (driver != null) {
            driver.quit();
            tlDriver.remove();
        }
    }
}
