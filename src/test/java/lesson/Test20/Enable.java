package lesson.Test20;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class Enable {

    ChromeDriver driver;

    @BeforeMethod
    public void open() {
        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/dynamic_controls");
    }

    @Test
    public void enableDisableTest() {

        WebElement input = driver.findElement(By.cssSelector("[id='input-example'] input"));

        Assert.assertFalse(input.isDisplayed(), "поле должно быть disabled");
        driver.findElement(By.cssSelector("[id='input-example'] button")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(7));
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("[id='input-example'] input")));
        Assert.assertTrue(input.isEnabled(), "Поле должно быть enable");


    }

    @AfterMethod
    public void exit() {
        driver.quit();
    }
}
