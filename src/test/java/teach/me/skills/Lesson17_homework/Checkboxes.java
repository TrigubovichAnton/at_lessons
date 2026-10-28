package teach.me.skills.Lesson17_homework;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.util.List;

public class Checkboxes {

    private ChromeDriver driver;

    @BeforeMethod
    public void openBrowser() {
        driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/checkboxes");
    }

    @AfterMethod
    public void closeBrowser() {
        driver.quit();
    }

    @Test(testName = "Проверка чекбоксов")
    public void Checkboxes_check() {
        List<WebElement> checkboxes =
                driver.findElements(By.cssSelector("[type='checkbox']"));
        WebElement first = checkboxes.get(0);
        WebElement second = checkboxes.get(1);

        Assert.assertFalse(first.isSelected());
        first.click();
        Assert.assertTrue(first.isSelected());

        Assert.assertTrue(second.isSelected());
        second.click();
        Assert.assertFalse(second.isSelected());
    }
}