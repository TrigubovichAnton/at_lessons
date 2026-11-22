package teach.me.skills.lesson24;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import teach.me.skills.BaseTest;
import teach.me.skills.dto.ProductDTO;
import teach.me.skills.pages.LoginPage;
import teach.me.skills.pages.ProductsPage;

public class Lesson24Test extends BaseTest {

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
        loginPage
                .sendLogin(username)
                .sendPassword(password)
                .clickOnLoginButton();

        productsPage.waitPageOpen();
        Assert.assertTrue(
                productsPage.isHeaderLabelDisplayed(),
                "Хэдер лэйбл должен присутствовать на странице"
        );
    }

    @Test
    public void productTest() {
        ProductDTO product = getProductForTest();

        productsPage.verify(product);
    }
}
