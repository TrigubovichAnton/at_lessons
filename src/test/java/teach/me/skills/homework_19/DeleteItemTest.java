package teach.me.skills.homework_19;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import teach.me.skills.BaseTest;
import teach.me.skills.swag_labs.pages.CartPage;
import teach.me.skills.swag_labs.pages.ProductsPage;

import java.util.List;

public class DeleteItemTest extends BaseTest {
    private static final String BACKPACK_NAME = "Sauce Labs Backpack";
    private static final String BIKE_LIGHT_NAME = "Sauce Labs Bike Light";

    private ProductsPage productsPage;

    @BeforeMethod
    public void setUpProductsPage() {
        loginAsStandardUser();
        productsPage = new ProductsPage(driver);
    }

    @Test(testName = "Удаление товара из корзины")
    public void removeBikeLightFromCartTest() {
        productsPage.addProductToCartByProductName(BACKPACK_NAME);
        productsPage.addProductToCartByProductName(BIKE_LIGHT_NAME);
        CartPage cartPage = productsPage.openCart();

        cartPage.clickRemoveShoppingButton();

        Assert.assertEquals(
                cartPage.getCartItemsCount(),
                1,
                "После удаления Bike Light в корзине должен остаться один товар"
        );
        List<String> names = cartPage.getProductNames();
        Assert.assertTrue(
                names.contains(BACKPACK_NAME),
                "Список не содержит значение '" + BACKPACK_NAME + "'. Текущий список: " + names
        );
        Assert.assertFalse(
                names.contains(BIKE_LIGHT_NAME),
                "Список не должен содержать значение '" + BIKE_LIGHT_NAME + "'. Текущий список: " + names
        );
        Assert.assertEquals(
                cartPage.getCartBadgeCount(),
                1,
                "После удаления счётчик корзины должен показывать один товар"
        );
    }
}
