package homework17;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Typos {
    ChromeDriver driver;
    @BeforeTest
    public void init(){

        driver=new ChromeDriver();
    }
    @AfterTest
    public void exit(){
        driver.quit();
    }
    @Test(testName = "e. Typos")
    public void e(){
        driver.get("https://the-internet.herokuapp.com/typos");
        WebElement text = driver.findElement(By.xpath("//p[contains(text(),'Sometimes')]"));
        Assert.assertEquals(text.getText(), "Sometimes you'll see a typo, other times you won,t.","error");
    }
}
