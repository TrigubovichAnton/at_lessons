package teach.me.skills.homework19.bayProduct;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;
import teach.me.skills.BaseTest;

public class AddRemoveProgectTest extends BaseTest {
    @Test(testName = "Добавление продукта в корзину")
    public void addProductTest(){
        String username = "standard_user";
        String   password = "secret_sauce";
        loginPage.loginByUsernameAndPassword(username, password);

        Assert.assertTrue(productsPage.buttonAddRemoveElement().isDisplayed(), "Кнопка должна отображаться на странице");
        Assert.assertEquals(productsPage.shopingCartContainerElement().getAttribute("aria-label"), "Cart, empty");
        productsPage.buttonAddRemoveElement().click();
        checkContainer("aria-label", "Remove", "Cart, 1 items");
    }

    @Test(testName = "Удаление продукта из корзины")
    public void removeProdectTest(){
        String username = "standard_user";
        String   password = "secret_sauce";
        loginPage.loginByUsernameAndPassword(username, password);

        Assert.assertTrue(productsPage.buttonAddRemoveElement().isDisplayed(), "Кнопка должна отображаться на странице");
        Assert.assertEquals(productsPage.shopingCartContainerElement().getAttribute("aria-label"), "Cart, empty");
        productsPage.buttonAddRemoveElement().click();
        checkContainer("aria-label", "Remove", "Cart, 1 items");

        productsPage.buttonAddRemoveElement().click();
        checkContainer("aria-label", "Add to cart", "Cart, empty");
    }

    public void checkContainer(String attribute, String expected1, String expected2){
        Assert.assertEquals(productsPage.buttonAddRemoveElement().getText(), expected1);
        Assert.assertEquals(productsPage.shopingCartContainerElement().getAttribute(attribute), expected2);

    }
}
