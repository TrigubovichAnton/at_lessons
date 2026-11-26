package teach.me.skills.ui.tests.lesson24;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import teach.me.skills.project.swag.labs.dto.ProductDTO;
import teach.me.skills.project.swag.labs.pages.LoginPage;
import teach.me.skills.project.swag.labs.pages.ProductsPage;
import teach.me.skills.ui.tests.BaseTest;

import java.io.File;

import static teach.me.skills.framework.driver_manger.DriverManager.getDriver;

public class Lesson24Test extends BaseTest {

    LoginPage loginPage;
    ProductsPage productsPage;

    @BeforeMethod
    public void initPages() {
        loginPage = new LoginPage(getDriver());
        productsPage = new ProductsPage(getDriver());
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

        productsPage.waitPageOpen();
        Assert.assertFalse(
                productsPage.isHeaderLabelDisplayed(),
                "Хэдер лэйбл должен присутствовать на странице"
        );
    }

    @Test
    public void productTest() {
        ProductDTO productByBuilder = ProductDTO.builder()
                .productName("Sauce Labs Backpack")
                .productDescription("carry.allTheThings() with the sleek, streamlined Sly Pack that melds uncompromising style with unequaled laptop and tablet protection.")
                .productPrice("$29.99")
                .build();

        ProductDTO product = new ProductDTO("name", "desc", "prce", "button", new File(""));
        ProductDTO product1 = new ProductDTO("name", "desc", "prce", "button", new File(""));
        ProductDTO productNoArgs = new ProductDTO();
        System.out.println(productNoArgs.equals(product));
        Assert.assertEquals(product, product1);
    }
}
