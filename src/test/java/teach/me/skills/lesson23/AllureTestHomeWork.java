package lesson23;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Issue;
import io.qameta.allure.Link;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.qameta.allure.TmsLink;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import teach.me.skills.pages.CartPage;
import teach.me.skills.pages.LoginPage;
import teach.me.skills.pages.ProductsPage;

@Epic("UI тестирование проекта Swag Labs")
@Feature("Корзина")
@Story("Добавление товара в корзину")
public class AllureTestHomeWork {

    private WebDriver driver;
    private LoginPage loginPage;
    private ProductsPage productsPage;
    private CartPage cartPage;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        loginPage = new LoginPage(driver);
        productsPage = new ProductsPage(driver);
        cartPage = new CartPage(driver);
    }

    @AfterMethod(alwaysRun = true)
    public void close() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test(testName = "Добавление товара в корзину",
            description = "Добавление товара в корзину и проверка его в корзине")
    @Description("Тест-кейс: добавление товара в корзину.\n" +
            "Предусловие: открыт сайт Swag Labs, пользователь не залогинен.\n" +
            "1) Залогиниться пользователем standard_user.\n" +
            "2) На странице Products добавить первый товар в корзину.\n" +
            "3) Перейти в корзину.\n" +
            "4) Проверить, что название и цена товара в корзине совпадают с теми, что были на странице Products.")
    @Severity(SeverityLevel.CRITICAL)
    @Owner("Акулич Мария")
    @Link(name = "Страница сайта", url = "https://www.saucedemo.com/")
    @Issue("BUG-12")
    @TmsLink("TC-12")
    public void addToCartTest() {
        driver.get("https://www.saucedemo.com");

        loginPage.loginByUsernameAndPassword("standard_user", "secret_sauce");

        Assert.assertTrue(driver.getCurrentUrl().endsWith("inventory.html"), "Не открылась страница Products");
        Assert.assertTrue(productsPage.isHeaderLabelDisplayed(), "Заголовок Products должен отображаться");

        String expectedName = productsPage.getFirstItemName();
        String expectedPrice = productsPage.getFirstItemPrice();

        productsPage.addFirstItemToCart();
        Assert.assertEquals(productsPage.getCartBadgeCount(), "1", "На значке корзины должно быть 1 товар");

        productsPage.openCart();

        Assert.assertTrue(driver.getCurrentUrl().endsWith("cart.html"), "Не открылась страница Cart");
        Assert.assertTrue(cartPage.isTitleDisplayed(), "Заголовок Your Cart должен отображаться");
        Assert.assertEquals(cartPage.getItemsCount(), 1, "В корзине должен быть ровно один товар");
        Assert.assertEquals(cartPage.getItemName(), expectedName, "Название товара в корзине не совпадает");
        Assert.assertEquals(cartPage.getItemPrice(), expectedPrice, "Цена товара в корзине не совпадает");
    }
}