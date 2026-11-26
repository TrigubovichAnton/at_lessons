package Lessons.lesson17hw;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import java.util.List;

public class CheckboxesTest {

    ChromeDriver driver = new ChromeDriver();

    @Test (testName = "Проверка чекбоксов")
    public void checkboxesTest() {

        driver.get("https://the-internet.herokuapp.com/checkboxes");

        List<WebElement> checkboxes = driver.findElements(By.cssSelector("input[type = 'checkbox']"));
        WebElement checkbox1 = checkboxes.get(0);
        WebElement checkbox2 = checkboxes.get(1);

        Assert.assertFalse(checkbox1.isSelected(), "Чекбокс 1 не должен быть выбран");
        checkbox1.click();
        Assert.assertTrue(checkbox1.isSelected(), "Чекбокс 1 должен быть выбран");

        Assert.assertTrue(checkbox2.isSelected(), "Чекбокс 2 должен быть выбран");
        checkbox2.click();
        Assert.assertFalse(checkbox2.isSelected(), "Чекбокс 2 не должен быть выбран");
    }
        @AfterMethod
        public void closeBrowser(){
        driver.quit();
    }
}
