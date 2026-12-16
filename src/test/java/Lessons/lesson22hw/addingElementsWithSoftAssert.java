package Lessons.lesson22hw;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.util.List;

public class addingElementsWithSoftAssert {

    @Test
    public void addElement() {
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/add_remove_elements/");
        SoftAssert softAssert = new SoftAssert();
        driver.findElement(By.xpath("//button[text() = 'Add Element']")).click();
        driver.findElement(By.xpath("//button[text() = 'Add Element']")).click();

        List<WebElement> deleteButtons = driver.findElements(By.xpath("//button[text() ='Delete']"));
        int actualCount = deleteButtons.size();

        softAssert.assertEquals(actualCount, 2, "Добавлено 2 элемента");

        deleteButtons.get(0).click();

        List<WebElement> remainingButtons = driver.findElements(By.xpath("//button[text() ='Delete']"));
        softAssert.assertEquals(remainingButtons.size(), 1, "Остался 1 элемент");
        driver.close();
        softAssert.assertAll();
    }
}

