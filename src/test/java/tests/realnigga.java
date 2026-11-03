package tests;

import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pages.LoginPage;
import pages.ProductPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;


public class realnigga {
    ChromeDriver driver;
    LoginPage loginPage;
    ProductPage productsPage;

    @BeforeMethod
    public void init() {
        ChromeOptions chromeOptions = new ChromeOptions();
        Map<String, Object> expOptions = new HashMap<>();
        expOptions.put("profile.password_manager_leak_detection", false);
        chromeOptions.setExperimentalOption("prefs", expOptions);
        driver = new ChromeDriver(chromeOptions);
        driver.manage().window().maximize();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @AfterMethod
    public void closeBrowser() {
        driver.quit();
    }

    @Test
    public void test(){
        driver = new ChromeDriver();
        loginPage = new LoginPage(driver);
        productsPage = new ProductPage(driver);

        String username = "standard_user",
                password = "secret_sauce";
        driver.get("https://www.saucedemo.com/");
//        driver.findElement(By.xpath("//*[@id='user-name']")).sendKeys("standard_user");//        driver.findElement(By.xpath("//*[@id='password']")).sendKeys("secret_sauce");//        driver.findElement(By.xpath("//*[@id='login-button']")).click();
        loginPage.loginByUsernameAndPawword(username,password);
//        WebElement actualTitle = driver.findElement(By.xpath("//*[@id='header_container']/div[1]/div[2]/div)"));
        String Title = productsPage.getHeaderText();
        Assert.assertEquals(Title,"Swag Labs","error");
    }
}