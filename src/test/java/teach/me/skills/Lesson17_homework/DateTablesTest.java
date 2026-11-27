package teach.me.skills.Lesson17_homework;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import teach.me.skills.BaseTest;

public class DateTablesTest extends BaseTest {

    @BeforeMethod
    public void openBrowser() {
        driver.get("https://the-internet.herokuapp.com/tables");
    }

    @Test(testName = "Проверка орфографии")
    public void tablesCheckTest() {
        Assert.assertEquals(
                driver.findElement(By.xpath("//table[1]//tr[1]/td[1]")).getText(),
                "Smith",
                "Первая ячейка первой строки должна содержать Smith"
        );

        Assert.assertEquals(
                driver.findElement(By.xpath("//table[1]//tr[1]/td[2]")).getText(),
                "John",
                "Вторая ячейка первой строки должна содержать John"
        );

        Assert.assertEquals(
                driver.findElement(By.xpath("//table[1]//tr[2]/td[1]")).getText(),
                "Bach",
                "Первая ячейка второй строки должна содержать Bach"
        );

        Assert.assertEquals(
                driver.findElement(By.xpath("//table[1]//tr[2]/td[2]")).getText(),
                "Frank",
                "Вторая ячейка второй строки должна содержать Frank"
        );
    }
}
