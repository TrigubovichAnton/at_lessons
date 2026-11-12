package teach.me.skills.lesson_21;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import teach.me.skills.BaseTest;
import teach.me.skills.pages.LoginPage;
import teach.me.skills.pages.ProductsPage;

public class TestProvider extends BaseTest {
    @Test(dataProvider = "loginData")
    public void loginTest(String username, String password) {
        openPage(SWAG_LABS_LOADING_PAGE_URL);
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginByUsernameAndPassword(username, password);

        ProductsPage productsPage = new ProductsPage(driver);
        Assert.assertTrue(productsPage.isHeaderLabelDisplayed());
    }

    @DataProvider(name = "loginData")
    public Object[][] loginData() {
        return new Object[][]{
                {"standard_user", "secret_sauce"},
                {"locked_out_user", "secret_sauce"},
                {"problem_user", "secret_sauce"},
                {"performance_glitch_user", "secret_sauce"},
                {"error_user", "secret_sauce"},
                {"visual_user", "secret_sauce"},
        };
    }

}
