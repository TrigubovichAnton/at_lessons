package tests17;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

public class hometestaddremove {
    ChromeDriver driver;

    @BeforeMethod
    public void init() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        driver = new ChromeDriver(options);
        driver.get("https://the-internet.herokuapp.com/add_remove_elements/");
    }

    @AfterMethod
    public void closeBrowser() {
        driver.quit();
    }

    @Test(testName = "добавить-уБРАть")
    public void testaddremove() {
        By deleteButtons = By.xpath("//button[text()='Delete']");

        driver.findElement(By.xpath("//*[@id=\"content\"]/div/button")).click();
        driver.findElement(By.xpath("//*[@id=\"content\"]/div/button")).click();
        driver.findElement(By.xpath("//button[text()='Delete']")).click();
        List<WebElement> after = driver.findElements(deleteButtons);
        Assert.assertEquals(after.size(), 1);
    }
}