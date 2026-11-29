package lesson22homework;

import base.BaseTest;
import org.example.bug.bug.pages.LoginPage;
import org.example.bug.bug.pages.ProductPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertTest extends BaseTest {

    LoginPage loginPage;
    ProductPage productPage;

    @BeforeMethod
    public void settings() {
        String username = "standard_user",
                password = "secret_sauce";
        getDriver().get(SWAG_LABS_LOGIN_PAGE_URL);
        loginPage = new LoginPage(getDriver());
        loginPage.loginByUsernameAndPawword(username, password);
        productPage = new ProductPage(getDriver());
    }

    @Test
    public void selectCarttest() {
        SoftAssert softAssert = new SoftAssert();
        productPage.clickBackpackItem();
        softAssert.assertTrue(productPage.isBackToProductsButtonDisplayed(), "Ошибка:кнопка не отображается");
        productPage.clickAddToCart();
        softAssert.assertEquals(productPage.getCartBadgeText(), "1", "Количество товаров в корзине должно быть равно 1");
        softAssert.assertAll();
    }
}
