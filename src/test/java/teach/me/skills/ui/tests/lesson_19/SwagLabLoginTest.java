package teach.me.skills.ui.tests.lesson_19;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import teach.me.skills.ui.tests.BaseTest;
import teach.me.skills.project.swag.labs.pages.LoginPage;
import teach.me.skills.project.swag.labs.pages.ProductsPage;

import static teach.me.skills.framework.driver_manager.DriverManager.getDriver;


public class SwagLabLoginTest extends BaseTest {
    LoginPage loginPage;
    ProductsPage productsPage;

    @BeforeMethod
    public void initPages(){
        loginPage = new LoginPage(getDriver());
        productsPage = new ProductsPage(getDriver());
    }

    @Test
    public void authTest() {
        String login = "standard_user",
                password = "secret_sauce";

        openPage(SWAG_LABS_LOADING_PAGE_URL);

        loginPage.loginByUsernameAndPassword(login, password);
        Assert.assertTrue(productsPage.isHeaderLabelDisplayed());
    }
}
