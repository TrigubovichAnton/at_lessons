package tests17;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class hometesttypos {
    ChromeDriver driver;
    By paragraph = By.tagName("p");

    @BeforeMethod
    public void init() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        driver = new ChromeDriver(options);
        driver.get("https://the-internet.herokuapp.com/typos");
    }

    @AfterMethod
    public void closeBrowser() {
        driver.quit();
    }

    @Test(testName = "параграф содержит ключевые слова (орфография)")
    public void testTypos() {
        String text = driver.findElement(paragraph).getText();
        Assert.assertFalse(text.isEmpty(), "Параграф не должен быть пустым");
        // Текст может содержать случайную опечатку при каждой загрузке
        Assert.assertTrue(text.contains("typo") && text.contains("demonstrates"),
                "Параграф должен содержать ключевые слова: " + text);
    }
}