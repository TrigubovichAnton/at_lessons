package tach.me.skills.homework17;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.nio.channels.Selector;
import java.util.List;

public class TestDropdown extends StartStopWebdriver{

    @BeforeMethod
    public void runWebdriver(){
        super.runWebdriver("//a[@href='/dropdown']");
    }

    @AfterTest
    public void stopWebdriver(){
        super.stopWebdriver();
    }

    @Test
    public void dropdown(){
        WebElement dropdowlList = driver.findElement(By.id("dropdown"));
        Select select = new Select(dropdowlList);

        List <WebElement> allElements = select.getOptions();
        Assert.assertEquals(allElements.size(), 3);

        select.selectByIndex(1);
        Assert.assertEquals(select.getFirstSelectedOption().getText(), "Option 1");

        select.selectByIndex(2);
        Assert.assertEquals(select.getFirstSelectedOption().getText(), "Option 2");
    }
}
