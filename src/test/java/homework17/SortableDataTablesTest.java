package homework17;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class SortableDataTablesTest {
    ChromeDriver driver;
    @BeforeTest
    public void init(){
        driver=new ChromeDriver();
    }
    @AfterTest
    public void exit(){
        driver.quit();
    }
    @Test(testName = "f. * Sortable Data Tables")
    public void dataTablesTest(){
        driver.get("https://the-internet.herokuapp.com/tables");
        WebElement text = driver.findElement(By.xpath("//table[1]//tbody[1]//tr[1]//td[1]"));
        Assert.assertEquals(text.getText(), "Smith","Фамилия в первой таблице не совпадает с ожидаемой");
        WebElement text1 = driver.findElement(By.xpath("//table[1]//tbody[1]//tr[2]//td[3]"));
        Assert.assertEquals(text1.getText(), "fbach@yahoo.com","Email не совпадает с ожидаемым");
        WebElement text2 = driver.findElement(By.xpath("//table[1]//tbody[1]//tr[3.]//td[4]"));
        Assert.assertEquals(text2.getText(), "$100.00","Сумма не совпадает с ожидаемой");
    }
}
