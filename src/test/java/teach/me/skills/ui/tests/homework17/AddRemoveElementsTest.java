package teach.me.skills.ui.tests.homework17;

import io.qameta.allure.Epic;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import teach.me.skills.ui.tests.BaseTest;

import java.util.List;

import static teach.me.skills.framework.driver_manager.DriverManager.getDriver;

public class AddRemoveElementsTest extends BaseTest {

    @Epic("Epic")
    @Test
    public void addRemoveElementsTest(){
        openPage(THE_INTERNET_PAGE_URL);
        WebElement link = getDriver().findElement(By.xpath("//a[@href='/add_remove_elements/']"));
        link.click();

        WebElement buttonAdd = getDriver().findElement(By.xpath("//button[text()='Add Element']"));
        buttonAdd.click();
        buttonAdd.click();
        //Создаем список из элементов
        List <WebElement> buttonDelete = getDriver().findElements(By.xpath("//button[text()='Delete']"));
        buttonDelete.get(0).click();
        //Проверяем количество элементов после удаления
        buttonDelete = getDriver().findElements(By.xpath("//button[text()='Delete']"));
        Assert.assertEquals(buttonDelete.size(), 1, "На странице должна быть одна кнопка 'Delete'");
    }

}
