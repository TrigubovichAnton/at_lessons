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

public class hometestcheckbox17 {
    ChromeDriver driver;

    @BeforeMethod
    public void init() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        driver = new ChromeDriver(options);
        driver.get("https://the-internet.herokuapp.com/");
    }

    @AfterMethod
    public void closeBrowser() {
        driver.quit();
    }

    @Test(testName = "ПроверОчка")
    public void testCheckboxes() {
        driver.findElement(By.linkText("Checkboxes")).click();

        List<WebElement> checkboxes = driver.findElements(By.cssSelector("input[type='checkbox']"));
        WebElement firstcheck = checkboxes.get(0);
        WebElement secondcheck = checkboxes.get(1);

        Assert.assertFalse(firstcheck.isSelected());

        firstcheck.click();
        Assert.assertTrue(firstcheck.isSelected());
        Assert.assertTrue(secondcheck.isSelected());
        secondcheck.click();
        Assert.assertFalse(secondcheck.isSelected());
    }
}