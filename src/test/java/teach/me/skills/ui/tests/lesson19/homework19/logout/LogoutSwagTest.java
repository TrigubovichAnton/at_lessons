package teach.me.skills.ui.tests.lesson19.homework19.logout;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import teach.me.skills.ui.tests.BaseTest;
import teach.me.skills.project.swag.labs.pages.LoginPage;
import teach.me.skills.project.swag.labs.pages.ProductsPage;

import java.time.Duration;

import static teach.me.skills.framework.driver_manager.DriverManager.getDriver;

/**
 * Тест логаута на Swag Labs (saucedemo.com).
 *
 * ПРАВКИ (что изменено и почему):
 * Исходный тест не компилировался из-за ссылок на несуществующие API:
 *   - переменные loginPage / productsPage не были объявлены ("cannot find symbol: variable loginPage/productsPage");
 *   - {@code productsPage.burgerMenuElement()} — нет такого метода в ProductsPage;
 *   - {@code productsPage.LogoutInBurgerMenuElement()} — нет такого метода в ProductsPage;
 *   - {@code productsPage.wait} — поле wait в BasePage объявлено как protected, недоступно из другого пакета;
 *   - {@code loginPage.buttonLogin()} — нет такого метода в LoginPage.
 *
 * Исправление (тест переписан на базовый Selenium API, что не требует правок production-кода):
 *   1. Объявляем и инициализируем LoginPage / ProductsPage поверх WebDriver.
 *   2. Кнопка бургер-меню: By.id("react-burger-menu-btn") (соответствует полю BURGER_MENU в ProductsPage).
 *   3. Ссылка "Logout" в бургер-меню: By.id("logout_sidebar_link").
 *   4. Ожидание появления ссылки Logout — отдельный WebDriverWait(10s) + ExpectedConditions.visibilityOfElementLocated
 *      вместо обращения к защищённому полю productsPage.wait.
 *   5. Проверка, что после логаута показана кнопка входа на логин-странице: By.id("login-button") (id и name = "login-button").
 *
 * Семантика теста сохранена: логин -> открыть бургер-меню -> дождаться Logout -> нажать Logout ->
 * проверить, что снова отображается кнопка Login.
 */
public class LogoutSwagTest extends BaseTest {

    // ПРАВКА: локаторы вынесены в константы вместо несуществующих методов page-объектов.
    private static final By BURGER_MENU_BUTTON = By.id("react-burger-menu-btn");
    private static final By LOGOUT_SIDEBAR_LINK = By.id("logout_sidebar_link");
    private static final By LOGIN_BUTTON = By.id("login-button");

    @Test
    public void logoutTest() {
        String username = "standard_user";
        String password = "secret_sauce";

        WebDriver driver = getDriver();

        // ПРАВКА: страницы не были объявлены — создаём их явно.
        LoginPage loginPage = new LoginPage(driver);
        ProductsPage productsPage = new ProductsPage(driver);

        openPage(SWAG_LABS_LOGIN_PAGE_URL);
        loginPage.loginByUsernameAndPassword(username, password);

        WebElement burgerMenu = driver.findElement(BURGER_MENU_BUTTON);
        Assert.assertTrue(burgerMenu.isDisplayed(), "Элемент меню должен отображаться на странице");

        // Нажимаем на кнопку меню
        burgerMenu.click();

        // Ожидаем появления ссылки Logout не более 10 секунд (вместо productsPage.wait — protected-поле).
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(LOGOUT_SIDEBAR_LINK));

        // Выполняем логаут
        driver.findElement(LOGOUT_SIDEBAR_LINK).click();

        Assert.assertTrue(driver.findElement(LOGIN_BUTTON).isDisplayed(), "Кнопка logout должна отображаться на странице");
    }
}
