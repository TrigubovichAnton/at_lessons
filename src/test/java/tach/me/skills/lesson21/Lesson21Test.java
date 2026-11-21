package tach.me.skills.lesson21;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import tach.me.skills.homework19.BaseTest.BaseTest;
import teach.me.skills.pages.LoginPage;
import teach.me.skills.pages.ProductsPage;

public class Lesson21Test extends BaseTest {

    @Test(dataProvider = "dataProviderUsernamePassword")
    public void logPassTest(String user, String pass){
        loginPage = new LoginPage(driver);
        productsPage = new ProductsPage(driver);

        openPage(SWAG_LABS_LOGIN_PAGE_URL);
        loginPage.loginByUsernameAndPassword(user, pass);

        Assert.assertTrue(
                productsPage.isHeaderLaberDisplayed(),
                "Хэдер лэйбл должен присутствовать на странице"
        );
    }

    @DataProvider(name = "dataProviderUsernamePassword")
    public Object[][] dataProviderUsernamePassword(){
        return new Object[][]{
                {"standard_user", "secret_sauce"},
                {"locked_out_user", "secret_sauce"},
                {"standard_user", "secret_sauce"},
                {"problem_user", "secret_sauce"},
                {"performance_glitch_user", "secret_sauce"},
                {"error_user", "secret_sauce"},
                {"visual_user", "secret_sauce"}
        };
    }
}
