//package teach.me.skills.lesson19;
//
//import org.openqa.selenium.WebDriver;
//import org.testng.Assert;
//import org.testng.annotations.AfterMethod;
//import org.testng.annotations.BeforeMethod;
//import org.testng.annotations.Test;
//import teach.me.skills.BaseTest;
//import teach.me.skills.pages.CartPage;
//import teach.me.skills.pages.LoginPage;
//import teach.me.skills.pages.ProductsPage;
//
//import java.util.List;
//
//public class SmokeTest extends BaseTest {
//
//    LoginPage loginPage;
//    ProductsPage productsPage;
//    CartPage cartPage;
//
//    @BeforeMethod
//    public void initPages() {
//        WebDriver driver;
//        loginPage = new LoginPage(driver);
//        productsPage = new ProductsPage(driver);
//        cartPage = new CartPage(driver);
//    }
//
//    @AfterMethod(alwaysRun = true)
//    public void close() {
//        driver.quit();
//    }
//
//    @Test(testName = "ТК-01. Авторизация заблокированного пользователя")
//    public void lockedOutUserLoginTest() {
//        String username = "locked_out_user";
//        String password = "secret_sauce";
//
//        openPage(SWAG_LABS_LOGIN_PAGE_URL);
//        loginPage.sendKeysUsername(username);
//        loginPage.sendKeysPassword(password);
//        loginPage.clickOnLoginButton();
//
//        Assert.assertTrue(loginPage.isLoginPage(),
//                "Ожидается, что пользователь остался на странице логина");
//        Assert.assertEquals(loginPage.getErrorMessage(),
//                "Epic sadface: Sorry, this user has been locked out.",
//                "Ожидаемое сообщение об ошибке: Epic sadface: Sorry, this user has been locked out.");
//    }
//
//    @Test(testName = "ТК-02. Добавление товара в корзину")
//    public void addToCartTest() {
//        String username = "standard_user";
//        String password = "secret_sauce";
//        String productName = "Sauce Labs Backpack";
//
//        openPage(SWAG_LABS_LOGIN_PAGE_URL);
//        loginPage.loginByUsernameAndPassword(username, password);
//
//        productsPage.clickAddToCartBackpack();
//        Assert.assertTrue(productsPage.isRemoveBackpackButtonDisplayed(),
//                "Ожидается, что кнопка Add to cart сменилась на Remove");
//        Assert.assertEquals(productsPage.getCartBadgeCount(), "1",
//                "Ожидаемое значение счётчика корзины - 1");
//
//        productsPage.clickOnCart();
//        Assert.assertEquals(cartPage.getTitle(), "Your Cart",
//                "Ожидаемый заголовок страницы - Your Cart");
//
//        List<String> items = cartPage.getItemNames();
//        Assert.assertEquals(items.size(), 1,
//                "Ожидаемое количество товаров в корзине - 1");
//        Assert.assertEquals(items.get(0), productName,
//                "Ожидаемый товар в корзине: " + productName);
//    }
//}