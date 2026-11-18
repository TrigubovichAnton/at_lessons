package teach.me.skills.lesson16;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class Lesson16Test {

    ChromeDriver driver;

    @BeforeMethod(alwaysRun = true)
    public void init() {
        ChromeOptions chromeOptions = new ChromeOptions();
//        chromeOptions.addArguments("--headless=new");
        driver = new ChromeDriver(chromeOptions);
        driver.get("https://the-internet.herokuapp.com/");
        driver.manage().window().fullscreen();
        driver.manage().window().minimize();
        driver.manage().window().maximize();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
        wait.until(ExpectedConditions.elementToBeClickable(By.id("target")));
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[text() = 'Key Presses']")));

    }

    @AfterMethod(alwaysRun = true)
    public void closeBrowser() {
        if (driver != null)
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

        driver.findElement(By.xpath("//*[text() = 'Key Presses']")).getText();
        driver.findElement(By.id("target")).sendKeys("123qweasd", Keys.BACK_SPACE);
        String result = driver.findElement(By.id("result")).getText();
        System.out.println(result);
    }
}
