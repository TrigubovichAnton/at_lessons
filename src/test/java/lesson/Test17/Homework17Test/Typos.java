package lesson.Test17.Homework17Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Typos {

    WebDriver driver;

    @BeforeTest
    public void init() {

        driver = new ChromeDriver();
    }

    @Test
    public void typos() {
        driver.get("https://the-internet.herokuapp.com/typos");
        String text = driver.findElement(By.xpath("//p[contains(text(), 'Sometimes')]")).getText();
        String expectedText = "Sometimes you'll see a typo, other times you won't.";
        Assert.assertEquals(text, expectedText, "Обнаружена ошибка в тексте");
    }

    @AfterMethod
    public void exit() {
        driver.quit();
    }
}
