package lesson.Test17.Homework17Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class DragAndDrop {


    WebDriver driver;


    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();

    }

    @Test
    public void DragAndDrop() {
        Actions actions = new Actions(driver);
        driver.get("https://the-internet.herokuapp.com/drag_and_drop");
        WebElement boxA = driver.findElement(By.id("column-a"));
        WebElement boxB = driver.findElement(By.id("column-b"));
        Assert.assertEquals(boxA.getText(), "A", "текст в коробке А неверный");
        Assert.assertEquals(boxB.getText(), "B", "текст в коробке В неверный");
        actions.dragAndDrop(boxA, boxB).perform();
        Assert.assertEquals(boxA.getText(), "B", "текст в коробке А не изменился");
        Assert.assertEquals(boxB.getText(), "A", "текст в коробке B не изменился");

    }

    @AfterMethod
    public void exit() {
        driver.quit();
    }
}
