package teach.me.skills.Lesson17_homework;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import teach.me.skills.BaseTest;

public class DropdownTest extends BaseTest {

    @BeforeMethod
    public void openBrowser() {
        driver.get("https://the-internet.herokuapp.com/dropdown");
    }

    @Test(testName = "Проверка элементов дропдауна")
    public void dropdownCheckTest() {
        Select select = new Select(driver.findElement(By.id("dropdown")));
        Assert.assertEquals(select.getOptions().size(), 3, "В выпадающем списке должны быть подсказка и два варианта");
        select.selectByVisibleText("Option 1");
        Assert.assertEquals(select.getFirstSelectedOption().getText(), "Option 1", "После выбора должен быть выбран Option 1");
        select.selectByVisibleText("Option 2");
        Assert.assertEquals(select.getFirstSelectedOption().getText(), "Option 2", "После выбора должен быть выбран Option 2");
    }
}
