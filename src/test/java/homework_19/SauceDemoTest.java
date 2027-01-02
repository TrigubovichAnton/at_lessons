package homework_19;

import org.testng.Assert;
import org.testng.annotations.Test;
import teach.me.skills.pages.LoginPage;
import teach.me.skills.pages.ProductsPage;
import teach.me.skills.pages.homework19.CartPage;
import teach.me.skills.pages.homework19.CheckoutPage;

public class SauceDemoTest extends src.test.java.BaseTest {

    @Test
    public void addProductToCartTest() {

        openPage(SWAG_LABS_LOGIN_PAGE_URL);

        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginByUsernameAndPassword("standard_user", "secret_sauce");

        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.addBackpackToCart();
        productsPage.openCart();

        CartPage cartPage = new CartPage(driver);

        Assert.assertTrue(
                cartPage.isBackpackDisplayed(),
                "Товар не найден в корзине!"
        );
    }

    @Test
    public void removeProductFromCartTest() {

        openPage(SWAG_LABS_LOGIN_PAGE_URL);

        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginByUsernameAndPassword("standard_user", "secret_sauce");

        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.addBackpackToCart();
        productsPage.openCart();

        CartPage cartPage = new CartPage(driver);
        cartPage.removeBackpack();

        Assert.assertFalse(
                cartPage.isBackpackDisplayed(),
                "Товар не был удалён!"
        );
    }

    @Test
    public void checkoutTest() {

        openPage(SWAG_LABS_LOGIN_PAGE_URL);

        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginByUsernameAndPassword("standard_user", "secret_sauce");

        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.addBackpackToCart();
        productsPage.openCart();

        CartPage cartPage = new CartPage(driver);
        cartPage.clickCheckout();

        CheckoutPage checkoutPage = new CheckoutPage(driver);

        checkoutPage.fillInformation("Ivan", "Ivanov", "12345");
        checkoutPage.clickContinue();
        checkoutPage.clickFinish();

        Assert.assertTrue(
                checkoutPage.isOrderComplete(),
                "Заказ не был оформлен!"
        );
    }

}
