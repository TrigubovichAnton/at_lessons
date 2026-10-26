import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Test_lesson_16 {

    private ChromeDriver driver;

    @BeforeMethod
    public void openBrowser() {
        driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/");
    }

    @AfterMethod
    public void closeBrowser() {
        driver.quit();
    }

    @Test(testName = "Тест первого функционала")
    public void keyPressTest() {
        String rightText = "You entered: BACK_SPACE";
        driver.findElement(By.xpath("//*[text() = 'Key Presses']")).click();
        driver.findElement(By.id("target")).sendKeys("123qweasd", Keys.BACK_SPACE);
        String result = driver.findElement(By.id("result")).getText();
        Assert.assertEquals(result, rightText, "Проверка элемента Key Presses. Последняя введенная клавиша должна быть BACK_SPACE");
    }

    @Test(testName = "Тестируем второй тестовый случай")
    public void test2() {
        String rightText = "You entered: BACK_SPACE";
        driver.findElement(By.xpath("//*[text() = 'Key Presses']")).click();
        driver.findElement(By.id("target")).sendKeys("123qweasd", Keys.BACK_SPACE);
        String result = driver.findElement(By.id("result")).getText();

        Assert.assertEquals(result, rightText, "Проверка элемента Key Presses. Последняя введенная клавиша должна быть BACK_SPACE");
    }

    @Test(testName = "Позитивный тест выбора Radio Button")
    public void radioButtonPositiveTest() {
        String rightText = "Color: red, Sport: none";
        driver.findElement(By.xpath("//*[text() = 'Radio Buttons']")).click();
        driver.findElement(By.id("red")).click();
        String result = driver.findElement(By.xpath("//*[contains(text(), 'Color:')]")).getText();
        Assert.assertEquals(result, rightText, "После выбора Red должен отображаться цвет red");
    }

    @Test(testName = "Негативный тест отключенного Radio Button")
    public void radioButtonNegativeTest() {
        String rightText = "Color: blue, Sport: Hockey";
        driver.findElement(By.xpath("//*[text() = 'Radio Buttons']")).click();
        driver.findElement(By.xpath("//*[normalize-space(.) = 'Hockey (not available)']")).click();
        String result = driver.findElement(By.xpath("//*[contains(text(), 'Color:')]")).getText();
        Assert.assertEquals(result, rightText, "Клик по недоступному Hockey должен менять результат");
    }
}
