package teach.me.skills.lesson24;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import teach.me.skills.BaseTest;
import teach.me.skills.dto.ProductDTO;
import teach.me.skills.pages.LoginPage;
import teach.me.skills.pages.ProductsPage;

import java.io.File;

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
