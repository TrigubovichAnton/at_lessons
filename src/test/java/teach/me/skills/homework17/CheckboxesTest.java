package teach.me.skills.homework17;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;
import teach.me.skills.BaseTest;

import java.util.List;

public class CheckboxesTest extends BaseTest {
    @Test
    public void checkboxesTest(){
        openPage(THE_INTERNET_PAGE_URL);
        WebElement link = getDriver().findElement(By.xpath("//a[@href='/checkboxes']"));
        link.click();

        List<WebElement> checkbox = getDriver().findElements(By.cssSelector("[type=checkbox]"));

        //Проверка чекбоксов отмеченных по умолчанию
        boolean actualResult = checkbox.get(0).isSelected();
        Assert.assertFalse(actualResult, "Чек-бокс не должен быть отмеченным по умолчанию");
        actualResult = checkbox.get(1).isSelected();
        Assert.assertTrue(actualResult, "Чек-бокс должен быть отмеченным по умолчанию");

        //Проверка чекбоксов после нажатия на первый чекбокс
        checkbox.get(0).click();
        actualResult = checkbox.get(0).isSelected();
        Assert.assertTrue(actualResult, "Чек-бокс должен быть отмеченным");
        actualResult = checkbox.get(1).isSelected();
        Assert.assertTrue(actualResult, "Чек-бокс должен быть отмеченным");

        //Проверка чекбоксов после нажатия на второй чекбокс
        checkbox.get(1).click();
        actualResult = checkbox.get(1).isSelected();
        Assert.assertFalse(actualResult, "Чек-бокс не должен быть отмеченным");
    }
}
