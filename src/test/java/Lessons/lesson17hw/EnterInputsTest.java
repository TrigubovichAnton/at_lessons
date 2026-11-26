package Lessons.lesson17hw;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import static java.awt.SystemColor.text;
import static org.openqa.selenium.Keys.ARROW_DOWN;
import static org.openqa.selenium.Keys.ARROW_UP;

public class EnterInputsTest {

    ChromeDriver driver = new ChromeDriver();
    @Test
    public void enterInputsTest() {

        driver.get("https://the-internet.herokuapp.com/inputs");
        WebElement input = driver.findElement(By.tagName("input"));

        input.sendKeys("asd");
        String inputValueText = input.getAttribute("value");
        Assert.assertEquals(inputValueText, "", "Поле должно быть пустым");

        input.sendKeys("123");
        String numbers = input.getAttribute("value");
        Assert.assertEquals(numbers, "123", "Цифры должны отображаются");

        input.sendKeys(ARROW_UP);
        String valueUp = input.getAttribute("value");
        Assert.assertEquals(valueUp, "124", "Цифры изменились");

        input.sendKeys(ARROW_DOWN);
        String valueDown = input.getAttribute("value");
        Assert.assertEquals(valueDown, "123", "Цифры изменились");
    }

    @AfterMethod
            public void closeBrowser(){
        driver.quit();
    }
    }

