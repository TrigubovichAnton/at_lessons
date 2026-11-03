package tach.me.skills.homework17;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

public class TestTypos  extends StartStopWebdriver{

    @BeforeMethod
    public void runWebdriver(){
        super.runWebdriver("//a[@href='/typos']");
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
    }

    @AfterTest
    public void stopWebdriver(){
        driver.quit();
    }

    @Test
    public void typos(){
        List<WebElement> paragr = driver.findElements(By.tagName("p"));
        String actualResult = paragr.get(0).getText();
        Assert.assertEquals(actualResult, "This example demonstrates a typo being introduced. It does it randomly on each page load.");
        actualResult = paragr.get(1).getText();
        Assert.assertEquals(actualResult, "Sometimes you'll see a typo, other times you won't.");
    }
}
