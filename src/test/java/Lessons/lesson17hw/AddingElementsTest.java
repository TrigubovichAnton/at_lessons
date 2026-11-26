package Lessons.lesson17hw;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import java.util.List;

public class AddingElementsTest {

    ChromeDriver driver = new ChromeDriver();

    @Test(testName = "Добавление элемента")
    public void addElementTest() {

        driver.get("https://the-internet.herokuapp.com/add_remove_elements/");
        By addButtonLocator = By.xpath("//button[text() = 'Add Element']");
        By deleteButtonLocator = By.xpath("//button[text() ='Delete']");

        driver.findElement(addButtonLocator).click();
        driver.findElement(addButtonLocator).click();

        List<WebElement> deleteButtons = driver.findElements(deleteButtonLocator);
        int actualCount = deleteButtons.size();
        Assert.assertEquals(actualCount, 2, "Кнопок Delete должно быть корректное колличество");
        deleteButtons.get(0).click();

        List<WebElement> remainingButtons = driver.findElements(deleteButtonLocator);
        Assert.assertEquals(remainingButtons.size(), 1, "Кнопок Delete должно быть корректное колличество");

    }
    @AfterMethod
    public void closeBrowser() {

        driver.quit();
    }
}
