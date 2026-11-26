package lesson.Test24;

import lesson.Test19.BaseTest;
import lesson.Test23.AllureTestNgListener;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductsPage;

@Listeners(AllureTestNgListener.class)
public class Lesson24Test extends BaseTest {

    LoginPage loginPage;
    ProductsPage productsPage;

    @BeforeMethod
    public void initPages() {
        loginPage = new LoginPage(driver);
        productsPage = new ProductsPage(driver);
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
                "Хэдер лэйбл должен присутствовать на странице");
    }

    @Test
    public void productCheckTest() {
        String username = "standard_user",
                password = "secret_sauce",
                productName = "Sauce Labs Bolt T-Shirt",
                productDescription = "Get your testing superhero on with the Sauce Labs bolt T-shirt." +
                        " From American Apparel, 100% ringspun combed cotton, heather gray with red bolt.",
                productPrice = "$15.99",
                productButtonText = "Add to cart";


        openPage(SWAG_LABS_LOGIN_PAGE_URL);
        loginPage
                .sendLogin(username)
                .sendPassword(password)
                .clickOnLoginButton();

        productsPage.verifyProductByName(productName, productDescription, productPrice, productButtonText);

    }

}
