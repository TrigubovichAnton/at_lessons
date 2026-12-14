package lesson.Test17.Homework17Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.util.List;

public class Hovers {

    WebDriver driver;

    @BeforeTest
    public void init() {

        driver = new ChromeDriver();
    }

    @Test
    public void Hovers() {
        driver.get("https://the-internet.herokuapp.com/hovers");
        Actions actions = new Actions(driver);
        SoftAssert softAssert = new SoftAssert();

        WebElement avatar1 = driver.findElement(By.xpath("(//div[@class='figure'])[1]"));
        actions.moveToElement(avatar1).perform();
        driver.findElement(By.xpath("(//div[@class='figure'])[1]//a")).click();
        softAssert.assertFalse(driver.getPageSource().contains("Not Found"), "обнаружена ошибка 404 у пользователя 1");
        driver.navigate().back();

        WebElement avatar2 = driver.findElement(By.xpath("(//div[@class='figure'])[2]"));
        actions.moveToElement(avatar2).perform();
        driver.findElement(By.xpath("(//div[@class='figure'])[2]//a")).click();
        softAssert.assertFalse(driver.getPageSource().contains("Not Found"), "обнаружена ошибка 404 у пользователя 2");
        driver.navigate().back();

        WebElement avatar3 = driver.findElement(By.xpath("(//div[@class='figure'])[3]"));
        actions.moveToElement(avatar3).perform();
        driver.findElement(By.xpath("(//div[@class='figure'])[3]//a")).click();
        softAssert.assertFalse(driver.getPageSource().contains("Not Found"), "обнаружена ошибка 404 у пользователя 3");
        driver.navigate().back();

        softAssert.assertAll();

    }

    @AfterMethod
    public void exit() {
        driver.quit();
    }
}
