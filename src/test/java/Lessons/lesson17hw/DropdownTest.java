package Lessons.lesson17hw;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import java.util.List;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

public class DropdownTest {

    ChromeDriver driver = new ChromeDriver();

    @Test (testName = "Проверка выпадающего меню")
    public void dropdownTest() {
        driver.get("https://the-internet.herokuapp.com/dropdown");

        WebElement dropdownElement = driver.findElement(By.id("dropdown"));
        Select dropdown = new Select(dropdownElement);
        List<WebElement> options = dropdown.getOptions();
        assertFalse(options.isEmpty(), "Список опций dropdown не должен быть пустым");

        dropdown.selectByIndex(1);
        WebElement firstOption = dropdown.getFirstSelectedOption();
        String firstOptionText = firstOption.getText();
        Assert.assertEquals(firstOptionText, "Option 1", "1 опция не выбрана");

        dropdown.selectByIndex(2);
        WebElement secondOption = dropdown.getFirstSelectedOption();
        String secondOptionText = secondOption.getText();
        Assert.assertEquals(secondOptionText, "Option 2", "2 опция не выбрана");
    }

        @AfterMethod
        public void closeBrowser(){
            driver.quit();
        }
    }

