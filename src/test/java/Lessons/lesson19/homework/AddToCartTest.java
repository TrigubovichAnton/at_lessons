package Lessons.lesson19.homework;

import Lessons.Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import teach.me.skills.pages.ProductsPage;

public class AddToCartTest extends BaseTest {

    ProductsPage productsPage = new ProductsPage(driver);

    @Test(testName = "Добавление товара на главной странице")
    public void addToCartTest() {

        productsPage.addSauceLabsBackpackToCart();
        Assert.assertTrue(productsPage.isRemovedButtonOfSauceLabsBackpackDisplayed(), "Кнопка Remove не появилась");
        Assert.assertEquals(productsPage
                .getCartBadgeText(), "1", "Счетчик корзины не равен 1");
    }
}