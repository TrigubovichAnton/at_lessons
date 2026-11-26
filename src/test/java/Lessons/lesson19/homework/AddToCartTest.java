package Lessons.lesson19.homework;

import Lessons.Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import teach.me.skills.pages.ProductsPage;

public class AddToCartTest extends BaseTest{

    @Test(testName = "Добавление товара на главной странице")
     public void addToCartTest(){

        ProductsPage productsPage = new ProductsPage(driver);
        Assert.assertTrue(driver.getCurrentUrl()
                .contains("inventory.html"),"Страница товаров не открылась");

        productsPage.addBackpackToCart();
        Assert.assertTrue(productsPage.isRemovedButtomDisplayed(), "Кнопка Remove не появилась");

        Assert.assertEquals(productsPage
                .getCartBadgeText(), "1", "Счетчик корзины не равен 1");
}
}
