package teach.me.skills.lesson21;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class DependsOnMethodsTest {

    private WebDriver driver;

    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
    }

    @Test
    public void loginTest() {
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"),
                "Логин не выполнен");
    }

    // Выполнится только если loginTest прошел успешно, иначе будет пропущен (skipped)
    @Test(dependsOnMethods = "loginTest")
    public void addToCartTest() {
        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();

        String badge = driver.findElement(By.className("shopping_cart_badge")).getText();
        Assert.assertEquals(badge, "1", "Товар не добавлен в корзину");
    }

    @Test(dependsOnMethods = "addToCartTest")
    public void cartContainsItemTest() {
        driver.findElement(By.className("shopping_cart_link")).click();

        String itemName = driver.findElement(By.className("inventory_item_name")).getText();
        Assert.assertEquals(itemName, "Sauce Labs Backpack", "В корзине неверный товар");
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}