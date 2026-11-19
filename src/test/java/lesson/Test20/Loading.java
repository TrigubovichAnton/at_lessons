package lesson.Test20;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.time.Duration;

public class Loading {

    ChromeDriver driver;

    @BeforeMethod
    public void open() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/dynamic_loading");
    }

    @Test
    public void loading() {
        driver.findElement(By.xpath("//a[text()='Example 1: Element on page that is hidden']")).click();
        driver.findElement(By.cssSelector("#start Button")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(8));
        wait.until(ExpectedConditions.textToBePresentInElementLocated(By.id("finish"), "Hello World!"));

        String finishTest;
        finishTest = driver.findElement(By.id("finish")).getText();
        System.out.println(finishTest);
    }

    @AfterMethod(alwaysRun = true)
    public void exit() {
        driver.quit();
    }
}
