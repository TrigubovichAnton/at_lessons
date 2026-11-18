package tach.me.skills.homework19.BaseTest;

import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import teach.me.skills.pages.LoginPage;
import teach.me.skills.pages.ProductsPage;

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
