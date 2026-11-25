package teach.me.skills.homework17;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import teach.me.skills.BaseTest;

public class TestInputs extends BaseTest {
    @Test
    public void inputsTest(){
        openPage(THE_INTERNET_PAGE_URL);
        WebElement link = getDriver().findElement(By.xpath("//a[@href='/inputs']"));
        link.click();

        WebElement inputField = getDriver().findElement(By.tagName("input"));
        inputField.sendKeys("A");
        String actualResult;
        actualResult= inputField.getAttribute("value");
        Assert.assertEquals(actualResult, "", "Строка принисает только цифры");
        inputField.clear();

        inputField.sendKeys("A", Keys.ARROW_DOWN);
        actualResult = inputField.getAttribute("value");
        Assert.assertEquals(actualResult, "", "Строка принимает только цифры");
        inputField.clear();

        inputField.sendKeys("a", Keys.ARROW_UP);
        actualResult = inputField.getAttribute("value");
        Assert.assertEquals(actualResult, "", "Строка принимает только цифры");
        inputField.clear();

        //Здесь не понятно, как ввести цифру. Разобраться позже
        inputField.sendKeys("5");
        actualResult = inputField.getAttribute("value");
        Assert.assertEquals(actualResult, "5", "Строка принимает только цифры");
    }
}
