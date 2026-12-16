package Lessons.lesson17hw;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import java.util.List;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

public class dropDown {

    @Test
    public void dropDownTest(){
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/dropdown");

        WebElement dropdownElement = driver.findElement(By.id("dropdown"));
        Select dropdown = new Select(dropdownElement);
        List<WebElement> options = dropdown.getOptions();
        assertFalse(options.isEmpty(), "Опциии отсутствуют");

        dropdown.selectByIndex(1);
        WebElement firstOption = dropdown.getFirstSelectedOption();
        assertTrue(firstOption.isSelected(), "Элемент не выбран");
        System.out.println("Первый элемент: " + firstOption.getText());

        dropdown.selectByIndex(2);
        WebElement secondOption = dropdown.getFirstSelectedOption();
        assertTrue(secondOption.isSelected(), "Элемент не выбран");
        System.out.println("Второй элемент: " + secondOption.getText());

        driver.quit();

    }
}
