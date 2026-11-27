package teach.me.skills.Lesson17_homework;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import teach.me.skills.BaseTest;

import java.util.List;

public class CheckboxesTest extends BaseTest {

    @BeforeMethod
    public void openBrowser() {
        driver.get("https://the-internet.herokuapp.com/checkboxes");
    }

    @Test(testName = "Проверка чекбоксов")
    public void checkboxesCheckTest() {
        List<WebElement> checkboxes =
                driver.findElements(By.cssSelector("[type='checkbox']"));
        WebElement first = checkboxes.get(0);
        WebElement second = checkboxes.get(1);

        Assert.assertFalse(first.isSelected(), "Первый чекбокс должен быть не выбран до клика");
        first.click();
        Assert.assertTrue(first.isSelected(), "Первый чекбокс должен быть выбран после клика");

        Assert.assertTrue(second.isSelected(), "Второй чекбокс должен быть выбран до клика");
        second.click();
        Assert.assertFalse(second.isSelected(), "Второй чекбокс должен быть не выбран после клика");
    }
}
