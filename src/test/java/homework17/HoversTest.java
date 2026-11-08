package homework17;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class HoversTest {
    ChromeDriver driver;
    @BeforeTest
    public void init(){
        driver=new ChromeDriver();
    }
    @AfterTest
    public void exit(){
        driver.quit();
    }
    @Test(testName = "g. * Hovers")
    public void selectProfileTest(){
        driver.get("https://the-internet.herokuapp.com/hovers");
        WebElement avatar = driver.findElement(By.xpath("(//img[@src='/img/avatar-blank.jpg'])[1]"));
        Actions actions = new Actions(driver);
        actions.moveToElement(avatar).perform();
        WebElement user1 = driver.findElement(By.xpath("//*[text()='name: user1']"));
        Assert.assertEquals(user1.getText(),"name: user1","Текст имени пользователя не совпадает");
        WebElement ViewProfileLink = driver.findElement(By.xpath("//*[@href='/users/1']"));
        ViewProfileLink.click();
        WebElement title =  driver.findElement(By.xpath("//*[text()='Not Found']"));
        Assert.assertEquals(title.getText(),"Not Found","Ошибка Not Found не появилась");
    }
}
