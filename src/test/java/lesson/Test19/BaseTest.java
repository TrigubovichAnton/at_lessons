package lesson.Test19;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import static java.sql.DriverManager.getDriver;

public abstract class BaseTest {

    protected ChromeDriver driver;
    private static final ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();

    public String SWAG_LABS_LOGIN_PAGE_URL = "https://www.saucedemo.com/";
    public String SWAG_LABS_INVENTORY_PAGE_URL = SWAG_LABS_LOGIN_PAGE_URL + "inventory.html";
    public WebDriver getDriver() {
        return driverThreadLocal.get();
    }


    @BeforeMethod
    public void init() {
        ChromeOptions chromeOptions = new ChromeOptions();
        Map<String, Object> expOptions = new HashMap<>();
        expOptions.put("profile.password_manager_leak_detection", false);
        chromeOptions.setExperimentalOption("prefs", expOptions);


        WebDriver driver = new ChromeDriver(chromeOptions);
        driverThreadLocal.set(driver);
        driver.manage().window().maximize();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @AfterMethod(alwaysRun = true)
    public void closeBrowser() {
        if (getDriver() != null) {
            getDriver().quit();
            driverThreadLocal.remove();
        }
    }

    public void openPage(String pageUrl) {
        driver.get(pageUrl);
    }
}
