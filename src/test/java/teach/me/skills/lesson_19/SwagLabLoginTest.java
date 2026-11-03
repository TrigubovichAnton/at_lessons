package teach.me.skills.lesson_19;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import teach.me.skills.BaseTest;
import teach.me.skills.pages.LoginPage;
import teach.me.skills.pages.ProductsPage;


public class SwagLabLoginTest extends BaseTest {
    LoginPage loginPage;
    ProductsPage productsPage;

    @BeforeMethod
    public void initPages(){
        loginPage = new LoginPage(driver);
        productsPage = new ProductsPage(driver);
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
