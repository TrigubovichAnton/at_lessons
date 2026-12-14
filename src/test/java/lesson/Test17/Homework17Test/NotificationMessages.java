package lesson.Test17.Homework17Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class NotificationMessages {

    WebDriver driver;

    @BeforeTest
    public void init() {

        driver = new ChromeDriver();
    }

    @Test
    public void NotificationMessages() {
        driver.get("https://the-internet.herokuapp.com/notification_message_rendered");
        driver.findElement(By.xpath("//a[text()='Click here']")).click();
        WebElement message = driver.findElement(By.cssSelector("#flash"));
        Assert.assertTrue(message.getText().contains("Action successful"), "Текст не соответствует ожиданиям");
    }

    @AfterMethod
    public void exit() {
        driver.quit();
    }
}
