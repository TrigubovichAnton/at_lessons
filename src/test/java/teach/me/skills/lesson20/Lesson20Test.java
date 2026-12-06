package teach.me.skills.lesson20;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;


public class Lesson20Test {

    private ChromeDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void timeoutTest() {
        String expectedText = "Hello World!";

        driver.get("https://the-internet.herokuapp.com/dynamic_loading");
        driver.findElement(By.xpath("//*[text() = 'Example 1: Element on page that is hidden']")).click();
        driver.findElement(By.cssSelector("#start button")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(8));
        WebElement loading = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loading")));
        Assert.assertTrue(loading.isDisplayed(), "Индикатор загрузки не появился");
        Assert.assertEquals(loading.getText(), "Loading...", "Текст индикатора загрузки не совпадает");
        WebElement finish = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("finish")));

        String finishText = driver.findElement(By.id("finish")).getText();
        System.out.println(finishText);

        Assert.assertEquals(finishText, expectedText, "Текст не совпадает");
    }

    @Test
    public void enableDisableTest() {
        driver.get("https://the-internet.herokuapp.com/dynamic_controls");

        WebElement input = driver.findElement(By.cssSelector("[id='input-example'] input"));

        Assert.assertFalse(input.isEnabled(), "Поле должно быть disabled");
        driver.findElement(By.cssSelector("[id='input-example'] button")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("[id='input-example'] input")));
        Assert.assertTrue(input.isEnabled(), "Поле должно быть enable");
    }

    @Test
    public void iframeTest() {
        driver.get("https://the-internet.herokuapp.com/iframe");
        driver.switchTo().frame(driver.findElement(By.id("mce_0_ifr")));
        System.out.println(driver.findElement(By.id("tinymce")).getText());
        driver.switchTo().defaultContent();
        System.out.println(driver.findElement(By.cssSelector(".example h3")).getText());
    }

    @Test
    public void download() {
        driver.get("https://the-internet.herokuapp.com/download");
        driver.findElement(By.xpath("//*[@href='download/01.jpg']")).click();
    }
}
