package tests17;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class hometestinputs {
    ChromeDriver driver;
    By input = By.tagName("input");

    @BeforeMethod
    public void init() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        driver = new ChromeDriver(options);
        driver.get("https://the-internet.herokuapp.com/inputs");
    }

    @AfterMethod
    public void closeBrowser() {
        driver.quit();
    }

    @Test(testName = "цифровые значения и стрелки вверх/вниз")
    public void testNumericWithArrowKeys() {
        WebElement field = driver.findElement(input);

        field.sendKeys("5");
        field.sendKeys(Keys.ARROW_UP);
        Assert.assertEquals(field.getAttribute("value"), "6", "ARROW_UP должен увеличить значение");

        field.sendKeys(Keys.ARROW_DOWN);
        Assert.assertEquals(field.getAttribute("value"), "5", "ARROW_DOWN должен уменьшить значение");
    }

    @Test(testName = "нецифровые значения не вводятся")
    public void testNonNumeric() {
        WebElement field = driver.findElement(input);
        field.sendKeys("abc");
        Assert.assertEquals(field.getAttribute("value"), "",
                "Нецифровые символы не должны вводиться в number input");
    }
}