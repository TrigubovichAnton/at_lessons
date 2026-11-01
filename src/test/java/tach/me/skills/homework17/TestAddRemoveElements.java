package tach.me.skills.homework17;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.util.List;

public class TestAddRemoveElements extends StartStopWebdriver {

    @BeforeMethod
    public void runWebdriver(){
        super.runWebdriver("//a[@href='/add_remove_elements/']");
    }

    @Test
    public void addRemoveElements(){
        WebElement buttonAdd = driver.findElement(By.xpath("//button[text()='Add Element']"));

        buttonAdd.click();
        buttonAdd.click();
        //Создаем список из элементов
        List <WebElement> buttonDelete = driver.findElements(By.xpath("//button[text()='Delete']"));
        buttonDelete.get(0).click();
        //Проверяем количество элементов после удаления
        buttonDelete = driver.findElements(By.xpath("//button[text()='Delete']"));
        Assert.assertEquals(buttonDelete.size(), 1);
    }

    @AfterMethod
    public void stopWebdriver(){
        super.stopWebdriver();
    }
}
