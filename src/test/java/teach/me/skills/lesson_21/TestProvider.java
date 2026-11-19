package teach.me.skills.lesson_21;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import teach.me.skills.BaseTest;
import teach.me.skills.pages.LoginPage;
import teach.me.skills.pages.ProductsPage;

@Epic("Тестирование страницы авторизации на сайте SWAG LABS")
public class TestProvider extends BaseTest {
    @Description("Тестирование страницы авторизации с разными входными данными")
    @Test(dataProvider = "loginData")
    public void loginTest(String username, String password) {
        openPage(SWAG_LABS_LOADING_PAGE_URL);
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.loginByUsernameAndPassword(username, password);

        ProductsPage productsPage = new ProductsPage(getDriver());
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
