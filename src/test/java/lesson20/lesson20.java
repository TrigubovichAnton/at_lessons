package lesson20;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class lesson20 {
    private WebDriver driver;


    @BeforeMethod
    public void init() {
        ChromeOptions chromeOptions = new ChromeOptions();
        chromeOptions.addArguments("--headless=new");
        driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/");
        driver.manage().window().fullscreen();
    }

    @AfterMethod
    public void closeBrowser() {
        driver.quit();
    }

    @Test
    public void testHelloWorld() {

        driver.get("https://the-internet.herokuapp.com/dynamic_loading/2");
        driver.findElement(By.cssSelector("#start button")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));


        // 1) Ждём появления "Loading..." и проверяем текст
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loading")));
        Assert.assertEquals(
                driver.findElement(By.id("loading")).getText(), "Loading...", "Текст загрузки не корректный"
        );

        // 2) Ждём появления "Hello World!"
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("finish")));
        String finishText = driver.findElement(By.id("finish")).getText();
        System.out.println(finishText);
        Assert.assertEquals(finishText, "Hello World!");
    }
    @Test
    public void testclickenabledisable() {


        driver.get("https://the-internet.herokuapp.com/dynamic_controls");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));


        WebElement input = driver.findElement(By.cssSelector("#input-example input"));

        Assert.assertFalse(input.isEnabled());

        driver.findElement(By.cssSelector("#input-example button")).click();

        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("#input-example input")));

        input = driver.findElement(By.cssSelector("#input-example input"));

        Assert.assertTrue(input.isEnabled());

        input.sendKeys("123321");

        Assert.assertEquals(input.getAttribute("value"), "123321");
    }

    @Test
    public void iframeTest(){

        driver.get("https://the-internet.herokuapp.com/iframe");
        driver.switchTo().frame(driver.findElement(By.id("mce_0_ifr")));
        System.out.println(driver.findElement(By.id("tinymce")).getText());
        driver.switchTo().defaultContent();
        System.out.println(driver.findElement(By.cssSelector(".example h3")).getText());}

    @Test
    public void download(){
        driver.get("https://the-internet.herokuapp.com/download");

        driver.findElement(By.xpath("//*[@id=\"content\"]/div/a[1]")).click();

    }
}
