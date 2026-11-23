package lesson.Test21;

import lesson.Test19.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductsPage;

public class Lesson21Test extends BaseTest {

    @Test(dataProvider = "DataProviderUsernameAndPassword")
    public void loginTest(String username, String password) {
        // String username = "standard_user";
        // String password = "secret_sauce";
        driver.get(SWAG_LABS_LOGIN_PAGE_URL);
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginByUsernameAndPassword(username, password);
        ProductsPage productsPage = new ProductsPage(driver);
        Boolean isHeaderLabelDisplayed = productsPage.isHeaderLabelDisplayed();
        Assert.assertTrue(isHeaderLabelDisplayed, "На старнице не отображается заголовок Swag Labs");

    }

    @DataProvider(name = "DataProviderUsernameAndPassword")
    public Object[][] DataProviderUsernameAndPassword() {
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
