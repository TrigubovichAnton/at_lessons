package teach.me.skills.ui.tests.lesson_24;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import teach.me.skills.ui.tests.BaseTest;
import teach.me.skills.project.swag.labs.dto.ProductDTO;
import teach.me.skills.project.swag.labs.pages.LoginPage;
import teach.me.skills.project.swag.labs.pages.ProductsPage;

import java.io.File;

import static teach.me.skills.framework.driver_manager.DriverManager.getDriver;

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
                password = "secret_sauce";

        ProductDTO productDTO = new ProductDTO(
                "Sauce Labs Bolt T-Shirt",
                "Get your testing superhero on with the Sauce Labs bolt T-shirt. From American Apparel, 100% ringspun combed cotton, heather gray with red bolt.",
                "$15.99", new File(""));
        openPage(SWAG_LABS_LOADING_PAGE_URL);
        loginPage
                .sendUsername(username)
                .sendPassword(password)
                .clickOnLoginButton();

        productsPage.verifyProductByName(productDTO.getProductName(), productDTO.getProductDescription(), productDTO.getProductPrice());
    }
}
