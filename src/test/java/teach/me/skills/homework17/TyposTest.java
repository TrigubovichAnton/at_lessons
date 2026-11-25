package teach.me.skills.homework17;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import teach.me.skills.BaseTest;

import java.util.List;

public class TyposTest extends BaseTest {
    @Test
    public void typosTest(){
        openPage(THE_INTERNET_PAGE_URL);
        WebElement link = getDriver().findElement(By.xpath("//a[@href='/typos']"));
        link.click();

        List<WebElement> paragr = getDriver().findElements(By.tagName("p"));
        String actualResult = paragr.get(0).getText();
        Assert.assertEquals(actualResult, "This example demonstrates a typo being introduced. It does it randomly on each page load.");
        actualResult = paragr.get(1).getText();
        Assert.assertEquals(actualResult, "Sometimes you'll see a typo, other times you won't.");
    }
}
