package lesson.Test17.Homework17Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.util.List;

public class Dropdown {

    WebDriver driver;

    @BeforeTest
    public void init() {

        driver = new ChromeDriver();
    }

    @Test
    public void Dropdown() {
        driver.get("https://the-internet.herokuapp.com/dropdown");
        Select dropdown = new Select(driver.findElement(By.id("dropdown")));
        List<WebElement> options = dropdown.getOptions();
        Assert.assertEquals(options.size(), 3, "Количество элементов не совпадает");
        dropdown.selectByValue("1");
        Assert.assertEquals(dropdown.getFirstSelectedOption().getAttribute("value"), "1", "Не правильно выбран элемент");
        dropdown.selectByValue("2");
        Assert.assertEquals(dropdown.getFirstSelectedOption().getAttribute("value"), "2", "Не правильно выбран элемент");
    }

    @AfterMethod
    public void exit() {
        driver.quit();
    }

}
