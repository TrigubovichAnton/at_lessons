package lesson21test;

import lesson19test.BaseTest;
import lesson19test.OldBaseTest;
import org.example.bug.bug.project.swag.labs.pages.LoginPage;
import org.example.bug.bug.project.swag.labs.pages.ProductPage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Lesson21Test extends OldBaseTest {
    @Test(dataProvider = "dataProviderUsernameAndPassword")
    public void loginTest(String username,String password) {
//        String username = "standard_user";
//        String password = "secret_sauce";
        driver.get(SWAG_LABS_LOGIN_PAGE_URL);
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginByUsernameAndPawword(username, password);
        ProductPage productPage = new ProductPage(driver);
        String Title = productPage.getHeaderText();
        Assert.assertEquals(Title, "Swag Labs", "error");
    }

    @DataProvider(name ="dataProviderUsernameAndPassword" )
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
