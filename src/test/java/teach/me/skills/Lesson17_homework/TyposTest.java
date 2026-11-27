package teach.me.skills.Lesson17_homework;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import teach.me.skills.BaseTest;

public class TyposTest extends BaseTest {

    @BeforeMethod
    public void openBrowser() {
        driver.get("https://the-internet.herokuapp.com/typos");
    }

    @Test(testName = "Проверка орфографии")
    public void TyposCheckTest() {
        String actualText = driver.findElements(By.tagName("p")).get(1).getText().trim();
        String expectedText = "Sometimes you'll see a typo, other times you won't.";
        Assert.assertEquals(actualText, expectedText, "Текст параграфа не совпадает");
    }
}

