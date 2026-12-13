package lesson19test;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
@Log4j2
public abstract class BaseTest {
    private static final ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();
    protected ChromeDriver driver;
    public String SWAG_LABS_LOGIN_PAGE_URL = "https://www.saucedemo.com/";
    public String SWAG_LABS_INVENTORY_PAGE_URL = SWAG_LABS_LOGIN_PAGE_URL + "inventory.html";
    public WebDriver getDriver() {
        return driverThreadLocal.get();
    }

    @BeforeMethod(alwaysRun = true)
    public void init() {
        ChromeOptions chromeOptions = new ChromeOptions();
        Map<String, Object> expOptions = new HashMap<>();
        expOptions.put("profile.password_manager_leak_detection", false);
        chromeOptions.setExperimentalOption("prefs", expOptions);

 //       driver = new ChromeDriver(chromeOptions);
        WebDriver driver = new ChromeDriver(chromeOptions);
        driverThreadLocal.set(driver);
        driver.manage().window().maximize();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    public static void waitForJQueryAjax(WebDriver driver) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        wait.until(webDriver -> {
            JavascriptExecutor js = (JavascriptExecutor) webDriver;
            // Проверяем, загружен ли jQuery, и равны ли активные запросы нулю
            return (Boolean) js.executeScript(
                    "return (window.jQuery !== undefined) && (jQuery.active === 0);"
            );
        });

    }
    public void openPage(String SWAG_LABS_LOGIN_PAGE_URL){
        log.info("Переход на страницу: {}",SWAG_LABS_LOGIN_PAGE_URL);
        getDriver().get(SWAG_LABS_LOGIN_PAGE_URL);
    }

    @AfterMethod(alwaysRun = true)
    public void closeBrowser() {
        if (getDriver() != null) {
            getDriver().quit();
            driverThreadLocal.remove();
        }
    }
}
