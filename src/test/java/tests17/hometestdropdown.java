package tests17;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

public class hometestdropdown {
    ChromeDriver driver;
    By dropdown = By.id("dropdown");

    @BeforeMethod
    public void init() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        driver = new ChromeDriver(options);
        driver.get("https://the-internet.herokuapp.com/dropdown");
    }

    @AfterMethod
    public void closeBrowser() {
        driver.quit();
    }

    @Test(testName = "проверить опции и выбор дропдауна")
    public void testDropdown() {
        Select select = new Select(driver.findElement(dropdown));

        List<String> options = select.getOptions().stream().map(e -> e.getText()).toList();
        Assert.assertTrue(options.contains("Option 1"), "Option 1 должна присутствовать");
        Assert.assertTrue(options.contains("Option 2"), "Option 2 должна присутствовать");

        select.selectByVisibleText("Option 1");
        Assert.assertEquals(select.getFirstSelectedOption().getText(), "Option 1",
                "Должна быть выбрана Option 1");

        select.selectByVisibleText("Option 2");
        Assert.assertEquals(select.getFirstSelectedOption().getText(), "Option 2",
                "Должна быть выбрана Option 2");
    }
}