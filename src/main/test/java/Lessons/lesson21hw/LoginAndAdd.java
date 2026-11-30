package Lessons.lesson21hw;

import Lessons.Base.BaseTest;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import teach.me.skills.pages.ProductsPage;

public class LoginAndAdd extends BaseTest {

    @Test(priority = 1, testName= "Авторизация на сайте")
    public void loginUser() {

        getDriver().get("https://www.saucedemo.com");

        getDriver().findElement(By.id("user-name")).sendKeys("standard_user");
        getDriver().findElement(By.id("password")).sendKeys("secret_sauce");
        getDriver().findElement(By.id("login-button")).click();

        Assert.assertEquals(getDriver().getCurrentUrl(), "https://www.saucedemo.com/inventory.html", "не залогинился");
    }

        @Test(dependsOnMethods = "loginUser", priority = 2,testName = "Добавление товара")
        public void addToCartTest(){

            ProductsPage productsPage = new ProductsPage(getDriver());
            Assert.assertEquals(getDriver().getCurrentUrl(), "https://www.saucedemo.com/inventory.html", "Переход на гланую страницу не случился");

            productsPage.addBackpackToCart();
            Assert.assertTrue(productsPage.isRemovedButtomDisplayed(), "Кнопка Remove не появилась");

            Assert.assertEquals(productsPage
                    .getCartBadgeText(), "1", "Счетчик корзины не равен 1");
        }
        }

