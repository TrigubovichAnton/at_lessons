package teach.me.skills.lesson18;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import java.util.List;

public class CheckBoxesTest {

    ChromeDriver driver;

    @Test(testName = "Тест функционал Checkboxes")
    public void сheckboxesTest() {
        driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/");
        driver.findElement(By.xpath("//*[text() = 'Checkboxes']")).click();

        List<WebElement> checkboxes = driver.findElements(By.cssSelector("[type=checkbox]"));
        WebElement first = checkboxes.get(0);
        WebElement second = checkboxes.get(1);

        Assert.assertFalse(first.isSelected(), "Проверка Checkboxes. Первый чекбокс изначально должен быть unchecked");
        first.click();
        Assert.assertTrue(first.isSelected(), "Проверка Checkboxes. Первый чекбокс после клика должен быть checked");

        Assert.assertTrue(second.isSelected(), "Проверка Checkboxes. Второй чекбокс изначально должен быть checked");
        second.click();
        Assert.assertFalse(second.isSelected(), "Проверка Checkboxes. Второй чекбокс после клика должен быть unchecked");
    }

    @AfterMethod(alwaysRun = true)
    public void close() {
        driver.quit();
    }
}