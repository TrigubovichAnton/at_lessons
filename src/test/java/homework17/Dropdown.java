package homework17;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.util.List;

public class Dropdown {
    ChromeDriver driver;
    @BeforeTest
    public void init(){

        driver=new ChromeDriver();
    }
    @AfterTest
    public void exit(){
        driver.quit();
    }
    @Test(testName = "c. Dropdown")
    public void c(){
        driver.get("https://the-internet.herokuapp.com/dropdown");
        WebElement dropDown =  driver.findElement(By.cssSelector("[id='dropdown']"));
        Select select = new Select(dropDown);
        List<WebElement> elements = select.getOptions();
        Assert.assertEquals(elements.size(),3,"error");
        select.selectByValue("1");
        Assert.assertEquals(select.getFirstSelectedOption().getAttribute("value"),"1","error");
        select.selectByValue("2");
        Assert.assertEquals(select.getFirstSelectedOption().getAttribute("value"),"2","error");
    }
}
