package teach.me.skills.lesson24;

import lombok.extern.log4j.Log4j2;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import teach.me.skills.BaseTest;
import teach.me.skills.pages.LoginPage;
import teach.me.skills.pages.ProductsPage;
import teach.me.skills.pages.ProductDTO;


@Log4j2
public class Lesson24Test extends BaseTest {

    LoginPage loginPage;
    ProductsPage productsPage;

    @BeforeMethod
    public void initPages() {
        log.info("Подготовка: инициализация страниц LoginPage и ProductsPage");
        loginPage = new LoginPage(driver);
        productsPage = new ProductsPage(driver);
        log.info("Подготовка завершена");
    }

    @AfterMethod(alwaysRun = true)
    public void close() {
        if (driver != null) {
            log.info("Завершение: закрытие браузера");
            driver.quit();
        } else {
            log.warn("Завершение: драйвер равен null, закрывать нечего");
        }
    }

    @Test(testName = "Тестирование функционала логин")
    public void loginTest() {
        log.info("=== Старт теста: Тестирование функционала логин ===");
        String username = "standard_user",
                password = "secret_sauce";

        log.info("Шаг 1: открыть страницу логина {}", SWAG_LABS_LOGIN_PAGE_URL);
        openPage(SWAG_LABS_LOGIN_PAGE_URL);

        log.info("Шаг 2: ввести логин '{}'", username);
        loginPage.sendLogin(username);

        log.info("Шаг 3: ввести пароль");
        loginPage.sendPassword(password);

        log.info("Шаг 4: нажать кнопку Login");
        loginPage.clickOnLoginButton();

        log.info("Шаг 5: проверить, что хедер отображается на странице товаров");
        boolean headerDisplayed = productsPage.isHeaderLabelDisplayed();
        log.info("Хедер отображается: {}", headerDisplayed);
        Assert.assertTrue(
                headerDisplayed,
                "Хедер лэйбл должен присутствовать на странице");
        log.info("=== Тест пройден: Тестирование функционала логин ===");
    }

    @Test(testName = "Тестирование товара")
    public void productCheckTest() {
        log.info("=== Старт теста: Тестирование товара ===");
        String username = "standard_user",
                password = "secret_sauce";

        log.info("Шаг 1: открыть страницу логина {}", SWAG_LABS_LOGIN_PAGE_URL);
        openPage(SWAG_LABS_LOGIN_PAGE_URL);

        log.info("Шаг 2: ввести логин '{}'", username);
        loginPage.sendLogin(username);

        log.info("Шаг 3: ввести пароль");
        loginPage.sendPassword(password);

        log.info("Шаг 4: нажать кнопку Login");
        loginPage.clickOnLoginButton();

        log.info("=== Тест завершён: Тестирование товара (проверок в тесте нет) ===");
    }

    @Test(testName = "Проверка карточки товара")
    public void productCheckTest2() {
        log.info("=== Старт теста: Проверка карточки товара ===");

        log.info("Шаг 1: подготовить ожидаемые данные товара");
        ProductDTO product = new ProductDTO(
                "Sauce Labs Backpack",
                "carry.allTheThings() with the sleek, streamlined Sly Pack that melds uncompromising style with unequaled laptop and tablet protection.",
                "$29.99",
                "Add to cart",
                null);
        log.info("Ожидаемый товар: {}", product);

        log.info("Шаг 2: открыть страницу логина {}", SWAG_LABS_LOGIN_PAGE_URL);
        openPage(SWAG_LABS_LOGIN_PAGE_URL);

        log.info("Шаг 3: ввести логин 'standard_user'");
        loginPage.sendLogin("standard_user");

        log.info("Шаг 4: ввести пароль");
        loginPage.sendPassword("secret_sauce");

        log.info("Шаг 5: нажать кнопку Login");
        loginPage.clickOnLoginButton();

        log.info("Шаг 6: сверить карточку товара '{}' с ожидаемыми данными", product);
        productsPage.verify(product);
        log.info("=== Тест пройден: Проверка карточки товара ===");
    }
}