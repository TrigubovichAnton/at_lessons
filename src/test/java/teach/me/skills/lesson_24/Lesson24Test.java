package teach.me.skills.lesson_24;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import teach.me.skills.BaseTest;
import teach.me.skills.pages.LoginPage;
import teach.me.skills.pages.ProductsPage;

public class Lesson24Test extends BaseTest {

    private static final Logger log = LoggerFactory.getLogger(Lesson24Test.class);
    LoginPage loginPage;
    ProductsPage productsPage;

    @BeforeMethod
    public void initPages(){
        loginPage = new LoginPage(getDriver());
        productsPage = new ProductsPage(getDriver());
    }

    @Test
    public void loginTest(){
        String username = "standard_user",
                password = "secret_sauce";

        openPage(SWAG_LABS_LOADING_PAGE_URL);
        loginPage
                .sendUsername(username)
                .sendPassword(password)
                .clickOnLoginButton();

        Assert.assertTrue(productsPage.isHeaderLabelDisplayed());
    }

    @Test
    public void productCheckTest(){
        String username = "standard_user",
                password = "secret_sauce",
                productName = "Sauce Labs Bolt T-Shirt",
                productDescription = "Get your testing superhero on with the Sauce Labs bolt T-shirt. From American Apparel, 100% ringspun combed cotton, heather gray with red bolt.",
                productPrice = "$15.99";


        openPage(SWAG_LABS_LOADING_PAGE_URL);
        loginPage
                .sendUsername(username)
                .sendPassword(password)
                .clickOnLoginButton();

        productsPage.verifyProductByName(productName, productDescription, productPrice);
    }
}
