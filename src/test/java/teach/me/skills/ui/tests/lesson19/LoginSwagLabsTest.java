package teach.me.skills.ui.tests.lesson19;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import teach.me.skills.project.swag.labs.pages.LoginPage;
import teach.me.skills.project.swag.labs.pages.ProductsPage;
import teach.me.skills.ui.tests.BaseTest;

import static teach.me.skills.framework.driver_manger.DriverManager.getDriver;

@Epic("Epic: UI тестирование проекта Swag Labs")
@Feature("Feature: Сервис логин страницы")
@Story("Story: Тестирование функционала логирования")
public class LoginSwagLabsTest extends BaseTest {

    LoginPage loginPage;
    ProductsPage productsPage;

    @BeforeMethod
    public void initPages() {
        loginPage = new LoginPage(getDriver());
        productsPage = new ProductsPage(getDriver());
    }

    @Test(testName = "Тестирование функционала логин")
    public void loginTest() {
        String username = "standard_user",
                password = "secret_sauce";

        openPage(SWAG_LABS_LOGIN_PAGE_URL);
        loginPage.loginByUsernameAndPassword(username, password);

        Assert.assertTrue(
                productsPage.isHeaderLabelDisplayed(),
                "Хэдер лэйбл должен присутствовать на странице"
        );
    }

    @Test
    public void iframeTest() {
        getDriver().get("https://the-internet.herokuapp.com/iframe");
        getDriver().switchTo().frame(getDriver().findElement(By.id("mce_0_ifr")));
        System.out.println(getDriver().findElement(By.id("tinymce")).getText());
        getDriver().switchTo().defaultContent();
        System.out.println(getDriver().findElement(By.cssSelector(".example h3")).getText());
    }
}
