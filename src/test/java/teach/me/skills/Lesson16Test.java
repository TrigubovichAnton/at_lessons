package teach.me.skills;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Lesson16Test {

    ChromeDriver driver;

    @BeforeMethod
    public void init() {
        driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/");
    }

    @AfterMethod
    public void closeBrowser() {
        driver.quit();
    }

    @Test(testName = "Тест функционала Key Presses")
    public void keyPressTest() {
        String rightText = "You entered: BACK_SPACE";

        driver.findElement(By.xpath("//*[text() = 'Key Presses']")).click();
        driver.findElement(By.id("target")).sendKeys("123qweasd", Keys.BACK_SPACE);
        String result = driver.findElement(By.id("result")).getText();

        Assert.assertEquals(result, rightText, "Проверка элемента Key Presses. Последняя введенная клавиша должна быть BACK_SPACE");
    }

    @Test(testName = "Тестируем функционал Radio Buttons")
    public void radioButtonsTest() {
//        Radio Buttons

        driver.findElement(By.xpath("//*[text() = 'Key Presses']")).click();
        driver.findElement(By.id("target")).sendKeys("123qweasd", Keys.BACK_SPACE);
        String result = driver.findElement(By.id("result")).getText();
        System.out.println(result);
    }
}
