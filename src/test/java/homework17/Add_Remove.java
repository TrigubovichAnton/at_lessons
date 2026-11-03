package homework17;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Add_Remove {

    ChromeDriver driver;
    @BeforeTest
    public void init(){

        driver=new ChromeDriver();
    }
    @AfterTest
    public void exit(){
        driver.quit();
    }
    @Test(testName = "a. Add/Remove Elements")
    public void testA(){
        driver.get("https://the-internet.herokuapp.com/add_remove_elements/");
        driver.findElement(By.xpath("//button[@onclick='addElement()']")).click();
        driver.findElement(By.xpath("//button[@onclick='addElement()']")).click();
        driver.findElement(By.xpath("(//button[@class='added-manually'])[1]")).click();
        int countDelete = driver.findElements(By.xpath("//button[@class='added-manually']")).size();
        System.out.println(countDelete);
    }
}
