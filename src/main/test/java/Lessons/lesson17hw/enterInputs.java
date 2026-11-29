package Lessons.lesson17hw;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import static org.openqa.selenium.Keys.ARROW_DOWN;
import static org.openqa.selenium.Keys.ARROW_UP;

public class enterInputs {

    @Test
    public void enterInputsTest() {
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/inputs");
        WebElement input = driver.findElement(By.tagName("input"));

        input.sendKeys("asd");
        String text = input.getAttribute("value");
        Assert.assertEquals(text, "", "Поле должно быть пустым");

        input.sendKeys("123");
        String numbers = input.getAttribute("value");
        Assert.assertEquals(numbers,  "123", "Цифры не отображаются");

        input.sendKeys(ARROW_UP);
        String valueUp = input.getAttribute("value");
        System.out.println("После стрелки вверх " + valueUp);
        Assert.assertEquals(valueUp, "124", "Цифры изменились");

        input.sendKeys(ARROW_DOWN);
        String valueDown = input.getAttribute("value");
        System.out.println("После стрелки вниз " + valueDown);
        Assert.assertEquals(valueDown,"123", "Цифры изменились");

        driver.quit();
    }
}
