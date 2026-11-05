import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class lesson_20 extends test.java.BaseTest {

    @Test
    public void timeoutTest() {

        String expectedText = "Hello World!";

        driver.get("https://the-internet.herokuapp.com/dynamic_loading");

        driver.findElement(By.xpath("//a[text()='Example 1: Element on page that is hidden']")).click();
        driver.findElement(By.cssSelector("#start button")).click();



        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(8));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loading")));
        Assert.assertTrue(driver.findElement(By.id("loading")).isDisplayed());
        Assert.assertEquals(driver.findElement(By.id("loading")).getText(), "Loading...", "Текст загрузки не корректный");

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("finish")));

        String finishText;

        finishText = driver.findElement(By.id("finish")).getText();
        System.out.println(finishText);

        Assert.assertEquals(finishText, expectedText, "Текст не совпадает");

    }

    @Test
    public void enableDisableTest() {

        FirefoxDriver driver = new FirefoxDriver();

        driver.get("https://the-internet.herokuapp.com/dynamic_controls");
        WebElement input = driver.findElement(By.cssSelector("[id ='input-example'] input"));
        Assert.assertFalse(input.isEnabled(), "ПОле должнго быть disabled");
        driver.findElement(By.cssSelector("[id='input-example'] button")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(6));
        wait.until(driver1 -> driver1.findElement(By.cssSelector("[id='input-example'] input")).isEnabled());
        Assert.assertTrue(input.isEnabled(), "Поле должно быть enable");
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
    public void download() {
        driver.get("https://the-internet.herokuapp.com/download");
        driver.findElement(By.xpath("//a[text()='01.jpg']")).click();
    }
}
