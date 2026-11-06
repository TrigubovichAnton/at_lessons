package tach.me.skills.lesson20;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import tach.me.skills.lesson19.login.BaseTest;

import java.time.Duration;

public class Lesson20 extends BaseTest {
    @Test
    public void timeoutTest(){
        driver.get("https://the-internet.herokuapp.com/dynamic_loading");

        driver.findElement(By.xpath("//a[@href='/dynamic_loading/1']")).click();
        driver.findElement(By.xpath("//div[@id='start']/button")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.textToBePresentInElementLocated(By.id("finish"), "Hello World!"));

        String actialResult;
        actialResult = driver.findElement(By.id("finish")).getText();

        Assert.assertEquals(actialResult, "Hello World!", "тектс должен быть Hello World!");
        System.out.println(actialResult);
    }

    @Test
    public void testEnableDisable(){
        driver.get("https://the-internet.herokuapp.com/dynamic_controls");
        driver.findElement(By.xpath("//input[@type='text']")).isEnabled();

        driver.findElement(By.xpath("//button[contains(text(), 'Enable')]")).click();
        WebElement input = driver.findElement(By.cssSelector("#input-example input"));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(), 'Disable')]")));
        Assert.assertTrue(input.isEnabled(), "Элемент должен быть доступен для ввода текста");
    }

    @Test
    public void iframeTest(){
        driver.get("https://the-internet.herokuapp.com/iframe");
        driver.switchTo().frame(driver.findElement(By.id("mce_0_ifr")));
        System.out.println(driver.findElement(By.id("tinymce")).getText());
        driver.switchTo().defaultContent();
        System.out.println(driver.findElement(By.cssSelector(".example h3")).getText());
    }

    @Test
    public void downloadTest(){
        driver.get("https://the-internet.herokuapp.com/download");
        driver.findElement(By.xpath("//a[@href='download/01.jpg']")).click();
    }

}
