package lesson19test;

import base.BaseTest;
import org.example.bug.bug.pages.LoginPage;
import org.example.bug.bug.pages.ProductPage;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;


public class Lesson19Test extends BaseTest {

    LoginPage loginPage;
    ProductPage productsPage;

    @Test
    public void test(){
        driver = new ChromeDriver();
        loginPage = new LoginPage(driver);
        productsPage = new ProductPage(driver);

        String username = "standard_user",
                password = "secret_sauce";
        driver.get("https://www.saucedemo.com/");
//        driver.findElement(By.xpath("//*[@id='user-name']")).sendKeys("standard_user");
//        driver.findElement(By.xpath("//*[@id='password']")).sendKeys("secret_sauce");
//        driver.findElement(By.xpath("//*[@id='login-button']")).click();
        loginPage.loginByUsernameAndPawword(username,password);
//        WebElement actualTitle = driver.findElement(By.xpath("//*[@id='header_container']/div[1]/div[2]/div)"));
        String Title = productsPage.getHeaderText();
        Assert.assertEquals(Title,"Swag Labs","error");
    }
}
