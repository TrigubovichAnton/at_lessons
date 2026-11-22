package lesson21test;

import lesson19test.BaseTest;
import org.example.bug.bug.pages.LoginPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Homework21Test extends BaseTest {
    @Test(testName = "TyposTest",retryAnalyzer = RetryListener.class)
    public void TyposTest(){
        String username = "standard_user",
                password = "secret_sauce";
driver.get("https://the-internet.herokuapp.com/typos");
WebElement text = driver.findElement(By.xpath("//div[@class='example']/p[2]"));
String actualText = text.getText();
String expectedText = "Sometimes you'll see a typo, other times you won't.";
        Assert.assertEquals(actualText,expectedText,"Ошибка, текст не совпадает");
    }
}
