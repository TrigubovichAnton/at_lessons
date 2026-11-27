package teach.me.skills.Lesson17_homework;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import teach.me.skills.BaseTest;

public class DragAndDropTest extends BaseTest {

    @BeforeMethod
    public void openBrowser() {
        driver.get("https://the-internet.herokuapp.com/drag_and_drop");
    }

    @Test(testName = "Проверка текста при перетаскивании")
    public void DragAndDropCheckTest() {
        WebElement a = driver.findElement(By.id("column-a"));
        WebElement b = driver.findElement(By.id("column-b"));

        Assert.assertEquals(a.findElement(By.tagName("header")).getText(), "A", "Исходный объект A должен содержать текст A");
        Assert.assertEquals(b.findElement(By.tagName("header")).getText(), "B", "Исходный объект B должен содержать текст B");

        new Actions(driver).dragAndDrop(a, b).perform();

        Assert.assertEquals(a.findElement(By.tagName("header")).getText(), "B", "После перетаскивания объект A должен содержать текст B");
        Assert.assertEquals(b.findElement(By.tagName("header")).getText(), "A", "После перетаскивания объект B должен содержать текст A");
    }
}
