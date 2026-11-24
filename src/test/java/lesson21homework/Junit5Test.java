package lesson21homework;

import lesson19test.BaseTest;
import org.example.bug.bug.pages.LoginPage;
import org.example.bug.bug.pages.ProductPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.time.Duration;

public class Junit5Test extends BaseTest {
    ChromeDriver driver;
    LoginPage loginPage;
    ProductPage productPage;
    WebDriverWait wait ;
    String username = "standard_user",
            password = "secret_sauce";
    @BeforeEach
    public void login(){
        driver = new ChromeDriver();
        loginPage = new LoginPage(driver);
        driver.get(SWAG_LABS_LOGIN_PAGE_URL);
        loginPage.loginByUsernameAndPawword(username,password);
        productPage = new ProductPage(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        productPage.getHeaderText();
        Assertions.assertEquals(productPage.getHeaderText(),"Swag Labs","Ошибка: заголовок не соответствует ожидаемому");
    }
    @Test
    public void logOutTest(){
productPage.clickBurgerMenu();
wait.until(ExpectedConditions.visibilityOf(productPage.logoutButtonElement()));
productPage.logOut();
Assertions.assertEquals(SWAG_LABS_LOGIN_PAGE_URL,driver.getCurrentUrl());
    }
    @AfterEach
    public void closeBrowser(){
        driver.quit();
    }
}
