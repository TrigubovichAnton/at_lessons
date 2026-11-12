package teach.me.skills;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import teach.me.skills.pages.LoginPage;
import teach.me.skills.pages.ProductsPage;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class BaseTest {
    protected WebDriver driver;
    public String SWAG_LABS_LOADING_PAGE_URL = "https://www.saucedemo.com";

    @BeforeMethod
    public void init() {
        ChromeOptions chromeOptions = new ChromeOptions();
        Map<String, Object> expOptions = new HashMap<>();
        expOptions.put("profile.password_manager_leak_detection", false);
        chromeOptions.setExperimentalOption("prefs", expOptions);

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*"); // Защита от ошибок WebSocket
        options.addArguments("--start-maximized");

        driver = new ChromeDriver(options);
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @AfterMethod(alwaysRun = true)
    public void closeBrowser() {
        if (driver != null)
            driver.quit();
    }

    public void openPage(String URL){
        driver.get(URL);
    }
}
