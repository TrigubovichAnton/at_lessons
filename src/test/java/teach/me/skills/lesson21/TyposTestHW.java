package teach.me.skills.lesson21;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TyposTestHW {

    private static final String EXPECTED_TEXT = "Sometimes you'll see a typo, other times you won't.";

    private WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/typos");
    }

    @Test(retryAnalyzer = RetryListener.class)
    public void typosTest() {
        String actualText = driver.findElements(By.tagName("p")).get(1).getText().trim();
        Assert.assertEquals(actualText, EXPECTED_TEXT, "На странице найдена опечатка");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
