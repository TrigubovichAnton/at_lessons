package lesson19homework;

import lesson19test.BaseTest;
import org.example.bug.bug.pages.BasePage;
import org.example.bug.bug.pages.LoginPage;
import org.example.bug.bug.pages.ProductPage;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class MainPageTest extends BaseTest {
    @Test(testName = "ID:SD-001 - Проверка главной страницы Products")
    public void sd001() {
        String username = "standard_user",
                password = "secret_sauce";
        driver.get(SWAG_LABS_LOGIN_PAGE_URL);
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginByUsernameAndPawword(username, password);
        ProductPage productPage = new ProductPage(driver);
        productPage.productCount();
        Assert.assertEquals(productPage.productCount(), 6, "Количество карточек не соответствует 6");
        productPage.buttons();
        Assert.assertEquals(productPage.buttons(), productPage.productCount(), "Не у всех товаров есть кнопка Add to cart");
    }
    @Test(testName = "ID:SD-002 - Добавление товара в корзину")
    public void sd002(){
                String username = "standard_user",
                password = "secret_sauce";
driver.get(SWAG_LABS_LOGIN_PAGE_URL);
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginByUsernameAndPawword(username,password);
        ProductPage productPage = new ProductPage(driver);
productPage.clickButtonAddtoCart();
Assert.assertEquals(productPage.buttonRemoveBackpackText(),"Remove","Текст кнопки не изменился на Remove");
productPage.recycleBinGetAttribute();
Assert.assertEquals(productPage.recycleBinGetAttribute(),"Cart, 1 items","Состояние счетчика не изменилось");
    }
}
