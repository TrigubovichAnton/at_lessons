package lesson.Test17;


import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

public class Lesson17Test {

    ChromeDriver driver;



    @Test
    public void selectTest(){
        driver.get("https://the-internet.herokuapp.com/dropdown");

        WebElement dropdownElements = driver.findElement(By.id("dropdown"));
        Select select = new Select(dropdownElements);
        select.selectByVisibleText("Option 1");
        select.selectByIndex(2);
        select.selectByValue("1");


    }

    @AfterMethod
    public void closeBrowser() {
        driver.quit();
    }
}
