package tach.me.skills;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class Lesson17 {

    FirefoxDriver driver;

    @Test
    public void selectTest(){
        driver = new FirefoxDriver();
        driver.get("https://the-internet.herokuapp.com/dropdown");
        WebElement dropDownElement = driver.findElement(By.id("dropdown"));
        Select select  = new Select(dropDownElement);

        select.selectByIndex(2);
        select.selectByValue("1");

        driver.quit();
    }
}
