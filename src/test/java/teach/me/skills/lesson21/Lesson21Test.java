package teach.me.skills.lesson21;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import teach.me.skills.BaseTest;
import teach.me.skills.pages.LoginPage;
import teach.me.skills.pages.ProductsPage;
import static java.sql.DriverManager.getDriver;

public class Lesson21Test extends BaseTest {

    @Test(dataProvider = "dataProviderUsernameAndPassword")
    public void loginTest(String username, String password) {
        WebDriver driver = getDriver();

        openPage(SWAG_LABS_LOGIN_PAGE_URL);
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginByUsernameAndPassword(username, password);

        ProductsPage productsPage = new ProductsPage(driver);
        boolean title = productsPage.isHeaderLabelDisplayed();
        Assert.assertEquals(title, "Swag Labs", "Page title does not match");
    }

    @DataProvider(name = "dataProviderUsernameAndPassword")
    public Object[][] dataProviderUsernameAndPassword() {
        return new Object[][]{
                {"standard_user", "secret_sauce"},
                {"locked_out_user", "secret_sauce"},
                {"problem_user", "secret_sauce"},
                {"performance_glitch_user", "secret_sauce"},
                {"error_user", "secret_sauce"},
                {"visual_user", "secret_sauce"}
        };
    }
}
