package teach.me.skills.lesson24;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import teach.me.skills.BaseTest;
import teach.me.skills.DTO.ProductDTO;
import teach.me.skills.pages.ProductsPage;

import java.io.File;

public class Lesson24Test extends BaseTest {

    private ProductsPage productsPage;

    @BeforeMethod
    public void initPages() {
        productsPage = new ProductsPage(getDriver());
    }

    @Test(testName = "Тестирование функционала логин")
    public void loginTest() {
        loginAsStandardUser();

        Assert.assertTrue(
                productsPage.isHeaderLabelDisplayed(),
                "Хэдер лэйбл должен присутствовать на странице"
        );
    }

    @Test
    public void productCheckTest() {
        ProductDTO product = new ProductDTO(
                "Sauce Labs Bolt T-Shirt",
                "Get your testing superhero on with the Sauce Labs bolt T-shirt."
                        + " From American Apparel, 100% ringspun combed cotton, heather gray with red bolt.",
                "$15.99",
                "Add to cart",
                new File(""));

        loginAsStandardUser();
        productsPage.waitPageOpen();

        Assert.assertTrue(
                productsPage.isHeaderLabelDisplayed(),
                "После авторизации должна открыться страница Products"
        );

        productsPage.verifyProductByName(product);
    }
}
