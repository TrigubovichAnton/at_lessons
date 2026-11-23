package lesson.Test21.Homework21Test;

import lesson.Test19.BaseTest;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TyposTest extends BaseTest {

    @Test(retryAnalyzer = RetryListener.class)
    public void checkTyposTest() {
        driver.get("https://the-internet.herokuapp.com/typos");

        String actualText = driver.findElements(By.tagName("p")).get(1).getText();
        String expectedText = "Sometimes you'll see a typo, other times you won't.";

        Assert.assertEquals(actualText, expectedText, "Обнаружена опечатка в тексте!");
    }
}
