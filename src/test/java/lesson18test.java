import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class lesson18test {
    ChromeDriver driver;
    @BeforeTest
    public void init() {
        driver = new ChromeDriver();
    }
    @AfterMethod
    public void closeBrowser(){

        driver.quit();
    }
   @Test
    public void test(){
driver.get("https://www.saucedemo.com/");
WebElement Byid = driver.findElement(By.id("login_credentials"));
WebElement ByclassName =   driver.findElement(By.className("login_credentials"));
WebElement Byname =  driver.findElement(By.name("login-button"));
    }

}

