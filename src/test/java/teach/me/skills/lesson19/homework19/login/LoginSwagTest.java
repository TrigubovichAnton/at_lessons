package teach.me.skills.lesson19.homework19.login;

import lombok.extern.log4j.Log4j2;
import org.testng.Assert;
import org.testng.annotations.Test;
import teach.me.skills.BaseTest;
@Log4j2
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
