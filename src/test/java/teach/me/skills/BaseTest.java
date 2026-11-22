package tach.me.skills.homework19.BaseTest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import teach.me.skills.pages.LoginPage;
import teach.me.skills.pages.ProductsPage;

public abstract class BaseTest {
    protected FirefoxDriver driver;
    protected LoginPage loginPage;
    protected ProductsPage productsPage;

    private static final ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();

    public String SWAG_LABS_LOGIN_PAGE_URL = "https://www.saucedemo.com/";
    public String THE_INTERNET_PAGE_URL = "http://the-internet.herokuapp.com/";

    public String SWAG_LABS_INVENTORY_PAGE_URL = SWAG_LABS_LOGIN_PAGE_URL + "inventory.html";

    public WebDriver getDriver(){
        return driverThreadLocal.get();
    }

    @BeforeMethod(alwaysRun = true)
    public void runWebdriver(){
        driver = new FirefoxDriver();
//        driver.get("https://www.saucedemo.com/");
        driver.manage().window().maximize();
        driverThreadLocal.set(driver);
    }

    @AfterMethod(alwaysRun = true)
    public void closeWebdriver(){
        if (getDriver() != null){
            getDriver().quit();
            driverThreadLocal.remove();
        }
    }

    @AfterTest(alwaysRun = true)
    public void stopWebdriver(){
        driver.quit();
    }

    public void openPage(String pageUrl) {
        driver.get(pageUrl);
    }
}
