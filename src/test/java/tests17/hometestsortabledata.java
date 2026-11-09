package tests17;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class hometestsortabledata {

    WebDriver driver;

    @BeforeTest
    public void init() {
        driver = new ChromeDriver();
    }

    @AfterTest
    public void exit() {
        driver.quit();
    }

    @Test
    public void testTableCells() {
        driver.get("https://the-internet.herokuapp.com/tables");

        WebElement cell1 = driver.findElement(By.xpath("//table[1]//tr[1]//td[1]"));
        Assert.assertEquals(cell1.getText(), "Smith");

        WebElement cell2 = driver.findElement(By.xpath("//table[1]//tr[1]//td[2]"));
        Assert.assertEquals(cell2.getText(), "John");

        WebElement cell3 = driver.findElement(By.xpath("//table[1]//tr[1]//td[3]"));
        Assert.assertEquals(cell3.getText(), "jsmith@gmail.com");

        WebElement cell4 = driver.findElement(By.xpath("//table[1]//tr[2]//td[4]"));
        Assert.assertEquals(cell4.getText(), "$50.00");

        WebElement cell5 = driver.findElement(By.xpath("//table[1]//tr[3]//td[5]"));
        Assert.assertEquals(cell5.getText(), "http://www.jsmith.com");
    }
}

