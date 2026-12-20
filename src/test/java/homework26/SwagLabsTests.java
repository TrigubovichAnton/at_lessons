package homework26;

import lesson19test.BaseTest;
import org.example.bug.bug.project.swag.labs.pages.CartPage;
import org.example.bug.bug.project.swag.labs.pages.LoginPage;
import org.example.bug.bug.project.swag.labs.pages.ProductPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static org.example.bug.bug.framework.driver_manager.DriverManager.getDriver;


public class SwagLabsTests extends BaseTest {
    ProductPage productPage;
    LoginPage loginPage;
    CartPage cartPage;

    @BeforeMethod
    public void setup() {
        loginPage = new LoginPage(getDriver());
        productPage = new ProductPage(getDriver());
        cartPage = new CartPage(getDriver());
        openPage(SWAG_LABS_LOGIN_PAGE_URL);
    }

    @Test(testName = "Проверка авторизации пользователя")
    public void authorizationTest() {
        loginPage.loginByUsernameAndPasswordByElements();
        Assert.assertEquals(productPage.getHeaderText(), "Swag Labs", "Заголовок страницы товаров не совпадает с ожидаемым");
    }

    @Test(testName = "Проверка сортировки товаров")
    public void sortTest() {
        loginPage.loginByUsernameAndPasswordByElements();
        productPage.sortHightToLow();
        Assert.assertEquals(productPage.getActiveOptionText(), "Price (high to low)", "Текст сортировки не совпадает");
    }

    @Test(testName = "Проверка оформления заказа")
    public void Test() {
        loginPage.loginByUsernameAndPasswordByElements();
        productPage.AddToCartBackpack();
        Assert.assertEquals(productPage.getCartAriaLabel(), "Cart, 1 items", "В корзине должен быть 1 товар");
        productPage.clickCart();
        cartPage.waitPageOPen();
        Assert.assertEquals(cartPage.getPageTitleText(), "Your Cart", "Заголовок страницы корзины не совпадает с ожидаемым");
        cartPage.clickCheckout();
        Assert.assertTrue(
                getDriver().getCurrentUrl().contains("checkout-step-one.html"), "Не произошёл переход на страницу ввода данных покупателя");
        cartPage.sendFirstName();
        cartPage.sendSecondtName();
        cartPage.sendPostCode();
        cartPage.clickContinueButton();
        Assert.assertTrue(
                getDriver().getCurrentUrl().contains("checkout-step-two.html"), "Не произошёл переход на страницу проверки");
        cartPage.clickFinishButton();
        Assert.assertEquals(cartPage.getCompleteHeader(), "Thank you for your order!", "Сообщение не совпадает с ожидаемым");
    }
}
