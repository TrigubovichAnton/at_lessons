package Lessons.lesson17hw;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import static java.awt.SystemColor.text;

public class IncludedTypoTest {

    ChromeDriver driver = new ChromeDriver();

    @Test
    public void includedTypoTest(){
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/typos");

        WebElement paragraph = driver.findElements(By.tagName("p")).get(1);
        String text = paragraph.getText();

        Assert.assertTrue(text.
                contains("Sometimes you'll see a typo, other times you won't"), "Найдена опечатка в тексте, нужно исправить");
    }
}
