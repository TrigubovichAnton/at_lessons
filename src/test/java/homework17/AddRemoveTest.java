package homework17;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AddRemoveTest {
    ChromeDriver driver;
    @BeforeTest
    public void init(){
        driver=new ChromeDriver();
    }
    @AfterTest
    public void exit(){
        driver.quit();
    }
    @Test(testName = "a. Add/Remove Elements")
    public void addRemoveElementsTest(){
        String addElementButton = "//button[@onclick='addElement()']";
        String deleteButton = "//button[@class='added-manually']";
        driver.get("https://the-internet.herokuapp.com/add_remove_elements/");
        driver.findElement(By.xpath(addElementButton)).click();
        driver.findElement(By.xpath(addElementButton)).click();
        driver.findElement(By.xpath(deleteButton)).click();
        int countDelete = driver.findElements(By.xpath(deleteButton)).size();
        Assert.assertEquals(countDelete,1,"error");
        System.out.println(countDelete);
    }
}
