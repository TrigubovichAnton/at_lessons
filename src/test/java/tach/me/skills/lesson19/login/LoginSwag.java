package tach.me.skills.lesson19.login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import teach.me.skills.pages.BasePage;
import teach.me.skills.pages.LoginPage;
import teach.me.skills.pages.ProductsPage;

public class LoginSwag extends BaseTest {

    protected FirefoxDriver driver;
    LoginPage loginPage;
    ProductsPage productsPage;

    @BeforeMethod
    public void initPages() {
        loginPage = new LoginPage(driver);
        productsPage = new ProductsPage(driver);
    }


    @Test(testName = "Тестирование функционала логин")
    public void loginTest() {
        String username = "standard_user";
              String   password = "secret_sauce";

        openPage(SWAG_LABS_LOGIN_PAGE_URL);
        loginPage.loginByUsernameAndPassword(username, password);

        Assert.assertTrue(
                productsPage.isHeaderLaberDisplayed(),
                "Хэдер лэйбл должен присутствовать на странице"
        );
    }
}
