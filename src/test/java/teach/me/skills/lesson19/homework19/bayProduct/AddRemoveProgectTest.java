package teach.me.skills.lesson19.homework19.bayProduct;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import teach.me.skills.BaseTest;

public class AddRemoveProgectTest extends BaseTest {
    @Test(testName = "Добавление продукта в корзину")
    public void addProductTest() {
        String username = "standard_user";
        String password = "secret_sauce";
        openPage(SWAG_LABS_LOGIN_PAGE_URL);
        loginPage.loginByUsernameAndPassword(username, password);

        Assert.assertTrue(productsPage.buttonAddRemoveElement().isDisplayed(), "Кнопка должна отображаться на странице");
        Assert.assertEquals(productsPage.shopingCartContainerElement().getAttribute("aria-label"), "Cart, empty");
        productsPage.buttonAddRemoveElement().click();
        checkContainer("aria-label", "Remove", "Cart, 1 items");
    }

    @Test(testName = "Удаление продукта из корзины")
    public void removeProdectTest() {
        String username = "standard_user";
        String password = "secret_sauce";
        //Выполняем вход в систему
        openPage(SWAG_LABS_LOGIN_PAGE_URL);
        loginPage.loginByUsernameAndPassword(username, password);

        Assert.assertTrue(productsPage.buttonAddRemoveElement().isDisplayed(), "Кнопка должна отображаться на странице");
        Assert.assertEquals(productsPage.shopingCartContainerElement().getAttribute("aria-label"), "Cart, empty");
        productsPage.buttonAddRemoveElement().click();
        checkContainer("aria-label", "Remove", "Cart, 1 items");

        productsPage.buttonAddRemoveElement().click();
        checkContainer("aria-label", "Add to cart", "Cart, empty");
    }

    //В метод передаем аргументы, для проверки ассертов
    //Наверное так не делается, но попробовать нужно)
    public void checkContainer(String attribute, String expected1, String expected2) {
        //Создаем объект классы SoftAssert
        SoftAssert softAssert = new SoftAssert();
        //Проверяем текст кнопки
        softAssert.assertEquals(productsPage.buttonAddRemoveElement().getText(), expected1);
        //Проверяем значение атрибута который относитсяк корзине
        softAssert.assertEquals(productsPage.shopingCartContainerElement().getAttribute(attribute), expected2);
        softAssert.assertAll();
    }
}
