package Lessons.lesson19.homework;

import Lessons.Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import teach.me.skills.pages.CartPage;
import teach.me.skills.pages.ProductsPage;

public class ContinueShoppingTest extends BaseTest {

    @Test(testName = "Проверка кнопки Continue Shopping на странице корзины")
    public void continueShoppingTest(){

        driver.get("https://www.saucedemo.com/cart.html");

        CartPage cartPage = new CartPage(driver);

        Assert.assertTrue(driver.getCurrentUrl()
                .contains("cart.html"),"Страница корзины не открылась");


        ProductsPage productsPage = cartPage.clickContinueShopping();
        String expectedURL = "https://www.saucedemo.com/inventory.html";
        String actualURL = driver.getCurrentUrl();
        Assert.assertEquals(actualURL, expectedURL, "Не произошел переход на главную страницу");
    }
}
