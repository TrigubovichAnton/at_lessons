package lesson22homework;

import base.BaseTest;
import org.example.bug.bug.pages.LoginPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertTest extends BaseTest {
    @BeforeMethod
 public void settings(){
        String username = "standard_user",
                password = "secret_sauce";
getDriver().get(SWAG_LABS_LOGIN_PAGE_URL);
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.loginByUsernameAndPawword(username,password);
    }
@Test
    public void selectCarttest(){
    SoftAssert softAssert = new SoftAssert();
WebElement nameCart= getDriver().findElement(By.xpath("(//*[@class = 'inventory_item_name ']) [1]"));
nameCart.click();
    softAssert.assertEquals(nameCart.getText(),"Sauce Labs Backpack");
getDriver().findElement(By.id("add-to-cart")).click();
    WebElement cartBadge= getDriver().findElement(By.className("shopping_cart_badge"));
softAssert.assertEquals(cartBadge.getText(),"1","Количество товаров в корзине должно быть равно 1");
softAssert.assertAll();
}
}
