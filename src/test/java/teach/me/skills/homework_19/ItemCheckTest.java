package teach.me.skills.homework_19;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import teach.me.skills.BaseTest;
import teach.me.skills.pages.CartPage;
import teach.me.skills.pages.LoginPage;
import teach.me.skills.pages.ProductsPage;

public class ItemCheckTest extends BaseTest {
    private static final String BACKPACK_NAME = "Sauce Labs Backpack";
    private static final String BACKPACK_DESCRIPTION = "carry.allTheThings() with the sleek, streamlined Sly Pack that melds uncompromising style with unequaled laptop and tablet protection.";
    private static final String BACKPACK_PRICE = "$29.99";

    private ProductsPage productsPage;

    @BeforeMethod
    public void loginAsStandardUser() {
        openPage(SWAG_LABS_LOGIN_PAGE_URL);
        new LoginPage(driver).loginByUsernameAndPassword("standard_user", "secret_sauce");
        productsPage = new ProductsPage(driver);
    }

    @Test(testName = "Проверка товара в корзине")
    public void cartDisplaysAddedProductTest() {
        productsPage.addProductToCart(BACKPACK_NAME);
        CartPage cartPage = productsPage.openCart();

        Assert.assertTrue(cartPage.isCartPageDisplayed());
        Assert.assertEquals(cartPage.getCartItemsCount(), 1);
        Assert.assertEquals(cartPage.getCartBadgeCount(), 1);
        Assert.assertEquals(cartPage.getProductNames().get(0), BACKPACK_NAME);
        Assert.assertEquals(cartPage.getProductDescription(BACKPACK_NAME), BACKPACK_DESCRIPTION);
        Assert.assertEquals(cartPage.getProductPrice(BACKPACK_NAME), BACKPACK_PRICE);
        Assert.assertEquals(cartPage.getProductQuantity(BACKPACK_NAME), "1");
        Assert.assertTrue(cartPage.isRemoveButtonDisplayed(BACKPACK_NAME));
    }
}
