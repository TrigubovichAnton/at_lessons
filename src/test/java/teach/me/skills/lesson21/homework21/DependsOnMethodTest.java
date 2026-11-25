package teach.me.skills.lesson21.homework21;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;
import teach.me.skills.BaseTest;

public class DependsOnMethodTest extends BaseTest {
    @Test(testName = "Вход в систему")
    public void loginTest() {
        String username = "standard_user";
        String password = "secret_sauce";

        openPage(SWAG_LABS_LOGIN_PAGE_URL);
        loginPage.loginByUsernameAndPassword(username, password);

        Assert.assertTrue(
                productsPage.isHeaderLaberDisplayed(),
                "Хэдер лэйбл должен присутствовать на странице"
        );
    }

    //dependsOnMethods указываем зависимый тест, без которого текущий тест не запуститься
    @Test(testName = "Добавление продукта в корзину", dependsOnMethods = {"loginTest"})
    public void addProductTest() {
        String username = "standard_user";
        String password = "secret_sauce";
        openPage(SWAG_LABS_LOGIN_PAGE_URL);
        loginPage.loginByUsernameAndPassword(username, password);

        Assert.assertTrue(productsPage.buttonAddRemoveElement().isDisplayed(), "Кнопка должна отображаться на странице");
        Assert.assertEquals(productsPage.shopingCartContainerElement().getAttribute("aria-label"), "Cart, empty");
        productsPage.buttonAddRemoveElement().click();
    }

    //dependsOnMethods указываем зависимый тест, без которого текущий тест не запуститься
    @Test(testName = "Удаление продукта из корзины", dependsOnMethods = {"addProductTest"})
    public void removeProdectTest() {
        String username = "standard_user";
        String password = "secret_sauce";
        openPage(SWAG_LABS_LOGIN_PAGE_URL);
        //Выполняем вход в систему с указанными логином и паролем
        loginPage.loginByUsernameAndPassword(username, password);

        Assert.assertTrue(productsPage.buttonAddRemoveElement().isDisplayed(), "Кнопка должна отображаться на странице");
        Assert.assertEquals(productsPage.shopingCartContainerElement().getAttribute("aria-label"), "Cart, empty");
        productsPage.buttonAddRemoveElement().click();

        productsPage.buttonAddRemoveElement().click();
    }

    //dependsOnMethods указываем зависимые тесты, без которых текущий тест не запуститься
    @Test(testName = "Проверка логаута", dependsOnMethods = {"loginTest", "addProductTest", "removeProdectTest"})
    public void logoutTest() {
        String username = "standard_user";
        String password = "secret_sauce";

        openPage(SWAG_LABS_LOGIN_PAGE_URL);
        loginPage.loginByUsernameAndPassword(username, password);
        Assert.assertTrue(productsPage.burgerMenuElement().isDisplayed(), "Элемент меню должен отображаться на странице");
        //Нажимаем на кнопку меню
        productsPage.burgerMenuElement().click();
        //Ожидаем элемент не более 10 секунд
        productsPage.wait.until(ExpectedConditions.visibilityOf(productsPage.logoutInBurgerMenuElement()));

        productsPage.logoutInBurgerMenuElement().click();

        Assert.assertTrue(loginPage.buttonLogin().isDisplayed(), "Кнопка logout должна отображаться на странице");
    }

}
