package teach.me.skills.ui.tests.homework_16;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

public class TestByLesson {

    ChromeDriver driver;

    @BeforeMethod
    public void init() {
        driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com");
    }

    @AfterMethod
    public void close() {
        driver.quit();
    }

    @Test(testName = "Тест функционала Key Presses")
    public void keyPressTest() {
        String rightText = "You entered: BACK_SPACE";

        driver.findElement(By.xpath("//*[text()='Key Presses']")).click();
        driver.findElement(By.id("target")).sendKeys("123dcn", Keys.BACK_SPACE);
        String result = driver.findElement(By.id("result")).getText();

        Assert.assertEquals(result, rightText);
    }

    @Test(testName = "Тест функционала Radio Buttons (с позитивным результатом)")
    public void radioButtonsPositiveTest() {
        String rightText = "Color: blue, Sport: tennis";

        driver.findElement(By.xpath("//*[text()='Radio Buttons']")).click();
        driver.findElement(By.id("blue")).click();
        driver.findElement(By.cssSelector("input[value = 'tennis']")).click();
        String result = driver.findElement(By.id("result")).getText();

        Assert.assertEquals(result, rightText);
    }

    @Test(testName = "Тест функционала Radio Buttons (с негативным результатом)")
    public void radioButtonsNegativeTest() {
        String rightText = "Color: blue, Sport: hockey";

        driver.findElement(By.xpath("//*[text()='Radio Buttons']")).click();
        driver.findElement(By.id("blue")).click();
        driver.findElement(By.cssSelector("input[value = 'hockey']")).click();
        String result = driver.findElement(By.id("result")).getText();

        Assert.assertEquals(result, rightText);
    }


}
