package teach.me.skills.ui.tests.homework_17;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

public class CheckboxesTests extends TheInternetTests {
    List<WebElement> checkboxes;

    @Override
    String getPageUrl() {
        return "https://the-internet.herokuapp.com/checkboxes";
    }

    @BeforeMethod
    public void init(){
        driver = new ChromeDriver();
        driver.get(getPageUrl());
        checkboxes = driver.findElements(By.cssSelector("[type=checkbox]"));
    }

    @Test
    public void firstBoxNegativeTest(){
        boolean result = checkboxes.getFirst().isSelected();
        boolean expectedResult = false;

        Assert.assertEquals(result, expectedResult);
    }

    @Test
    public void firstBoxPositiveTest(){
        checkboxes.getFirst().click();
        boolean result = checkboxes.getFirst().isSelected();
        boolean expectedResult = true;

        Assert.assertEquals(result, expectedResult);
    }

    @Test
    public void secondBoxPositiveTest(){
        boolean result = checkboxes.get(1).isSelected();
        boolean expectedResult = true;

        Assert.assertEquals(result, expectedResult);
    }

    @Test
    public void secondBoxNegativeTest(){
        checkboxes.get(1).click();
        boolean result = checkboxes.get(1).isSelected();
        boolean expectedResult = false;

        Assert.assertEquals(result, expectedResult);
    }
}
