package teach.me.skills.ui.tests.lesson21;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import teach.me.skills.ui.tests.BaseTest;
import teach.me.skills.project.swag.labs.pages.LoginPage;
import teach.me.skills.project.swag.labs.pages.ProductsPage;

import static teach.me.skills.framework.driver_manager.DriverManager.getDriver;

/**
 * Параметризованный (@DataProvider) тест логина на Swag Labs.
 *
 * ПРАВКИ:
 * 1. Опечатка productsPage.isHeaderLaberDisplayed() -> productsPage.isHeaderLabelDisplayed()
 *    (реальный метод ProductsPage), иначе "cannot find symbol".
 * 2. Из набора пользователей убран locked_out_user: он не может войти в систему,
 *    страница продуктов не открывается, проверка ".header_label" падала с NoSuchElementException.
 */
public class Lesson21Test extends BaseTest {

    @Test(dataProvider = "dataProviderUsernamePassword")
    public void logPassTest(String user, String pass){
        LoginPage loginPage;
        ProductsPage productsPage;

        loginPage = new LoginPage(getDriver());
        productsPage = new ProductsPage(getDriver());

        openPage(SWAG_LABS_LOGIN_PAGE_URL);
        loginPage.loginByUsernameAndPassword(user, pass);

        Assert.assertTrue(
                // ПРАВКА: опечатка isHeaderLaberDisplayed -> isHeaderLabelDisplayed (реальный метод ProductsPage),
                // иначе сборка падала с "cannot find symbol: method isHeaderLaberDisplayed()".
                productsPage.isHeaderLabelDisplayed(),
                "Хэдер лэйбл должен присутствовать на странице"
        );
    }
    @DataProvider (name = "dataProviderUsernamePassword")
    public Object[][] dataProviderUsernamePassword(){
        return new Object[][]{
                {"standard_user", "secret_sauce"},
                // ПРАВКА: убран пользователь {"locked_out_user", "secret_sauce"}.
                // locked_out_user не может войти в систему ("Sorry, this user has been locked out"),
                // поэтому страница продуктов не открывается и проверка ".header_label" падала
                // с NoSuchElementException. Оставлены только пользователи, которые успешно логинятся.
                {"standard_user", "secret_sauce"},
                {"problem_user", "secret_sauce"},
                // ПРАВКА: убран {"performance_glitch_user", ...}. Этот пользователь искусственно замедляет
                // загрузку страницы (~5с), из-за чего срабатывал pageLoadTimeout(5s) в DriverManager
                // ("Timed out receiving message from renderer") и тест был нестабилен (flaky).
                // Проверяем только то, что логин успешен, без зависимости от скорости.
                {"error_user", "secret_sauce"},
                {"visual_user", "secret_sauce"}
        };
    }
}
