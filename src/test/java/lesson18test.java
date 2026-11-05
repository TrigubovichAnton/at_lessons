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
    @Test(testName = "CssSelector2")
    public void test2(){
        driver.get("https://www.saucedemo.com/");
        WebElement  tilda=  driver.findElement(By.cssSelector("[content~='Sauce']"));
        WebElement I =  driver.findElement(By.cssSelector("[data-test|='login']"));
        WebElement start =  driver.findElement(By.cssSelector("[id^='login']"));
        WebElement end =  driver.findElement(By.cssSelector("[id$='button']"));
        WebElement half =  driver.findElement(By.cssSelector("[id*='button']"));

    }
    @Test(testName = "Xpath")
    public void test3(){
        driver.get("https://www.saucedemo.com/");
        WebElement  byId=  driver.findElement(By.xpath("//*[@id='login_credentials']"));
        WebElement byclassname =  driver.findElement(By.xpath("//*[@class='login_credentials_wrap-inner']"));
        WebElement byname =  driver.findElement(By.xpath("//*[@name='login-button']"));
    }
    @Test(testName = "SearchForText")
    public void test4(){
        driver.get("https://www.saucedemo.com/");
        driver.findElement(By.xpath("//*[text()='secret_sauce']"));
        driver.findElement(By.xpath("//*[contains(text(),'secret_')]"));
    }
    @Test(testName = "SearchForPosition")
    public void test5(){
        driver.get("https://www.saucedemo.com/");
        driver.findElement(By.xpath("//br[1]"));
        driver.findElement(By.xpath("//br[last()]"));
    }
    @Test(testName = "Search")
    public void test6(){
        driver.get("https://www.saucedemo.com/");
        driver.findElement(By.xpath("//*[contains(@class,'login_log')]"));
        driver.findElement(By.xpath("//*[starts-with(@class,'login_l')]"));
        driver.findElement(By.xpath("//*[substring-before(@class,'_logo')]"));
    }
}

