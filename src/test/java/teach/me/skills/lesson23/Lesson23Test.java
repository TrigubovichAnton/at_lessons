package teach.me.skills.lesson23;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import teach.me.skills.BaseTest;
import teach.me.skills.pages.LoginPage;
import teach.me.skills.pages.ProductsPage;

public class Lesson23Test extends BaseTest {

    private LoginPage loginPage;
    private ProductsPage productsPage;

    @BeforeMethod
    public void initPages() {
        loginPage = new LoginPage(getDriver());
        productsPage = new ProductsPage(getDriver());
    }

    @Test(testName = "Сортировка товаров по убыванию цены")
    public void productsAreSortedByPriceDescendingTest() {
        String username = "standard_user";
        String password = "secret_sauce";

        openPage(SWAG_LABS_LOGIN_PAGE_URL);
        loginPage.loginByUsernameAndPassword(username, password);

        productsPage.sortProductsByPriceHighToLow();

        double firstProductPrice = productsPage.getProductPrice(0);
        double secondProductPrice = productsPage.getProductPrice(1);

        Assert.assertTrue(
                firstProductPrice > secondProductPrice,
                "При сортировке по убыванию цена первого товара должна быть больше цены второго. "
                        + "Первая цена: " + firstProductPrice
                        + ", вторая цена: " + secondProductPrice
        );
    }
}
