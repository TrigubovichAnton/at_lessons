package homework17;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DragAndDrop {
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
    public void i() {
        driver.get("https://the-internet.herokuapp.com/drag_and_drop");
        WebElement el1 = driver.findElement(By.cssSelector("#column-a"));
        WebElement el2 = driver.findElement(By.cssSelector("#column-b"));
        Assert.assertEquals(el1.getText(),"A","error");
        Assert.assertEquals(el2.getText(),"B","error");
        Actions actions = new Actions(driver);
        actions.dragAndDrop(el1,el2).perform();
        Assert.assertEquals(el1.getText(),"B","error");
        Assert.assertEquals(el2.getText(),"A","error");
    }
}
