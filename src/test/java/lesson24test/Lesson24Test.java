package lesson24test;

import lesson19test.BaseTest;
import lesson19test.OldBaseTest;
import org.example.bug.bug.project.swag.labs.pages.LoginPage;
import org.example.bug.bug.project.swag.labs.pages.ProductPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Lesson24Test extends OldBaseTest {
    @Test
    public void loginTest(){
        String username = "standard_user",
                password = "secret_sauce";
        driver.get(SWAG_LABS_LOGIN_PAGE_URL);
        LoginPage loginPage = new LoginPage(driver);
        ProductPage productPage = new ProductPage(driver);
        loginPage
                .sendLogin(username)
                .sendPassword(password)
                .clickOnLoginButton();
        String Title = productPage.getHeaderText();
        Assert.assertEquals(Title,"Swag Labs","error");
    }

    @Test
    public void itemCheckTest(){
        String username = "standard_user",
                password = "secret_sauce",
                productName = "Sauce Labs Bolt T-Shirt",
                 description = "Get your testing superhero on with the Sauce Labs bolt T-shirt. From American Apparel, 100% ringspun combed cotton, heather gray with red bolt.",
                price = "$15.99",
        productButtonText = "Add to cart";

driver.get(SWAG_LABS_LOGIN_PAGE_URL);
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginByUsernameAndPawword(username,password);
        ProductPage productPage = new ProductPage(driver);
productPage.verifyProductByName(productName,description,price,productButtonText);

    }
}
