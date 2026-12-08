package lesson22test;

import lesson19test.BaseTest;
import lesson19test.OldBaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import static java.sql.DriverManager.getDriver;

public class Lesson22test extends OldBaseTest {
    @Test
    public void test1(){
        System.out.println(System.getProperty("browserName"));
    }
    @Test
    public void softAssertsTest() {
        getDriver().get("https://the-internet.herokuapp.com/checkboxes");

        WebElement checkbox1 = getDriver().findElement(By.xpath("//input[1]"));
        WebElement checkbox2 = getDriver().findElement(By.xpath("//input[2]"));
        checkbox1.getAttribute("checked");
        checkbox2.getAttribute("checked");

        Assert.assertNull(checkbox1.getAttribute("checked"), "Чекбокс1 должен быть не выбран");
        Assert.assertEquals(checkbox2.getAttribute("checked"), "true", "Чекбокс2 должен быть выбран");

        SoftAssert softAssert = new SoftAssert();
        softAssert.assertNotNull(checkbox1.getAttribute("checked"), "Чекбокс1 должен быть не выбран");
        softAssert.assertEquals(checkbox2.getAttribute("checked"), "false", "Чекбокс2 должен быть выбран");
        softAssert.assertAll();
    }
}
