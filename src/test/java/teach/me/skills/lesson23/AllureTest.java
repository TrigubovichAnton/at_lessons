package lesson23;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import teach.me.skills.pages.LoginPage;

import java.util.List;

public class AllureTest {
    WebDriver driver;

    @AfterMethod(alwaysRun = true)
    public void close() {
        if (driver != null) {
            driver.quit();
        }
    }
    @Test
    public void loginUser() {

        driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login();
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html", "не залогинился");

        WebElement dropDownElement = driver.findElement(By.className("product_sort_container"));
        Select options = new Select(dropDownElement);
        options.selectByValue("hilo");

        List<WebElement> prices = driver.findElements(By.className("inventory_item_price"));
        String firstElementPrice = prices.get(0).getText();
        String secondElementPrice = prices.get(1).getText();

        firstElementPrice = firstElementPrice.replace("$", "");
        secondElementPrice= secondElementPrice.replace("$", "");

        double firstElementPriceInDouble = Double.valueOf(firstElementPrice);
        double secondElementPriceInDouble = Double.valueOf(secondElementPrice);

        Assert.assertTrue(firstElementPriceInDouble>secondElementPriceInDouble, "Цена первого товара должна быть больше цены второго товара");

    }
}