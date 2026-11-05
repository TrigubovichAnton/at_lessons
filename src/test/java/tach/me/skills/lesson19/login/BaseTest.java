package tach.me.skills.lesson19.login;

import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import teach.me.skills.pages.LoginPage;
import teach.me.skills.pages.ProductsPage;

public abstract class BaseTest {
    protected FirefoxDriver driver;

    public String SWAG_LABS_LOGIN_PAGE_URL = "https://www.saucedemo.com/";
    public String SWAG_LABS_INVENTORY_PAGE_URL = SWAG_LABS_LOGIN_PAGE_URL + "inventory.html";

    @BeforeMethod
    public void runWebdriver(){
        driver = new FirefoxDriver();
        driver.get("https://www.saucedemo.com/");
        driver.manage().window().maximize();
    }

    @AfterTest
    public void stopWebdriver(){
        driver.quit();
    }

    public void openPage(String pageUrl) {
        driver.get(pageUrl);
    }
}
