package teach.me.skills.ui.tests.homework17;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;
import teach.me.skills.ui.tests.BaseTest;

import java.util.List;

import static teach.me.skills.framework.driver_manager.DriverManager.getDriver;

public class DropdownTest extends BaseTest {
    @Test
    public void dropdownTest(){
        openPage(THE_INTERNET_PAGE_URL);
        WebElement link = getDriver().findElement(By.xpath("//a[@href='/dropdown']"));
        link.click();
        WebElement dropdowlList = getDriver().findElement(By.id("dropdown"));
        Select select = new Select(dropdowlList);

        List <WebElement> allElements = select.getOptions();
        Assert.assertEquals(allElements.size(), 3, "Количество элементов должно быть равным 3");

        select.selectByIndex(1);
        Assert.assertEquals(select.getFirstSelectedOption().getText(), "Option 1", "Текст должен быть равен Option 1");

        select.selectByIndex(2);
        Assert.assertEquals(select.getFirstSelectedOption().getText(), "Option 2", "Текст должен быть равен Option 2");
    }
}
