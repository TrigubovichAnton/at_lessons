package teach.me.skills;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import teach.me.skills.pages.BasePage;
import teach.me.skills.pages.LoginPage;
import teach.me.skills.pages.ProductsPage;

import java.io.File;

public abstract class BaseTest {
    protected FirefoxDriver driver;
    protected BasePage basePage;
    protected LoginPage loginPage;
    protected ProductsPage productsPage;

    public String SWAG_LABS_LOGIN_PAGE_URL = "https://www.saucedemo.com/";
    public String SWAG_LABS_INVENTORY_PAGE_URL = SWAG_LABS_LOGIN_PAGE_URL + "inventory.html";
    public String relativePath = "src/test/resources/downloads";

    @BeforeMethod
    public void runWebdriver(){
        //driver = new FirefoxDriver();

        FirefoxOptions options = new FirefoxOptions();
        options.addPreference("browser.download.folderList", 2);

        File downloads = new File(relativePath);

// Передаем абсолютный путь к папке скачивания
        options.addPreference("browser.download.dir", downloads.getAbsolutePath());
        System.out.println(downloads.getAbsolutePath());
// Скрываем окно со списком загрузок при старте скачивания
        options.addPreference("browser.download.manager.showWhenStarting", false);
        options.addPreference("browser.download.ui.showAlertOnComplete", false);
        driver = new FirefoxDriver(options);
        driver.manage().window().maximize();
        loginPage = new LoginPage(driver);
        productsPage = new ProductsPage(driver);
    }

    @AfterMethod(alwaysRun = true)
    public void stopWebdriver(){
        driver.quit();
    }

    @Step("шаг 1")
    public void openPage(String pageUrl) {
        driver.get(pageUrl);
    }
}
