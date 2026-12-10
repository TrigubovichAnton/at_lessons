package teach.me.skills.ui.tests.homework_17;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DropdownListTests extends TheInternetTests{
    Select dropdown;

    @Override
    String getPageUrl() {
        return "https://the-internet.herokuapp.com/dropdown";
    }

    private void selectInit(){
        WebElement element = driver.findElement(By.id("dropdown"));
        dropdown = new Select(element);
    }

    @Test
    public void optionsCheck(){
        selectInit();

        List <String> actualOptions= new ArrayList<>();
        for(WebElement option: dropdown.getOptions()){
            actualOptions.add(option.getText());
        }

        List <String> expectedOptions = Arrays.asList("Please select an option", "Option 1", "Option 2");

        Assert.assertEquals(actualOptions, expectedOptions);
    }

    @Test
    public void firstOptionCheck(){
        selectInit();
        dropdown.selectByIndex(1);

        WebElement currentOption = dropdown.getFirstSelectedOption();
        String actualText = currentOption.getText();

        String expectedText = "Option 1";
        Assert.assertEquals(actualText, expectedText);
    }

    @Test
    public void secondOptionCheck(){
        selectInit();
        dropdown.selectByIndex(2);

        WebElement currentOption = dropdown.getFirstSelectedOption();
        String actualText = currentOption.getText();

        String expectedText = "Option 2";
        Assert.assertEquals(actualText, expectedText);
    }
}
