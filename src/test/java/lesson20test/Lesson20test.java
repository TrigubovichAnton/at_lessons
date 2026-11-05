package lesson20test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class Lesson20test {
    @Test
    public void Test(){

        ChromeDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/dynamic_loading");
        driver.findElement(By.xpath("//*[@id='content']/div/a[1]")).click();
        driver.findElement(By.xpath("//*[@id='start']/button")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.textToBePresentInElementLocated(By.xpath("//*[text()='Hello World!']"),"Hello World!"));
        WebElement text = driver.findElement(By.xpath("//*[text()='Hello World!']"));
        Assert.assertEquals(text.getText(),"Hello World!","error");
    }
}
