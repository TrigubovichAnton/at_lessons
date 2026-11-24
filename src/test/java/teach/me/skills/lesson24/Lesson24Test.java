package teach.me.skills.lesson24;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import teach.me.skills.BaseTest;
import teach.me.skills.pages.LoginPage;
import teach.me.skills.pages.ProductsPage;
import teach.me.skills.pages.ProductDTO;



public class Lesson24Test extends BaseTest {

    LoginPage loginPage;
    ProductsPage productsPage;

    @BeforeMethod
    public void initPages() {
        loginPage = new LoginPage(driver);
        productsPage = new ProductsPage(driver);
    }
    @AfterMethod(alwaysRun = true)
    public void close() {
        if (driver != null) {
            driver.quit();
        }
    }
    @Test(testName = "Тестирование функционала логин")
    public void loginTest() {
        String username = "standard_user",
                password = "secret_sauce";

        openPage(SWAG_LABS_LOGIN_PAGE_URL);
        loginPage
                .sendLogin(username)
                .sendPassword(password)
                .clickOnLoginButton();

        Assert.assertTrue(
                productsPage.isHeaderLabelDisplayed(),
                "Хедер лэйбл должен присутствовать на странице");
    }

    @Test(testName = "Тестирование товара")
    public void productCheckTest() {
        String username = "standard_user",
                password = "secret_sauce";

        openPage(SWAG_LABS_LOGIN_PAGE_URL);
        loginPage
                .sendLogin(username)
                .sendPassword(password)
                .clickOnLoginButton();

    }

    @Test(testName = "Проверка карточки товара")
    public void productCheckTest2() {
        ProductDTO product = new ProductDTO(
                "Sauce Labs Backpack",
                "carry.allTheThings() with the sleek, streamlined Sly Pack that melds uncompromising style with unequaled laptop and tablet protection.",
                "$29.99",
                true,
                "Add to cart");

        openPage(SWAG_LABS_LOGIN_PAGE_URL);
        loginPage
                .sendLogin("standard_user")
                .sendPassword("secret_sauce")
                .clickOnLoginButton();

        productsPage.verify(product);
    }
}