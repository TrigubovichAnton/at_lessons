package tach.me.skills.homework17;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestInputs extends StartStopWebdriver{
    @BeforeMethod
    public void runWebdriver(){
        super.runWebdriver("//a[@href= '/inputs']");
    }
    @AfterTest
    public void stopWebdriver(){
        super.stopWebdriver();
    }

    @Test
    public void inputs(){
        WebElement inputField = driver.findElement(By.tagName("input"));
        inputField.sendKeys("A");
        String actualResult = inputField.getAttribute("value");
        Assert.assertEquals(actualResult, "");

        inputField.sendKeys("A", Keys.ARROW_DOWN);
        actualResult = inputField.getAttribute("value");
        Assert.assertEquals(actualResult, "-1");

        inputField.sendKeys("a", Keys.ARROW_UP);
        actualResult = inputField.getAttribute("value");
        Assert.assertEquals(actualResult, "0");

        //Здесь не понятно, как ввести цифру. Разобраться позже
        inputField.sendKeys("5");
        actualResult = inputField.getAttribute("value");
        Assert.assertEquals(actualResult, "05");
    }
}
