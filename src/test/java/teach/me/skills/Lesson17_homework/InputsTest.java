package teach.me.skills.Lesson17_homework;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import teach.me.skills.BaseTest;

public class InputsTest extends BaseTest {

    @BeforeMethod
    public void openBrowser() {
        driver.get("https://the-internet.herokuapp.com/inputs");

    }

    @Test(testName = "Ввод значений")
    public void InputCheckTest() {
    WebElement element = driver.findElement(By.tagName("input"));
    element.sendKeys(Keys.ARROW_UP);
    Assert.assertEquals(element.getAttribute("value"), "1", "После нажатия стрелки вверх значение должно быть 1");
    element.clear();
    element.sendKeys("1111");
    Assert.assertEquals(element.getAttribute("value"), "1111", "Поле должно содержать введенное значение 1111");
    }
}
