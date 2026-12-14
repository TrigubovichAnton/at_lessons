package framework.driver_manager;

import framework.config.EnvironmentConfig;
import framework.factory.ChromeDriverFactory;
import framework.factory.FirefoxDriverFactory;
import framework.highlighter.Highlighter;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.support.events.EventFiringDecorator;

import java.io.File;
import java.time.Duration;

public class DriverManager {

    private static final ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();

    public static WebDriver getDriver() {
        return driverThreadLocal.get();
    }

    public static WebDriver createDriver() {
        WebDriver driver;
        switch (EnvironmentConfig.frameworkConfig.browserName()) {
            case "chrome" -> driver = new ChromeDriverFactory().createDriver();
            case "firefox" -> driver = new FirefoxDriverFactory().createDriver();
            default -> driver = new ChromeDriverFactory().createDriver();
        }

        driver = new EventFiringDecorator<>(new Highlighter()).decorate(driver);
        driverThreadLocal.set(driver);
        setupDriver();
        return getDriver();
    }

    public static void closeDriver() {
        if (getDriver() != null) {
            getDriver().quit();
            driverThreadLocal.remove();
        }
    }

    private static void setupDriver() {
        getDriver().manage().window().setSize(new Dimension(1510, 740));
        getDriver().manage().timeouts().pageLoadTimeout(Duration.ofSeconds(5));
        getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    public static String getPathToDownloadsFolder() {
        String relativePath = "src/test/resources/downloads";

        File downloads = new File(relativePath);
        return downloads.getAbsolutePath();
    }
}
