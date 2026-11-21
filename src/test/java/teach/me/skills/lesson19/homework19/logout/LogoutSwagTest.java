package teach.me.skills.lesson19.homework19.logout;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;
import teach.me.skills.BaseTest;

public class LogoutSwagTest extends BaseTest {

    @Test
    public void logoutTest(){
        String username = "standard_user";
        String password = "secret_sauce";

        openPage(SWAG_LABS_LOGIN_PAGE_URL);
        loginPage.loginByUsernameAndPassword(username, password);
        Assert.assertTrue(productsPage.burgerMenuElement().isDisplayed(), "Элемент меню должен отображаться на странице");
        //Нажимаем на кнопку меню
        productsPage.burgerMenuElement().click();
        //Ожидаем элемент не более 10 секунд
//        productsPage.wait.until(ExpectedConditions.visibilityOf(productsPage.LogoutInBurgerMenuElement()));

        productsPage.LogoutInBurgerMenuElement().click();

        Assert.assertTrue(loginPage.buttonLogin().isDisplayed(), "Кнопка logout должна отображаться на странице");
    }
}
