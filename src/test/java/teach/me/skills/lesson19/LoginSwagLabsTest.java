package teach.me.skills.lesson19;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import teach.me.skills.BaseTest;
import teach.me.skills.pages.LoginPage;
import teach.me.skills.pages.ProductsPage;

public class LoginSwagLabsTest extends BaseTest {

    LoginPage loginPage;
    ProductsPage productsPage;

    @BeforeMethod
    public void initPages() {
//        loginPage = new LoginPage(getDriver());
//        productsPage = new ProductsPage(getDriver());
    }

    @Test(testName = "Тестирование функционала логин")
    public void loginTest() {
        String username = "standard_user",
                password = "secret_sauce";

        openPage(SWAG_LABS_LOGIN_PAGE_URL);
        loginPage.loginByUsernameAndPassword(username, password);

//        Assert.assertTrue(
//                productsPage.isHeaderLabelDisplayed(),
//                "Хэдер лэйбл должен присутствовать на странице"
//        );
    }

    @Test
    public void iframeTest(){
//        getDriver().get("https://the-internet.herokuapp.com/iframe");
//        getDriver().switchTo().frame(getDriver().findElement(By.id("mce_0_ifr")));
//        System.out.println(getDriver().findElement(By.id("tinymce")).getText());
//        getDriver().switchTo().defaultContent();
//        System.out.println(getDriver().findElement(By.cssSelector(".example h3")).getText());
    }
}