package teach.me.skills.lesson16;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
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

    @Test(testName = "Тест функционал Key Presses")
    public void keyPressTest() {
        String resultText = "You entered: BACK_SPACE";

        driver.findElement(By.xpath("//*[text() = 'Key Presses']")).click();
        driver.findElement(By.id("target")).sendKeys("123rewq", Keys.BACK_SPACE);
        String result = driver.findElement(By.id("result")).getText();
        Assert.assertEquals(result, resultText, "Проверка элемента Key Presses. Последняя введенная клавиша должна быть BACK_SPACE");
    }

    @Test(testName = "Тестируем функционал Radio Buttons")
    public void radioButtonsTest() {
        String resultText = "Color: blue, Sport: tennis";

        driver.findElement(By.xpath("//*[text() = 'Radio Buttons']")).click();
        driver.findElement(By.cssSelector("input[value='blue']")).click();
        driver.findElement(By.cssSelector("input[value='tennis']")).click();

        String result = driver.findElement(By.id("result")).getText();
        Assert.assertEquals(result, resultText,
                "Проверка Radio Buttons. Должны быть выбраны цвет blue и спорт tennis");
    }

    @Test(testName = "Тестируем функционал Radio Buttons неуспешный тест")
    public void radioButtonsTest2() {
        String resultText = "Color: red, Sport: hockey";

        driver.findElement(By.xpath("//*[text() = 'Radio Buttons']")).click();
        driver.findElement(By.cssSelector("input[value='red']")).click();
        driver.findElement(By.cssSelector("input[value='hockey']")).click();

        String result = driver.findElement(By.id("result")).getText();
        Assert.assertEquals(result, resultText, "Проверка Radio Buttons. Должны быть выбраны цвет red и спорт hockey");
    }
}

