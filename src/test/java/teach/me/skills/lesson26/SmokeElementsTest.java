package teach.me.skills.lesson26;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import teach.me.skills.BaseTest;

public class SmokeElementsTest extends BaseTest {

    private final By INPUT_LOGIN = By.id("user-name");
    private final By INPUT_PASSWORD = By.id("password");
    private final By LOGIN_BUTTON = By.name("login-button");
    private final By ERROR_MESSAGE = By.cssSelector("[data-test='error']");

    private final By ADD_BACKPACK_BUTTON = By.id("add-to-cart-sauce-labs-backpack");
    private final By REMOVE_BACKPACK_BUTTON = By.id("remove-sauce-labs-backpack");
    private final By CART_BADGE = By.className("shopping_cart_badge");
    private final By CART_LINK = By.className("shopping_cart_link");
    private final By PAGE_TITLE = By.className("title");
    private final By CART_ITEM_NAME = By.cssSelector(".cart_item .inventory_item_name");

    private void login(String username, String password) {
        new BaseElement(INPUT_LOGIN, "Поле ввода логина").inputText(username);
        new BaseElement(INPUT_PASSWORD, "Поле ввода пароля").inputSecretText(password);
        new BaseElement(LOGIN_BUTTON, "Кнопка логин").click();
    }

    @Test(testName = "ТК-01. Авторизация заблокированного пользователя")
    public void lockedOutUserLoginTest() {
        openPage(SWAG_LABS_LOGIN_PAGE_URL);
        login("locked_out_user", "secret_sauce");

        Assert.assertTrue(
                new BaseElement(LOGIN_BUTTON, "Кнопка логин").isDisplayed(),
                "Ожидается, что пользователь остался на странице логина");
        Assert.assertEquals(
                new BaseElement(ERROR_MESSAGE, "Сообщение об ошибке").getText(),
                "Epic sadface: Sorry, this user has been locked out.",
                "Ожидаемое сообщение об ошибке: Epic sadface: Sorry, this user has been locked out.");
    }

    @Test(testName = "ТК-02. Добавление товара в корзину")
    public void addToCartTest() {
        String productName = "Sauce Labs Backpack";

        openPage(SWAG_LABS_LOGIN_PAGE_URL);
        login("standard_user", "secret_sauce");

        new BaseElement(ADD_BACKPACK_BUTTON, "Кнопка Add to cart (Backpack)").click();
        Assert.assertTrue(
                new BaseElement(REMOVE_BACKPACK_BUTTON, "Кнопка Remove (Backpack)").isDisplayed(),
                "Ожидается, что кнопка Add to cart сменилась на Remove");
        Assert.assertEquals(
                new BaseElement(CART_BADGE, "Счётчик корзины").getText(), "1",
                "Ожидаемое значение счётчика корзины - 1");

        new BaseElement(CART_LINK, "Иконка корзины").click();

        Assert.assertEquals(
                new BaseElement(CART_ITEM_NAME, "Название товара в корзине").getText(), productName,
                "Ожидаемый товар в корзине: " + productName);
        Assert.assertEquals(
                new BaseElement(PAGE_TITLE, "Заголовок страницы").getText(), "Your Cart",
                "Ожидаемый заголовок страницы - Your Cart");
    }
}