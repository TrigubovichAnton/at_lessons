package homework17;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DragAndDropTest {
    ChromeDriver driver;
    @BeforeTest
    public void init(){
        driver=new ChromeDriver();
    }
    @AfterTest
    public void exit(){
        driver.quit();
    }
    @Test(testName = "i.* Drag and drop")
    public void testDragAndDropFunctionality() {
        String textA = "A";
        String textB = "B";
        driver.get("https://the-internet.herokuapp.com/drag_and_drop");
        WebElement el1 = driver.findElement(By.cssSelector("#column-a"));
        WebElement el2 = driver.findElement(By.cssSelector("#column-b"));
        Assert.assertEquals(el1.getText(),textA,"el1 должен содержать текст A");
        Assert.assertEquals(el2.getText(),textB,"el2 должен содержать текст B");
        Actions actions = new Actions(driver);
        actions.dragAndDrop(el1,el2).perform();
        Assert.assertEquals(el1.getText(),textB,"el1 должен содержать текст B");
        Assert.assertEquals(el2.getText(),textA,"el2 должен содержать текст A");
    }
}
