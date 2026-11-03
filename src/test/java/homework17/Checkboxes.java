package homework17;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Checkboxes {
    ChromeDriver driver;
    @BeforeTest
    public void init(){

        driver=new ChromeDriver();
    }
    @AfterTest
    public void exit(){
        driver.quit();
    }
    @Test(testName = "b. Checkboxes")
    public void testB(){
        driver.get("https://the-internet.herokuapp.com/checkboxes");
        WebElement checkbox1 = driver.findElement(By.xpath("//input[@type='checkbox'][1]"));
        WebElement checkbox2 = driver.findElement(By.xpath("//input[@type='checkbox'][2]"));

        Assert.assertFalse(checkbox1.isSelected(),"True");
        checkbox1.click();
        Assert.assertTrue(checkbox1.isSelected(),"False");
        Assert.assertTrue(checkbox2.isSelected(),"False");
        checkbox2.click();
        Assert.assertFalse(checkbox2.isSelected(),"True");



    }
}
