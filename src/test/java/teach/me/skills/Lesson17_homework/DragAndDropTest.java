package teach.me.skills.Lesson17_homework;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

public class DragAndDropTest {
    private ChromeDriver driver;

    @BeforeMethod
    public void openBrowser() {
        driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/drag_and_drop");
    }

    @AfterMethod
    public void closeBrowser() {
        driver.quit();
    }

    @Test(testName = "Проверка текста при перетаскивании")
    public void DragAndDropCheckTest() {
        WebElement a = driver.findElement(By.id("column-a"));
        WebElement b = driver.findElement(By.id("column-b"));

        Assert.assertEquals(a.findElement(By.tagName("header")).getText(), "A");
        Assert.assertEquals(b.findElement(By.tagName("header")).getText(), "B");

        new Actions(driver).dragAndDrop(a, b).perform();

        Assert.assertEquals(a.findElement(By.tagName("header")).getText(), "B");
        Assert.assertEquals(b.findElement(By.tagName("header")).getText(), "A");
    }
}