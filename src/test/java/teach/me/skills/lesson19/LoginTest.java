package teach.me.skills.lesson19;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import teach.me.skills.BaseTest;
import teach.me.skills.swag_labs.pages.ProductsPage;

public class LoginTest  extends BaseTest {

    ProductsPage productsPage;

    @BeforeMethod
    public void initPages() {
        productsPage = new ProductsPage(driver);
    }

    @Test(testName = "Тестирование функционала логин")
    public void loginTest() {
        loginAsStandardUser();

        Assert.assertTrue(
                productsPage.isHeaderLabelDisplayed(),
                "Хэдер лэйбл должен присутствовать на странице"
        );
    }
}
