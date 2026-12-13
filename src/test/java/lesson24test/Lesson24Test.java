package lesson24test;

import lesson19test.BaseTest;
import org.example.bug.bug.pages.LoginPage;
import org.example.bug.bug.pages.ProductPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Lesson24Test extends BaseTest {
    LoginPage loginPage;
    ProductPage productPage;

    @BeforeMethod
    public void initPages() {
        loginPage = new LoginPage(getDriver());
        productPage = new ProductPage(getDriver());
    }

    @Test
    public void loginTest() {
        String username = "standard_user",
                password = "secret_sauce";
        getDriver().get(SWAG_LABS_LOGIN_PAGE_URL);

        loginPage
                .sendLogin(username)
                .sendPassword(password)
                .clickOnLoginButton();
        Assert.assertEquals(productPage.getHeaderText(), "Swag Labs", "error");
    }

    @Test
    public void itemCheckTest() {
        String username = "standard_user",
                password = "secret_sauce",
                productName = "Sauce Labs Bolt T-Shirt",
                description = "Get your testing superhero on with the Sauce Labs bolt T-shirt. From American Apparel, 100% ringspun combed cotton, heather gray with red bolt.",
                price = "$15.99",
                productButtonText = "Add to cart";

        getDriver().get(SWAG_LABS_LOGIN_PAGE_URL);
        loginPage.loginByUsernameAndPawword(username, password);
        productPage.verifyProductByName(productName, description, price, productButtonText);
        Assert.assertEquals(productPage.getHeaderText(), "Swag Labs", "error");
    }
}
