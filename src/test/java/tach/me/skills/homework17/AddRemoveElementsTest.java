package tach.me.skills.homework17;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import java.util.List;

import static teach.me.skills.framework.driver_manager.DriverManager.getDriver;

public class AddRemoveElementsTest extends BaseTest {

    @Test
    public void addRemoveElementsTest(){
        WebElement link = driver.findElement(By.xpath("//a[@href='/add_remove_elements/']"));
        link.click();

        WebElement buttonAdd = driver.findElement(By.xpath("//button[text()='Add Element']"));
        buttonAdd.click();
        buttonAdd.click();
        //Создаем список из элементов
        List <WebElement> buttonDelete = driver.findElements(By.xpath("//button[text()='Delete']"));
        buttonDelete.get(0).click();
        //Проверяем количество элементов после удаления
        buttonDelete = driver.findElements(By.xpath("//button[text()='Delete']"));
        Assert.assertEquals(buttonDelete.size(), 1, "На странице должна быть одна кнопка 'Delete'");
    }

}
