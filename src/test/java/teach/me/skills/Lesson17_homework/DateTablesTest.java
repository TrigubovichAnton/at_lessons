package teach.me.skills.Lesson17_homework;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class DateTablesTest {
    private ChromeDriver driver;

    @BeforeMethod
    public void openBrowser() {
        driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/tables");
    }

    @AfterMethod
    public void closeBrowser() {
        driver.quit();
    }

    @Test(testName = "Проверка орфографии")
    public void tablesCheckTest() {
        Assert.assertEquals(
                driver.findElement(By.xpath("//table[1]//tr[1]/td[1]")).getText(),
                "Smith"
        );

        Assert.assertEquals(
                driver.findElement(By.xpath("//table[1]//tr[1]/td[2]")).getText(),
                "John"
        );

        Assert.assertEquals(
                driver.findElement(By.xpath("//table[1]//tr[2]/td[1]")).getText(),
                "Bach"
        );

        Assert.assertEquals(
                driver.findElement(By.xpath("//table[1]//tr[2]/td[2]")).getText(),
                "Frank"
        );
    }
}