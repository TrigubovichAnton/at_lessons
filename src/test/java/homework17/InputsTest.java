package homework17;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class InputsTest {
    ChromeDriver driver;
    @BeforeTest
    public void init(){
        driver=new ChromeDriver();
    }
    @AfterTest
    public void exit(){
        driver.quit();
    }
    @Test(testName = "d. Inputs")
    public void inputsFunctionalityTest(){
        String inputsNumbers = "123";
        driver.get("https://the-internet.herokuapp.com/inputs");
        WebElement input = driver.findElement(By.tagName("input"));
        input.sendKeys(inputsNumbers, Keys.ARROW_UP);
        input.clear();
        input.sendKeys(inputsNumbers, Keys.ARROW_DOWN);
        input.clear();
        input.sendKeys("qwerty");
    }
}
