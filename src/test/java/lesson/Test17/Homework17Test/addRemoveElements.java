package lesson.Test17.Homework17Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class addRemoveElements {

    WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
    }

    @Test
    public void testAdd() {
        driver.get("https://the-internet.herokuapp.com/add_remove_elements/");

        driver.findElement(By.xpath("//button[text()='Add Element']")).click();
        driver.findElement(By.xpath("//button[text()='Add Element']")).click();

        driver.findElement(By.xpath("//button[text()='Delete']")).click();

        int actualCount = driver.findElements(By.xpath("//button[text()='Delete']")).size();
        Assert.assertEquals(actualCount, 1, "Количество кнопок Delete не совпадает с ожидаемым!");

    }

    @AfterMethod
    public void exit() {
        driver.quit();
    }
}
