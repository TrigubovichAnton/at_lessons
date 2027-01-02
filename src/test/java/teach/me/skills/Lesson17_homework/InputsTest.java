package teach.me.skills.Lesson17_homework;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class InputsTest {

    private ChromeDriver driver;

    @BeforeMethod
    public void openBrowser() {
        driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/inputs");

    }
    @AfterMethod
    public void closeBrowser() {
        driver.quit();
    }


    @Test(testName = "Ввод значений")
    public void InputCheckTest() {
    WebElement element = driver.findElement(By.tagName("input"));
    element.sendKeys(Keys.ARROW_UP);
    Assert.assertEquals(element.getAttribute("value"), "1");
    element.clear();
    element.sendKeys("1111");
    Assert.assertEquals(element.getAttribute("value"), "1111");
    }
}
