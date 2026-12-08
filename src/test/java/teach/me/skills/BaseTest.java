package teach.me.skills;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import teach.me.skills.lesson23.AllureTestNgListener;
import teach.me.skills.pages.LoginPage;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

@Log4j2
@Listeners(AllureTestNgListener.class)
public abstract class BaseTest {

    private static final ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();
    private static final String STANDARD_USERNAME = "standard_user";
    private static final String STANDARD_PASSWORD = "secret_sauce";
    protected WebDriver driver;

    public String SWAG_LABS_LOGIN_PAGE_URL = "https://www.saucedemo.com/";
    public String SWAG_LABS_INVENTORY_PAGE_URL = SWAG_LABS_LOGIN_PAGE_URL + "inventory.html";

    public static WebDriver getDriver() {
        return driverThreadLocal.get();
    }

    @BeforeMethod(alwaysRun = true)
    public void init() {
        System.out.println(getPathToDownloadsFolder());
        ChromeOptions chromeOptions = new ChromeOptions();
        Map<String, Object> expOptions = new HashMap<>();
        expOptions.put("download.default_directory", getPathToDownloadsFolder());
        expOptions.put("download.prompt_for_download", false);
        expOptions.put("download.directory_upgrade", true);
        expOptions.put("plugins.always_open_pdf_externally", true);
        expOptions.put("profile.password_manager_leak_detection", false);
        chromeOptions.setExperimentalOption("prefs", expOptions);
        String remoteUrl = System.getProperty("remoteUrl");
        if (remoteUrl != null && !remoteUrl.isEmpty()) {
            try {
                driver = new RemoteWebDriver(new URL(remoteUrl), chromeOptions);
            } catch (MalformedURLException e) {
                throw new RuntimeException("Неверный URL для Selenium Grid: " + remoteUrl, e);
            }
        } else
            driver = new ChromeDriver(chromeOptions);
        driverThreadLocal.set(driver);
        getDriver().manage().window().maximize();
        getDriver().manage().timeouts().pageLoadTimeout(Duration.ofSeconds(5));
        getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    @AfterMethod(alwaysRun = true)
    public void closeBrowser() {
        log.info("Закрытие браузера. Текущий URL: {}", getDriver().getCurrentUrl());
        if (getDriver() != null) {
            getDriver().quit();
            driverThreadLocal.remove();
        }
        log.info("Браузер закрыт");
    }

    public void openPage(String pageUrl) {
        log.info("Открытие страницы: {}", pageUrl);
        getDriver().get(pageUrl);
        log.info("Текущий URL: {}", getDriver().getCurrentUrl());
    }

    public void loginAsStandardUser() {

        log.info("Начало авторизации пользователя: {}", STANDARD_USERNAME);
        openPage(SWAG_LABS_LOGIN_PAGE_URL);
        new LoginPage(getDriver()).loginByUsernameAndPassword(
                STANDARD_USERNAME,
                STANDARD_PASSWORD
        );
        log.info("Пользователь {} успешно авторизован", STANDARD_USERNAME);
    }

    private String getPathToDownloadsFolder() {
        String relativePath = "src/test/resources/downloads";

        File downloads = new File(relativePath);
        return downloads.getAbsolutePath();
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
}
