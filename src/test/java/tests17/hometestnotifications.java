package tests17;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class hometestnotifications {
    ChromeDriver driver;
    WebDriverWait wait;
    By clickHere = By.linkText("Click here");
    By flash = By.id("flash");

    @BeforeMethod
    public void init() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://the-internet.herokuapp.com/notification_message_rendered");
    }

    @AfterMethod
    public void closeBrowser() {
        driver.quit();
    }

    @Test(testName = "клик на кнопку и проверка текста нотификации")
    public void testNotification() {
        driver.findElement(clickHere).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(flash));
        String message = driver.findElement(flash).getText().trim();

        Assert.assertTrue(
                message.contains("Action successful") || message.contains("Action unsuccesful"),
                "Сообщение должно содержать результат действия: " + message);
    }
}