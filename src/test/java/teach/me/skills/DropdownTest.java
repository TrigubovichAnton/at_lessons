package teach.me.skills;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class DropdownTest {

    @Test(testName = "Тест функционал Dropdown")
    public void dropdownTest() {
        ChromeDriver driver = new ChromeDriver();
            driver.get("https://the-internet.herokuapp.com/");
            driver.findElement(By.xpath("//*[text() = 'Dropdown']")).click();

            Select dropdown = new Select(driver.findElement(By.id("dropdown")));

            List<String> options = dropdown.getOptions().stream().map(o -> o.getText().trim()).toList();
            Assert.assertEquals(options, List.of("Please select an option", "Option 1", "Option 2"),
                    "Проверка Dropdown. В дроп-дауне должны быть все три элемента");

            dropdown.selectByIndex(1);
            Assert.assertEquals(dropdown.getFirstSelectedOption().getText(), "Option 1",
                    "Проверка Dropdown. Должен быть выбран Option 1");

            dropdown.selectByIndex(2);
            Assert.assertEquals(dropdown.getFirstSelectedOption().getText(), "Option 2",
                    "Проверка Dropdown. Должен быть выбран Option 2");
             driver.quit();
        }
    }
