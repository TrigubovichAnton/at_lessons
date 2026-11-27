package teach.me.skills.Lesson17_homework;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import teach.me.skills.BaseTest;

public class ElementsTest extends BaseTest {

    @BeforeMethod
    public void openBrowser() {
        driver.get("https://the-internet.herokuapp.com/add_remove_elements/");
    }

    @Test(testName = "Добавление и удаление элемента")
    public void ElementsCheckTest() {
        driver.findElement(By.xpath("//*[@id=\"content\"]/div/button")).click();
        driver.findElement(By.xpath("//*[@id=\"content\"]/div/button")).click();
        driver.findElement(By.xpath("//button[text()='Delete']")).click();
        int count = driver.findElements(By.xpath("//button[text()='Delete']")).size();
        Assert.assertEquals(count, 1, "После удаления одного элемента должна остаться одна кнопка Delete");
    }
}
