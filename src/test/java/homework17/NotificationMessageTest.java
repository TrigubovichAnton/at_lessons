package homework17;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class NotificationMessageTest {
    ChromeDriver driver;
    @BeforeTest
    public void init(){
        driver=new ChromeDriver();
    }
    @AfterTest
    public void exit(){
        driver.quit();
    }
    @Test(testName = "h. * Notification Messages")
    public void testNotificationMessage() {
        driver.get("https://the-internet.herokuapp.com/notification_message_rendered");
        driver.findElement(By.xpath("//*[@href='/notification_message']")).click();
        WebElement message = driver.findElement(By.cssSelector("#flash"));
        Assert.assertEquals(message.getText(), "Action successful", "Текст уведомления не совпадает с ожидаемым");
    }
}
