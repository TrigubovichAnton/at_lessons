package lesson.Test21.Homework21Test;

import lesson.Test19.BaseTest;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductsPage;

public class SauceDemoDependsTest extends BaseTest {

    @Test
    public void loginTest() {
        driver.get("https://saucedemo.com");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginByUsernameAndPassword("standard_user", "secret_sauce");

        ProductsPage productsPage = new ProductsPage(driver);
        Assert.assertTrue(productsPage.isHeaderLabelDisplayed(),
                "Вход не выполнен: заголовок Swag Labs не отображается");
    }

    @Test(dependsOnMethods = "loginTest")
    public void addItemToCartTest() {

        driver.get("https://saucedemo.com");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginByUsernameAndPassword("standard_user", "secret_sauce");

        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
        String cartCount = driver.findElement(By.className("shopping_cart_badge")).getText();

        Assert.assertEquals(cartCount, "1", "Товар не добавился в корзину");
    }
}
