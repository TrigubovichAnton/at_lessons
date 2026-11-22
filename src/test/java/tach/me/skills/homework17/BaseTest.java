package tach.me.skills.homework17;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    protected FirefoxDriver driver;
    public String actualResilt;

    @BeforeMethod
    public void runWebdriver(){
        driver = new FirefoxDriver();
        driver.get("http://the-internet.herokuapp.com/");
        driver.manage().window().maximize();
    }

    @AfterTest
    public void stopWebdriver(){
        driver.quit();
    }
}
