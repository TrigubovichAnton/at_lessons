package tach.me.skills.homework17;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

public class TestCheckboxes extends StartStopWebdriver{

    @BeforeMethod
    public void runWebdriver(){
        super.runWebdriver("//a[@href='/checkboxes']");
    }

    @AfterTest
    public void stopWebdriver(){
        super.stopWebdriver();
    }

    @Test
    public void checkboxes(){
        List<WebElement> checkbox = driver.findElements(By.cssSelector("[type=checkbox]"));

        //Проверка чекбоксов отмеченных по умолчанию
        boolean actualResult = checkbox.get(0).isSelected();
        Assert.assertEquals(actualResult, false);
        actualResult = checkbox.get(1).isSelected();
        Assert.assertEquals(actualResult, true);

        //Проверка чекбоксов после нажатия на первый чекбокс
        checkbox.get(0).click();
        actualResult = checkbox.get(0).isSelected();
        Assert.assertEquals(actualResult, true);
        actualResult = checkbox.get(1).isSelected();
        Assert.assertEquals(actualResult, true);

        //Проверка чекбоксов после нажатия на второй чекбокс
        checkbox.get(1).click();
        actualResult = checkbox.get(1).isSelected();
        Assert.assertEquals(actualResult, false);
    }
}
