package teach.me.skills.ui.tests.lesson24;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import teach.me.skills.ui.tests.BaseTest;
import teach.me.skills.project.swag.labs.pages.LoginPage;
import teach.me.skills.project.swag.labs.pages.ProductsPage;

import static teach.me.skills.framework.driver_manager.DriverManager.getDriver;

/**
 * Тест проверки товара на странице продуктов Swag Labs (saucedemo.com).
 *
 * ПРАВКИ (что изменено и почему):
 * 1. Поля loginPage / productsPage были объявлены, но НИКОГДА не инициализированы ->
 *    при запуске был бы NullPointerException. Добавлен @BeforeMethod initPages() с созданием
 *    LoginPage(getDriver()) и ProductsPage(getDriver()) (после создания драйвера в BaseTest.init()).
 * 2. productPrice было "29.99", а ProductsPage.verifyProductByName() сравнивает с текстом
 *    элемента ".inventory_item_price", который на Swag Labs = "$29.99".
 *    Из-за этого проверка цены не прошла бы. Исправлено на "$29.99".
 * 3. Сохранена логика: логин (цепочкой sendLogin -> sendPassword -> clickOnLoginButton) ->
 *    verifyProductByName(productName, productDescription, productPrice).
 *
 * Примечание: класс назван Lesson24 (не *Test), поэтому по умолчанию Surefire его не подхватывает;
 * баги исправлены, но класс не переименовывается, чтобы не менять состав тестового запуска.
 */
public class Lesson24 extends BaseTest {
    LoginPage loginPage;
    ProductsPage productsPage;

    // ПРАВКА: добавлена инициализация page-объектов.
    @BeforeMethod
    public void initPages() {
        loginPage = new LoginPage(getDriver());
        productsPage = new ProductsPage(getDriver());
    }

    @Test
    public void productCheckTest(){

            String username = "standard_user",
                    password = "secret_sauce",
                    productName = "Sauce Labs Backpack",
                    // ПРАВКА: цена должна включать символ валюты, как на странице ("$29.99").
                    productPrice = "$29.99",
                    productDescription = """
                carry.allTheThings() with the sleek, streamlined Sly Pack that melds uncompromising style with unequaled laptop and tablet protection.""";

            openPage(SWAG_LABS_LOGIN_PAGE_URL);
            loginPage
                    .sendLogin(username)
                    .sendPassword(password)
                    .clickOnLoginButton();
            productsPage.verifyProductByName(productName, productDescription, productPrice);

    }
}
