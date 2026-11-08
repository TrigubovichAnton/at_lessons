package homework17;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.util.List;

public class DropdownTest {
    ChromeDriver driver;
    @BeforeTest
    public void init(){
        driver=new ChromeDriver();
    }
    @AfterTest
    public void exit(){
        driver.quit();
    }
    @Test(testName = "c. Dropdown")
    public void dropdownSelectionTest(){
        String value1 = "1";
        String value2 = "2";
        driver.get("https://the-internet.herokuapp.com/dropdown");
        WebElement dropDown =  driver.findElement(By.cssSelector("[id='dropdown']"));
        Select select = new Select(dropDown);
        List<WebElement> elements = select.getOptions();
        Assert.assertEquals(elements.size(),3,"Неверное количество элементов в списке");
        select.selectByValue(value1);
        Assert.assertEquals(select.getFirstSelectedOption().getAttribute("value"),value1,"Первый элемент не выбран");
        select.selectByValue(value2);
        Assert.assertEquals(select.getFirstSelectedOption().getAttribute("value"),value2,"Второй элемент не авбран");
    }
}
