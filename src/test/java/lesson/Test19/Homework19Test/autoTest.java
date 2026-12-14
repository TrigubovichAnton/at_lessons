package lesson.Test19.Homework19Test;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import lesson.BaseTest;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.BasketPage;
import pages.LoginPage;
import pages.ProductsPage;

@Epic("Epic: UI тестирование проекта Swag Labs")
@Feature("Feature: сервис продуктовой страницы")
@Story("Story: тестирование функционала корзины")

public class autoTest extends BaseTest {

    LoginPage loginPage;
    ProductsPage productsPage;
    BasketPage basketPage;

    @BeforeMethod
    public void initPages() {
        loginPage = new LoginPage(driver);
        productsPage = new ProductsPage(driver);
        basketPage = new BasketPage(driver);
    }

    @Test(testName = "Тестирование функционала логин")
    public void loginTest() {
        String username = "standard_user",
                password = "secret_sauce";

        openPage(SWAG_LABS_LOGIN_PAGE_URL);
        loginPage.loginByUsernameAndPassword(username, password);

        Assert.assertTrue(
                productsPage.isHeaderLabelDisplayed(),
                "Хэдер лэйбл должен присутствовать на странице");
    }

    @Test(testName = "Негативное тестирование логин")
    public void negativeLoginTest() {
        String username = "standard",
                password = "secret";

        openPage(SWAG_LABS_LOGIN_PAGE_URL);
        loginPage.loginByUsernameAndPassword(username, password);

        Assert.assertTrue(
                loginPage.isLoginLogoDisplayed(),
                "Логин лого должен присутствовать на странице");

    }

    @Test(testName = "Тест добавления товара в корзину")
    public void loginBasketTest() {
        String username = "standard_user",
                password = "secret_sauce";

        openPage(SWAG_LABS_LOGIN_PAGE_URL);
        loginPage.loginByUsernameAndPassword(username, password);

        Assert.assertTrue(
                productsPage.isHeaderLabelDisplayed(),
                "Хэдер лэйбл должен присутствовать на странице");

        addProductToBasket();
    }

    private void addProductToBasket() {
        basketPage.addProduct();

        Assert.assertTrue(
                basketPage.itemNameInTheCart(),
                "Название добавленного предмета должно присутствовать на странице");
    }
}