package lesson16;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Automation {

    @Test
    public void radioButtonsTest() {
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com");
        driver.findElement(By.xpath("//*[ text() = 'Radio Buttons']")).click();
        driver.findElement(By.xpath("//*[ text() = 'Green']")).click();
        driver.findElement(By.xpath("//*[@value() ='tennis']")).click();
        driver.quit();
    }

        @Test
        public void radioButtonsNegative() {
            ChromeDriver driver = new ChromeDriver();
            driver.get("https://the-internet.herokuapp.com");
            driver.findElement(By.xpath("//*[ text() = 'Radio Buttons']")).click();
            driver.findElement(By.xpath("//*[ text() = 'Black']")).click();
            driver.findElement(By.xpath("//*[@value() ='hockey']")).click();
            driver.quit();


        }

    }

