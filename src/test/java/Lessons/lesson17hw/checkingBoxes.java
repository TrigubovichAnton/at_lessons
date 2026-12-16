package Lessons.lesson17hw;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.util.List;

public class checkingBoxes {

    @Test
    public void checkBoxes(){
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/checkboxes");

        List<WebElement> checkboxes = driver.findElements(By.cssSelector("input[type = 'checkbox']"));
        WebElement checkbox1 = checkboxes.get(0);
        WebElement checkbox2 = checkboxes.get(1);

        Assert.assertFalse(checkbox1.isSelected(), "Не должно быть выбрано");
        checkbox1.click();
        Assert.assertTrue(checkbox1.isSelected(), "Выбрано верно");

        Assert.assertTrue(checkbox2.isSelected(), "Выбрано верно");
        checkbox2.click();
        Assert.assertFalse(checkbox2.isSelected(), "Не должно быть выбрано");

        driver.quit();

    }
}
