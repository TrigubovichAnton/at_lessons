package teach.me.skills.lesson24;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import teach.me.skills.BaseTest;
import teach.me.skills.pages.LoginPage;
import teach.me.skills.pages.ProductsPage;

import static java.sql.DriverManager.getDriver;

public class Lesson24 extends BaseTest {

    @BeforeMethod
    public void initPages() {
        loginPage = new LoginPage(driver);
        productsPage = new ProductsPage(driver);
    }

    @Test(testName = "Тестирование функционала логин")
    public void loginTest() {
        String username = "standard_user";
        String password = "secret_sauce";

        openPage(SWAG_LABS_LOGIN_PAGE_URL);
        //Здесь можно описать поразному. На пример в одну строчку.
        // loginPage.sendKeysUsername(username).sendKeysPassword(password).clickOnLoginButton();
        loginPage
                .sendKeysUsername(username)
                .sendKeysPassword(password)
                .clickOnLoginButton();

        Assert.assertTrue(
                productsPage.isHeaderLaberDisplayed(),
                "Хэдер лэйбл должен присутствовать на странице"
        );
    }

    @Test
    public void productCheckTest(){
        String username = "standard_user",
                password = "secret_sauce",
                productName = "Sauce Labs Backpack",
                productDescription = "carry.allTheThings() with the sleek, streamlined Sly Pack that melds uncompromising style with unequaled laptop and tablet protection.",
                productPrice = "29.99";

        openPage(SWAG_LABS_LOGIN_PAGE_URL);
        //Здесь можно описать поразному. На пример в одну строчку.
        // loginPage.sendKeysUsername(username).sendKeysPassword(password).clickOnLoginButton();
        loginPage
                .sendKeysUsername(username)
                .sendKeysPassword(password)
                .clickOnLoginButton();

        productsPage.verifyProductByName(productName, productDescription, productPrice);

    }
}
