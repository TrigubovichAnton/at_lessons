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
WebElement CssByname =  driver.findElement(By.cssSelector("#login_button_container"));

    }
    @Test(testName = "CssSelector")
    public void test1(){
        driver.get("https://www.saucedemo.com/");
        WebElement CssByid =  driver.findElement(By.cssSelector("#login_button_container"));
        WebElement CssByClassName =  driver.findElement(By.cssSelector(".login_credentials"));
        WebElement CssByName =  driver.findElement(By.cssSelector("[name='login-button']"));
        WebElement CssByClassClass =  driver.findElement(By.cssSelector(".submit-button.btn_action"));
        WebElement CssByClassClassin =  driver.findElement(By.cssSelector(".form_group .input_error.form_input"));
        WebElement CssBytagname =  driver.findElement(By.cssSelector("div"));
        WebElement CssBytatribyte =  driver.findElement(By.cssSelector("[rel='manifest']"));
    }
}

