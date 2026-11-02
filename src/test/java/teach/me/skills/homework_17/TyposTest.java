package teach.me.skills.homework_17;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;
import java.util.WeakHashMap;

public class TyposTest extends TheInternetTests{

    @Override
    String getPageUrl() {
        return "https://the-internet.herokuapp.com/typos";
    }

    @Test
    public void typosTest(){
        List<WebElement> paragraphs = driver.findElements(By.tagName("p"));
        String actualTypos = paragraphs.get(1).getText();
        String expectedTypos = "Sometimes you'll see a typo, other times you won't.";

        Assert.assertEquals(actualTypos, expectedTypos, "Ожидается написание won't, не won,t");
    }
}
