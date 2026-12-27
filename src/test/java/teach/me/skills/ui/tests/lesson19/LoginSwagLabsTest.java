package teach.me.skills.ui.tests.lesson19;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import teach.me.skills.ui.tests.BaseTest;
import teach.me.skills.project.swag.labs.pages.LoginPage;
import teach.me.skills.project.swag.labs.pages.ProductsPage;

import static teach.me.skills.framework.driver_manager.DriverManager.getDriver;

/**
 * Тест логина на Swag Labs (saucedemo.com) + пустой iframe-смоук.
 *
 * ПРАВКИ (что изменено и почему):
 * Тест падал с NullPointerException: this.loginPage is null, потому что инициализация
 * loginPage / productsPage в @BeforeMethod initPages() была закомментирована,
 * а объекты использовались в тесте. Дополнительно проверка успешного логина
 * (productsPage.isHeaderLabelDisplayed()) была закомментирована — она восстановлена.
 *   1. Включена инициализация loginPage = new LoginPage(getDriver()); (getDriver теперь есть в BaseTest).
 *   2. Включена инициализация productsPage = new ProductsPage(getDriver()).
 *   3. Добавлен import org.testng.Assert и восстановлен Assert.assertTrue(productsPage.isHeaderLabelDisplayed(), ...).
 * Порядок @BeforeMethod: BaseTest.init() (создание драйвера) выполняется раньше подкласса.
 */
public class LoginSwagLabsTest extends BaseTest {

    LoginPage loginPage;
    ProductsPage productsPage;

    @BeforeMethod
    public void initPages() {
        // ПРАВКА: раскомментировано инициализирование page-объектов (раньше -> NPE).
        loginPage = new LoginPage(getDriver());
        productsPage = new ProductsPage(getDriver());
    }

    @Test(testName = "Тестирование функционала логин")
    public void loginTest() {
        String username = "standard_user",
                password = "secret_sauce";

        openPage(SWAG_LABS_LOGIN_PAGE_URL);
        loginPage.loginByUsernameAndPassword(username, password);

        // ПРАВКА: восстановлена проверка успешного логина.
        Assert.assertTrue(
                productsPage.isHeaderLabelDisplayed(),
                "Хэдер лэйбл должен присутствовать на странице"
        );
    }

    @Test
    public void iframeTest(){
//        getDriver().get("https://the-internet.herokuapp.com/iframe");
//        getDriver().switchTo().frame(getDriver().findElement(By.id("mce_0_ifr")));
//        System.out.println(getDriver().findElement(By.id("tinymce")).getText());
//        getDriver().switchTo().defaultContent();
//        System.out.println(getDriver().findElement(By.cssSelector(".example h3")).getText());
    }
}
