package teach.me.skills.lesson18;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

public class AddRemoveElementsTest {

    ChromeDriver driver;

    @Test(testName = "Тест функционал Add/Remove Elements")
    public void addRemoveElementsTest() {
        driver = new ChromeDriver();

        driver.get("https://the-internet.herokuapp.com/");
        driver.findElement(By.xpath("//*[text() = 'Add/Remove Elements']")).click();

        driver.findElement(By.xpath("//button[text()='Add Element']")).click();
        driver.findElement(By.xpath("//button[text()='Add Element']")).click();
        int countAfterAdd = driver.findElements(By.xpath("//button[text()='Delete']")).size();
        Assert.assertEquals(countAfterAdd, 2,
                "Проверка Add/Remove Elements. После добавления двух элементов должно быть 2 кнопки Delete");

        driver.findElement(By.xpath("//button[text()='Delete']")).click();
        int countAfterDelete = driver.findElements(By.xpath("//button[text()='Delete']")).size();
        Assert.assertEquals(countAfterDelete, 1,
                "Проверка Add/Remove Elements. После удаления одного элемента должна остаться 1 кнопка Delete");
    }

    @AfterMethod(alwaysRun = true)
    public void close() {
        driver.quit();
    }
}