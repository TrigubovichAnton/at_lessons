package teach.me.skills.lesson19.homework19.login;

import org.testng.Assert;
import org.testng.annotations.Test;
import teach.me.skills.BaseTest;

public class LoginSwagTest extends BaseTest {

    @Test(testName = "Тестирование функционала логин")
    public void loginTest() {
        String username = "standard_user";
        String password = "secret_sauce";

        openPage(SWAG_LABS_LOGIN_PAGE_URL);
        loginPage.loginByUsernameAndPassword(username, password);

        Assert.assertTrue(
                productsPage.isHeaderLaberDisplayed(),
                "Хэдер лэйбл должен присутствовать на странице"
        );
    }
}
