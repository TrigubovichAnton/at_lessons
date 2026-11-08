package teach.me.skills;


import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;



public class Lesson20Test {

    @Test
    public void timeoutTest() {
        ChromeDriver driver = new ChromeDriver();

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
        ChromeDriver driver = new ChromeDriver();

        driver.get("https://the-internet.herokuapp.com/dynamic_controls");

        WebElement input = driver.findElement(By.cssSelector("[id='input-example'] input"));

        Assert.assertFalse(input.isEnabled(), "Поле должно быть disabled");
        driver.findElement(By.cssSelector("[id='input-example'] button")).click();
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
//        FluentWait<ChromeDriver> fluent = new FluentWait<>(driver)
//                .withTimeout(Duration.ofSeconds(30))
//                .pollingEvery(Duration.ofSeconds(1))
//                .ignoring(NoSuchElementException.class);
//        fluent.until(driver1 -> driver1.findElement(By.cssSelector("[id='input-example'] input")).isEnabled());
                wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("[id='input-example'] input")));
        Assert.assertTrue(input.isEnabled(), "Поле должно быть enable");
    }

    @Test
    public void iframeTest() {
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/iframe");
        driver.switchTo().frame(driver.findElement(By.id("mce_0_ifr")));
        System.out.println(driver.findElement(By.id("tinymce")).getText());
        driver.switchTo().defaultContent();
        System.out.println(driver.findElement(By.cssSelector(".example h3")).getText());
    }

    @Test
    public void download() {
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/download");
        driver.findElement(By.xpath("//*[@href='download/01.jpg']")).click();
    }


}

