package teach.me.skills.homework_19;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import teach.me.skills.BaseTest;
import teach.me.skills.swag_labs.pages.CartPage;
import teach.me.skills.swag_labs.pages.ProductsPage;

public class ItemCheckTest extends BaseTest {
    private static final String BACKPACK_NAME = "Sauce Labs Backpack";
    private static final String BACKPACK_DESCRIPTION = "carry.allTheThings() with the sleek, streamlined Sly Pack that melds uncompromising style with unequaled laptop and tablet protection.";
    private static final String BACKPACK_PRICE = "$29.99";

    private ProductsPage productsPage;

    @BeforeMethod
    public void setUpProductsPage() {
        loginAsStandardUser();
        productsPage = new ProductsPage(driver);
    }

    @Test(testName = "Проверка товара в корзине")
    public void cartDisplaysAddedProductTest() {
        productsPage.addProductToCartByProductName(BACKPACK_NAME);
        CartPage cartPage = productsPage.openCart();

        Assert.assertTrue(cartPage.isCartPageDisplayed(), "После открытия должна отображаться страница корзины");
        Assert.assertEquals(cartPage.getCartItemsCount(), 1, "В корзине должен быть один товар");
        Assert.assertEquals(cartPage.getCartBadgeCount(), 1, "Счётчик корзины должен показывать один товар");
        Assert.assertEquals(cartPage.getProductNames().get(0), BACKPACK_NAME, "В корзине должен отображаться Backpack");
        Assert.assertEquals(cartPage.getProductDescription(BACKPACK_NAME), BACKPACK_DESCRIPTION, "Описание Backpack должно совпадать с ожидаемым");
        Assert.assertEquals(cartPage.getProductPrice(BACKPACK_NAME), BACKPACK_PRICE, "Цена Backpack должна совпадать с ожидаемой");
        Assert.assertEquals(cartPage.getProductQuantity(BACKPACK_NAME), "1", "Количество Backpack должно быть равно 1");
        Assert.assertTrue(cartPage.isRemoveButtonDisplayed(BACKPACK_NAME), "Для Backpack должна отображаться кнопка удаления");
    }
}
