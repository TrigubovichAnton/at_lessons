package teach.me.skills.ui.tests.lesson23.homework23;

import io.qameta.allure.Step;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import teach.me.skills.project.swag.labs.pages.LoginPage;
import teach.me.skills.project.swag.labs.pages.ProductsPage;
import teach.me.skills.ui.tests.BaseTest;

import static teach.me.skills.framework.driver_manager.DriverManager.getDriver;

public class LoginTest extends BaseTest {

    LoginPage loginPage;
    ProductsPage productsPage;

    @BeforeMethod
    public void initPages() {
        loginPage = new LoginPage(getDriver());
        productsPage = new ProductsPage(getDriver());
    }

    @Test(testName = "Проверка входа в приложение")
    public void loginTest(){
        String login = "standard_user",
                password = "secret_sauce";
        openPage(SWAG_LABS_LOGIN_PAGE_URL);
        loginPage.sendKeysUsername(login);
        loginPage.sendKeysPassword(password);

    }

}
