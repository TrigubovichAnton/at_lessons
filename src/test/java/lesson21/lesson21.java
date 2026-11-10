package lesson21;

import lesson21.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductPage;

public class lesson21 extends BaseTest {
@Test(dataProvider = "dataProviderUsernameAndPassword")
    public void loginTest() {
//    String username = "standard_user";
//    String password = "secret_sauce";
    driver.get(SWAG_LABS_LOGIN_PAGE_URL);
    LoginPage loginPage = LoginPage(driver);
    loginPage.loginByUsernameAndPawword(u);
    ProductPage productPage = new ProductPage(driver);
    String Title = productPage.getHeaderText();
    Assert.assertEquals(Title, "Swag Labs", "error");
}
@DataProvider
public Object[][] dataProviderUsernameAndPassword(){
return new Object[][]{
        {"standard_user","secret_sauce"},
        {"locked_out_user","secret_sauce"},
        {"problem_user","secret_sauce"},
        {"performance_glitch_user"},
        {"error_user","secret_sauce"},
        {"visual_user","secret_sauce"},
}
}
