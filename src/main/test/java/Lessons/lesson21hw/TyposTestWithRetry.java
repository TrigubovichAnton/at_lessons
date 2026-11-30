package Lessons.lesson21hw;

import Lessons.Base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TyposTestWithRetry extends BaseTest {

@Test(retryAnalyzer = RetryListener.class, description = "Проверка опечатки в тексте")
    public void typosTest(){
    getDriver().get(" https://the-internet.herokuapp.com/typos");

    String pageText = getDriver().findElement(By.xpath("//p[contains(text(), 'Sometimes')]")).getText();

    Assert.assertTrue(pageText
            .contains("Sometimes you'll see a typo, other times you won't."), "В тексте присутствует опечатка");
}
}
