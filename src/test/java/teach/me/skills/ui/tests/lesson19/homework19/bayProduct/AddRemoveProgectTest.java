package teach.me.skills.ui.tests.lesson19.homework19.bayProduct;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import teach.me.skills.ui.tests.BaseTest;
import teach.me.skills.project.swag.labs.pages.LoginPage;
import teach.me.skills.project.swag.labs.pages.ProductsPage;

import static teach.me.skills.framework.driver_manager.DriverManager.getDriver;

/**
 * Тест добавления / удаления продукта в корзину на Swag Labs (saucedemo.com).
 *
 * ПРАВКИ (что изменено и почему):
 * 1. Компиляция падала с "no suitable constructor found for ButtonElement(no arguments)":
 *    строка {@code Assert.assertEquals(new ButtonElement());} была мусором (у ButtonElement нет
 *    конструктора без аргументов, и assertEquals требует actual+expected). Удалена.
 *    Вместо неё восстановлены закомментированные осмысленные проверки добавления в корзину.
 * 2. Компиляция падала с "cannot find symbol: method buttonAddRemoveElement()/shopingCartContainerElement()"
 *    на ProductsPage: таких методов в production-коде нет. Тест переписан на базовый Selenium API
 *    с явными локаторами; вспомогательные методы firstProductAddRemoveButton()/cartLink() добавлены в сам тест.
 *    Локаторы подобраны под реальную разметку Swag Labs:
 *      - кнопка Add to cart/Remove в первом товаре: ".inventory_item" -> tagName("button");
 *      - ссылка корзины: ".shopping_cart_link", aria-label "Cart, empty" / "Cart, 1 items".
 * 3. {@code checkContainer(...)}: ранее создавался SoftAssert, но {@code assertAll()} не вызывался,
 *    поэтому проверки не срабатывали вовсе. Добавлен {@code softAssert.assertAll()}.
 * 4. Сохранено название теста и логика: login -> проверка -> добавить -> проверка -> удалить -> проверка.
 */
public class AddRemoveProgectTest extends BaseTest {

    // ПРАВКА: явные локаторы вместо несуществующих методов page-объекта.
    private static final By FIRST_INVENTORY_ITEM = By.cssSelector(".inventory_item");
    private static final By CART_LINK = By.cssSelector(".shopping_cart_link");

    LoginPage loginPage;
    ProductsPage productsPage;

    @BeforeMethod
    public void initPages() {
        loginPage = new LoginPage(getDriver());
        productsPage = new ProductsPage(getDriver());
    }

    @Test(testName = "Добавление продукта в корзину")
    public void addProductTest() {
        openPage(SWAG_LABS_LOGIN_PAGE_URL);
        String username = "standard_user";
        String password = "secret_sauce";
        loginPage.loginByUsernameAndPassword(username, password);

        // ПРАВКА: удалена бессмысленная строка Assert.assertEquals(new ButtonElement());
        // и восстановлены закомментированные проверки добавления в корзину.
        Assert.assertTrue(firstProductAddRemoveButton().isDisplayed(), "Кнопка должна отображаться на странице");
        Assert.assertEquals(cartLink().getAttribute("aria-label"), "Cart, empty");
        firstProductAddRemoveButton().click();
        checkContainer("aria-label", "Remove", "Cart, 1 items");
    }

    @Test(testName = "Удаление продукта из корзины")
    public void removeProdectTest() {
        openPage(SWAG_LABS_LOGIN_PAGE_URL);
        String username = "standard_user";
        String password = "secret_sauce";
        //Выполняем вход в систему
        loginPage.loginByUsernameAndPassword(username, password);

        Assert.assertTrue(firstProductAddRemoveButton().isDisplayed(), "Кнопка должна отображаться на странице");
        Assert.assertEquals(cartLink().getAttribute("aria-label"), "Cart, empty");
        firstProductAddRemoveButton().click();
        checkContainer("aria-label", "Remove", "Cart, 1 items");

        firstProductAddRemoveButton().click();
        checkContainer("aria-label", "Add to cart", "Cart, empty");
    }

    // В метод передаем аргументы, для проверки ассертов
    // Наверное так не делается, но попробовать нужно)
    public void checkContainer(String attribute, String expected1, String expected2) {
        // Создаем объект классы SoftAssert
        SoftAssert softAssert = new SoftAssert();
        // Проверяем текст кнопки
        softAssert.assertEquals(firstProductAddRemoveButton().getText(), expected1);
        // Проверяем значение атрибута который относится к корзине
        softAssert.assertEquals(cartLink().getAttribute(attribute), expected2);
        // ПРАВКА: без assertAll() SoftAssert не проверяет ничего.
        softAssert.assertAll();
    }

    /** ПРАВКА: кнопка Add to cart/Remove первого товара (замена несуществующего productsPage.buttonAddRemoveElement()). */
    private WebElement firstProductAddRemoveButton() {
        WebDriver driver = getDriver();
        return driver.findElement(FIRST_INVENTORY_ITEM).findElement(By.tagName("button"));
    }

    /** ПРАВКА: ссылка корзины (замена несуществующего productsPage.shopingCartContainerElement()). */
    private WebElement cartLink() {
        WebDriver driver = getDriver();
        return driver.findElement(CART_LINK);
    }
}
