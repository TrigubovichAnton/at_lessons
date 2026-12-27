package teach.me.skills.ui.tests.lesson19.homework19.login;

import lombok.extern.log4j.Log4j2;
import org.testng.Assert;
import org.testng.annotations.Test;
import teach.me.skills.ui.tests.BaseTest;
import teach.me.skills.project.swag.labs.pages.LoginPage;
import teach.me.skills.project.swag.labs.pages.ProductsPage;

import static teach.me.skills.framework.driver_manager.DriverManager.getDriver;

/**
 * Тест логина на Swag Labs (saucedemo.com).
 *
 * ПРАВКИ (что изменено и почему):
 * 1. Компиляция падала с "cannot find symbol: variable loginPage" / "productsPage":
 *    в исходном коде эти переменные нигде не объявлялись. Объявляем локальные переменные
 *    типов LoginPage/ProductsPage и создаём их поверх WebDriver (getDriver()).
 *    Драйвер к этому моменту уже создан в BaseTest.init() (@BeforeMethod) и страница уже открыта.
 * 2. Вызов {@code productsPage.isHeaderLaberDisplayed()} (опечатка в названии метода) заменён
 *    на реальный метод ProductsPage {@code isHeaderLabelDisplayed()} — иначе
 *    "cannot find symbol: method isHeaderLaberDisplayed()". Семантика не меняется:
 *    проверяем, что заголовок страницы продуктов (".header_label") отображается после логина.
 * 3. Добавлены импорты LoginPage / ProductsPage.
 */
@Log4j2
public class LoginSwagTest extends BaseTest {

    @Test(testName = "Тестирование функционала логин")

    public void loginTest() {
        String username = "standard_user";
        String password = "secret_sauce";

        openPage(SWAG_LABS_LOGIN_PAGE_URL);

        // ПРАВКА: страницы не были объявлены/инициализированы — создаём их явно.
        LoginPage loginPage = new LoginPage(getDriver());
        ProductsPage productsPage = new ProductsPage(getDriver());

        loginPage.loginByUsernameAndPassword(username, password);

        Assert.assertTrue(
                // ПРАВКА: опечатка isHeaderLaberDisplayed -> isHeaderLabelDisplayed
                productsPage.isHeaderLabelDisplayed(),
                "Хэдер лэйбл должен присутствовать на странице"
        );
    }
}
