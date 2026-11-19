package teach.me.skills.lesson21.homework21;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import teach.me.skills.BaseTest;

public class TyposTest extends BaseTest {

    @Test(retryAnalyzer = RetryAnalyzer.class)
    public void typosTest(){
        openPage("https://the-internet.herokuapp.com/typos");
        String text1 = driver.findElement(By.xpath("//p[1]")).getText();
        String text2 = driver.findElement(By.xpath("//p[2]")).getText();

        SoftAssert softAssert = new SoftAssert();
        softAssert.assertEquals(text1, "This example demonstrates a typo being introduced. It does it randomly on each page load.");
        softAssert.assertEquals(text2, "Sometimes you'll see a typo, other times you won't.");

        softAssert.assertAll();
    }
}
