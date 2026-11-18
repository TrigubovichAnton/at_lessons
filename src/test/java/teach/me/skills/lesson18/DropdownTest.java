package teach.me.skills.lesson18;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import java.util.List;

public class DropdownTest {

    ChromeDriver driver;

    @Test(testName = "Тест функционал Dropdown")
    public void dropdownTest() {
        String placeholder = "Please select an option";
        String option1 = "Option 1";
        String option2 = "Option 2";

        driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/");
        driver.findElement(By.xpath("//*[text() = 'Dropdown']")).click();

        Select dropdown = new Select(driver.findElement(By.id("dropdown")));

        List<WebElement> options = dropdown.getOptions();
        Assert.assertEquals(options.size(), 3,
                "Проверка Dropdown. В дроп-дауне должны быть все три элемента");
        Assert.assertEquals(options.get(0).getText().trim(), placeholder,
                "Проверка Dropdown. Первый элемент должен быть: " + placeholder);
        Assert.assertEquals(options.get(1).getText().trim(), option1,
                "Проверка Dropdown. Второй элемент должен быть: " + option1);
        Assert.assertEquals(options.get(2).getText().trim(), option2,
                "Проверка Dropdown. Третий элемент должен быть: " + option2);

        dropdown.selectByIndex(1);
        Assert.assertEquals(dropdown.getFirstSelectedOption().getText(), option1,
                "Проверка Dropdown. Должен быть выбран " + option1);

        dropdown.selectByIndex(2);
        Assert.assertEquals(dropdown.getFirstSelectedOption().getText(), option2,
                "Проверка Dropdown. Должен быть выбран " + option2);
    }

    @AfterMethod(alwaysRun = true)
    public void close() {
        driver.quit();
    }
}