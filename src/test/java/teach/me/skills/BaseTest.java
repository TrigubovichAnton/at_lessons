package teach.me.skills;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import teach.me.skills.pages.BasePage;
import teach.me.skills.pages.LoginPage;
import teach.me.skills.pages.ProductsPage;

import java.io.File;
import java.util.Map;

public abstract class BaseTest {
//    protected WebDriver driver;
    protected LoginPage loginPage;
    protected ProductsPage productsPage;

    private static final ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();

    public String SWAG_LABS_LOGIN_PAGE_URL = "https://www.saucedemo.com/";
    public String THE_INTERNET_PAGE_URL = "http://the-internet.herokuapp.com/";

    public String SWAG_LABS_INVENTORY_PAGE_URL = SWAG_LABS_LOGIN_PAGE_URL + "inventory.html";
    public String relativePath = "src/test/resources/downloads";

    public WebDriver getDriver(){
        return driverThreadLocal.get();
    }

    @BeforeMethod(alwaysRun = true)
    public void runWebdriver(){
        driverThreadLocal.set(getWebdriver());
//        getWebdriver().manage().window().maximize();
    }

    private WebDriver getWebdriver(){
        String browserName = System.getProperty("browserName", "firefox");
        switch(browserName.toLowerCase()){
            case "firefox" -> {
                FirefoxOptions options = new FirefoxOptions();
                options.addPreference("browser.download.folderList", 2);
                File downloads = new File(relativePath);
                // Передаем абсолютный путь к папке скачивания
                options.addPreference("browser.download.dir", downloads.getAbsolutePath());
                System.out.println(downloads.getAbsolutePath());
                // Скрываем окно со списком загрузок при старте скачивания
                options.addPreference("browser.download.manager.showWhenStarting", false);
                options.addPreference("browser.download.ui.showAlertOnComplete", false);
                return new FirefoxDriver(options);
            }
            case "chrome" ->{
                ChromeOptions chromeOptions = new ChromeOptions();
                Map<String, Object> expOptions = new HashMap<>();
                expOptions.put("download.default_directory", getPathToDownloadsFolder());
                expOptions.put("download.prompt_for_download", false);
                expOptions.put("download.directory_upgrade", true);
                expOptions.put("plugins.always_open_pdf_externally", true);
                expOptions.put("profile.password_manager_leak_detection", false);
                chromeOptions.setExperimentalOption("prefs", expOptions);

                WebDriver driver = new ChromeDriver(chromeOptions);
                driverThreadLocal.set(driver);
                getDriver().manage().window().maximize();
                getDriver().manage().timeouts().pageLoadTimeout(Duration.ofSeconds(5));
                getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
                return new ChromeDriver();
            }
            default -> throw new IllegalArgumentException("Uncload driver: " + browserName);
        }
    }

    @AfterMethod(alwaysRun = true)
    public void closeWebdriver(){
        if (getDriver() != null){
            getDriver().quit();
            driverThreadLocal.remove();
        }
    }

    public void openPage(String pageUrl) {
        getDriver().get(pageUrl);
    }
}



