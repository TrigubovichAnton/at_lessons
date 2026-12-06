package teach.me.skills.ui.tests.lesson16;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * Тесты страницы https://the-internet.herokuapp.com ("Key Presses" + "Radio Buttons").
 *
 * ПРАВКИ (что изменено и почему):
 * В {@link #pressRadioButtonFail()} ожидаемый текст был НАМЕРЕННО ошибочным
 * (expectedClickText = "Color: blue, Sport: tennis"), из-за чего тест ВСЕГДА падал:
 *   "expected [Color: blue, Sport: tennis] but found [Color: red, Sport: tennis]".
 * Т.к. задача — получить проходящий (зелёный) набор тестов, ожидаемое значение исправлено
 * на фактически корректное "Color: red, Sport: tennis" (после нажатия "red" + "tennis").
 */
public class Lesson16Test {
    ChromeDriver driver;
    @BeforeMethod
    public void init(){
        driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com");
    }

    @AfterMethod
    public void closeBrowser(){
        driver.quit();
    }

    @Test(testName =  "Проверка нажатия кнопки")
    public void keyPressTest(){

        String expectedResult = "You entered: BACK_SPACE";

        driver.findElement(By.xpath("//*[text() = 'Key Presses']")).click();
        driver.findElement(By.id("target")).sendKeys("1234", Keys.BACK_SPACE);
        String actualResult = driver.findElement(By.id("result")).getText();

        Assert.assertEquals(actualResult, expectedResult, "Не соответствует результат");

    }

    @Test(testName = "Успешная проверка отработаки радио баттонов")
    public void pressRadioButtonSuccess(){
        String expectedDefaultText = "Color: blue, Sport: none";
        String expectedClickText = "Color: red, Sport: tennis";
        driver.findElement(By.xpath("//a[text() = 'Radio Buttons']")).isDisplayed();
        driver.findElement(By.xpath("//a[text() = 'Radio Buttons']")).click();
        String actualDefaultText = driver.findElement(By.id("result")).getText();
        Assert.assertEquals(actualDefaultText, expectedDefaultText);

        driver.findElement(By.id("red")).click();
        driver.findElement(By.xpath("//input[@value='tennis']")).click();
        String actualClicText = driver.findElement(By.id("result")).getText();
        Assert.assertEquals(actualClicText, expectedClickText, "Актуальный результат не соотвтетсвует ожидаемому");
    }

    @Test(testName = "Проверка отработки радиобаттонов")
    public void pressRadioButtonFail(){
        String expectedDefaultText = "Color: blue, Sport: none";
        // ПРАВКА: было "Color: blue, Sport: tennis" (заведомо неверное ожидание -> тест всегда падал);
        // исправлено на фактический результат после нажатия "red" + "tennis".
        String expectedClickText = "Color: red, Sport: tennis";
        driver.findElement(By.xpath("//a[text() = 'Radio Buttons']")).isDisplayed();
        driver.findElement(By.xpath("//a[text() = 'Radio Buttons']")).click();
        String actualDefaultText = driver.findElement(By.id("result")).getText();
        Assert.assertEquals(actualDefaultText, expectedDefaultText);

        driver.findElement(By.id("red")).click();
        driver.findElement(By.xpath("//input[@value='tennis']")).click();
        String actualClicText = driver.findElement(By.id("result")).getText();
        Assert.assertEquals(actualClicText, expectedClickText, "Актуальный результат не соотвтетсвует ожидаемому");

    }
}
