package tach.me.skills.lesson19.login;

import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import teach.me.skills.pages.LoginPage;
import teach.me.skills.pages.ProductsPage;

import java.io.File;

public abstract class BaseTest {
    protected FirefoxDriver driver;
    protected LoginPage loginPage;
    protected ProductsPage productsPage;

    public String SWAG_LABS_LOGIN_PAGE_URL = "https://www.saucedemo.com/";
    public String SWAG_LABS_INVENTORY_PAGE_URL = SWAG_LABS_LOGIN_PAGE_URL + "inventory.html";

    @BeforeMethod
    public void runWebdriver(){
        driver = new FirefoxDriver();
        driver.get("https://www.saucedemo.com/");
        driver.manage().window().maximize();

        FirefoxOptions options = new FirefoxOptions();
        options.addPreference("browser.download.folderList", 2);

        String relativePath = "src/test/resources/downloads";
        File downloads = new File(relativePath);

// Передаем абсолютный путь к папке скачивания
        options.addPreference("browser.download.dir", downloads.getAbsolutePath());
        System.out.println(downloads.getAbsolutePath());
// Скрываем окно со списком загрузок при старте скачивания
        options.addPreference("browser.download.manager.showWhenStarting", false);
        options.addPreference("browser.download.ui.showAlertOnComplete", false);
        WebDriver driver = new FirefoxDriver(options);

        loginPage = new LoginPage(driver);
        productsPage = new ProductsPage(driver);

    }

    @AfterTest(alwaysRun = true)
    public void stopWebdriver(){
        driver.quit();
    }

    public void openPage(String pageUrl) {
        driver.get(pageUrl);
    }
}
