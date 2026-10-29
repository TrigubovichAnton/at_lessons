package lesson16;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Automation {

    @Test
    public void radioButtonsTest(){
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com");
        driver.findElement(By.xpath("//*[ text() = 'Radio Buttons']")).click();
        driver.findElement(By.xpath("//*[ text() = 'Green']")).click();
        String result = driver.findElement(By.id("result")).getText();
        driver.findElement(By.xpath("//*[ text() = 'Tennis']")).click();
        driver.quit();
        Assert.assertEquals();





    }

}
