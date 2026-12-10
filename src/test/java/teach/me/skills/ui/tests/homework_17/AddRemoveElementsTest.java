package teach.me.skills.ui.tests.homework_17;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class AddRemoveElementsTest extends TheInternetTests {

    @Override
    String getPageUrl() {
        return "https://the-internet.herokuapp.com/add_remove_elements/";
    }

    @Test
    public void addRemoveElementTest(){
        driver.findElement(By.xpath("//button[text()='Add Element']")).click();
        driver.findElement(By.xpath("//button[text()='Add Element']")).click();
        driver.findElement(By.xpath("//button[text()='Delete']")).click();

        List<WebElement> elements = driver.findElements(By.className("added-manually"));
        int count = elements.size();

        Assert.assertEquals(count, 1);
    }
}
