package lesson.Test23;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import lesson.Test19.BaseTest;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductsPage;
import pages.ProductsPricePage;
import static org.testng.Assert.assertTrue;

@Epic("Epic: UI тестирование проекта Swag Labs")
@Feature("Feature: сервис продуктовой страницы")
@Story("Story: тестирование функционала фильтрации продуктов")

public class PriceSortingTest extends BaseTest {

    LoginPage loginPage;
    ProductsPage productsPage;
    ProductsPricePage productsPricePage;

    @BeforeMethod
    public void initPages() {
        loginPage = new LoginPage(driver);
        productsPage = new ProductsPage(driver);
        productsPricePage = new ProductsPricePage(driver);
    }

    @Test(testName = "Тестирование сортировки по убыванию цен", description = "Тестирование сортировки по убыванию цен")
    @Description("Тесткейс: Страница Products. Сортировка по убыванию цены.\n" +
            "Предусловия: Залогиниться пользователем.\n" +
            "1) На странице Products изменить сортировку продуктов на сортировку по убыванию цены.\n" +
            "2) Проверить что цена 1го продукта меньше цены 2го продукта")
    public void login() {
        String username = "standard_user",
                password = "secret_sauce";

        openPage(SWAG_LABS_LOGIN_PAGE_URL);
        loginPage.loginByUsernameAndPassword(username, password);

        assertTrue(
                productsPage.isHeaderLabelDisplayed(),
                "Хэдер лэйбл должен присутствовать на странице");

        productsPricePage.sortPriceHighLow();

        double firstProductPrice = productsPricePage.getItemPrice(0);
        double secondProductPrice = productsPricePage.getItemPrice(1);

        Assert.assertTrue(firstProductPrice >= secondProductPrice,
                "Цена 1 товара должна быть больше или равна цене 2"
        );

    }

    @AfterMethod(alwaysRun = true)
    public void closeBrowser() {
        if (getDriver() != null) {
            getDriver().quit();
        }
    }
}
