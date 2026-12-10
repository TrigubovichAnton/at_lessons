package teach.me.skills.ui.tests.homework_17;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class InputsTests extends TheInternetTests {
    @Override
    String getPageUrl() {
        return "https://the-internet.herokuapp.com/inputs";
    }

    @Test
    public void positiveDigitTest() {
        WebElement input = driver.findElement(By.tagName("input"));
        input.sendKeys(Keys.ARROW_UP);
        String actualNumber = input.getAttribute("value");
        String expectedNumber = "1";

        Assert.assertEquals(actualNumber, expectedNumber);
    }

    @Test
    public void positiveNumTest() {
        WebElement input = driver.findElement(By.tagName("input"));

        int counter = 0;
        do {
            input.sendKeys(Keys.ARROW_UP);
            counter++;
        } while (counter < 999);

        String actualNumber = input.getAttribute("value");
        String expectedNumber = "999";

        Assert.assertEquals(actualNumber, expectedNumber);
    }

    @Test
    public void negativeDigitTest() {
        WebElement input = driver.findElement(By.tagName("input"));
        input.sendKeys(Keys.ARROW_DOWN);
        String actualNumber = input.getAttribute("value");
        String expectedNumber = "-1";

        Assert.assertEquals(actualNumber, expectedNumber);
    }

    @Test
    public void negativeNumTest() {
        WebElement input = driver.findElement(By.tagName("input"));

        int counter = 0;
        do {
            input.sendKeys(Keys.ARROW_DOWN);
            counter++;
        } while (counter < 567);

        String actualNumber = input.getAttribute("value");
        String expectedNumber = "-567";

        Assert.assertEquals(actualNumber, expectedNumber);
    }
}
