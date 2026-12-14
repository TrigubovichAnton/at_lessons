package lesson.Test17.Homework17Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class SortableDataTables {

    WebDriver driver;

    @BeforeTest
    public void init() {

        driver = new ChromeDriver();
    }

    @Test
    public void sortableDataTables() {
        driver.get("https://the-internet.herokuapp.com/tables");
        WebElement table = driver.findElement(By.xpath("//table[1]//tbody[1]//tr[1]//td[1]"));
        Assert.assertEquals(table.getText(), "Smith", "содержимое ячейки не совпадает");
        WebElement table2 = driver.findElement(By.xpath("//table[1]//tbody[1]//tr[4]//td[2]"));
        Assert.assertEquals(table2.getText(), "Tim", "содержимое ячейки не совпадает");
        WebElement table3 = driver.findElement(By.xpath("//table[1]//tbody[1]//tr[3]//td[3]"));
        Assert.assertEquals(table3.getText(), "jdoe@hotmail.com", "содержимое ячейки не совпадает");
        WebElement table4 = driver.findElement(By.xpath("//table[1]//tbody[1]//tr[2]//td[4]"));
        Assert.assertEquals(table4.getText(), "$51.00", "содержимое ячейки не совпадает");

    }

    @AfterMethod
    public void exit() {
        driver.quit();
    }
}
