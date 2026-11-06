package teach.me.skills.homework_19;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import teach.me.skills.BaseTest;
import teach.me.skills.pages.CartPage;
import teach.me.skills.pages.LoginPage;
import teach.me.skills.pages.ProductsPage;

public class DeleteItemTest extends BaseTest {
    private static final String BACKPACK_NAME = "Sauce Labs Backpack";
    private static final String BIKE_LIGHT_NAME = "Sauce Labs Bike Light";

    private ProductsPage productsPage;

    @BeforeMethod
    public void loginAsStandardUser() {
        openPage(SWAG_LABS_LOGIN_PAGE_URL);
        new LoginPage(driver).loginByUsernameAndPassword("standard_user", "secret_sauce");
        productsPage = new ProductsPage(driver);
    }

    @Test(testName = "Удаление товара из корзины")
    public void removeBikeLightFromCartTest() {
        productsPage.addProductToCart(BACKPACK_NAME);
        productsPage.addProductToCart(BIKE_LIGHT_NAME);
        CartPage cartPage = productsPage.openCart();

        Assert.assertEquals(cartPage.getCartItemsCount(), 2);
        Assert.assertEquals(cartPage.getCartBadgeCount(), 2);
        Assert.assertTrue(cartPage.getProductNames().contains(BACKPACK_NAME));
        Assert.assertTrue(cartPage.getProductNames().contains(BIKE_LIGHT_NAME));

        cartPage.clickRemoveShoppingButton();

        Assert.assertEquals(cartPage.getCartItemsCount(), 1);
        Assert.assertEquals(cartPage.getProductNames().get(0), BACKPACK_NAME);
        Assert.assertFalse(cartPage.getProductNames().contains(BIKE_LIGHT_NAME));
        Assert.assertEquals(cartPage.getCartBadgeCount(), 1);
    }
}
