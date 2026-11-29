package lesson21homework;

import org.example.bug.bug.pages.LoginPage;
import org.example.bug.bug.pages.ProductPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import java.util.stream.Stream;

public class ParameterizedTest {
    ChromeDriver driver;
    LoginPage loginPage;
    ProductPage productPage;
    @BeforeEach
    public void login(){
        driver = new ChromeDriver();
        loginPage = new LoginPage(driver);
        loginPage.getLoginPage();
        productPage = new ProductPage(driver);
    }
    @org.junit.jupiter.params.ParameterizedTest
    @MethodSource("differentUsers")
    public void loginByDifferentUsers(String username, String password){
loginPage.loginByUsernameAndPawword(username, password);
        String Title = productPage.getHeaderText();
        Assert.assertEquals(Title,"Swag Labs","Ошибка: не совпадает заголовок сайта");
    }
    public static Stream<Arguments> differentUsers(){
return Stream.of(
        Arguments.of("standard_user","secret_sauce"),
        Arguments.of("locked_out_user","secret_sauce"),
        Arguments.of("problem_user","secret_sauce"),
        Arguments.of("performance_glitch_user","secret_sauce"),
        Arguments.of("error_user","secret_sauce"),
        Arguments.of("visual_user","secret_sauce")
);
    }
    @AfterEach
    public void closeBrowser(){
        driver.quit();
    }
}
