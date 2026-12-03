package homework24;

import lesson19test.BaseTest;
import org.example.bug.bug.dto.ProductDTO;
import org.example.bug.bug.pages.LoginPage;
import org.example.bug.bug.pages.ProductPage;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Homework24Test extends BaseTest {
    ProductPage productPage;
    LoginPage loginPage;

    @BeforeMethod
    public void setup() {
        loginPage = new LoginPage(getDriver());
        productPage = new ProductPage(getDriver());
    }

    @Test
    public void productTest() {
        ProductDTO productDTO = new ProductDTO("standard_user",
                "secret_sauce",
                "Sauce Labs Bolt T-Shirt",
                "Get your testing superhero on with the Sauce Labs bolt T-shirt. From American Apparel, 100% ringspun combed cotton, heather gray with red bolt.",
                "$15.99");
        getDriver().get(SWAG_LABS_LOGIN_PAGE_URL);
        loginPage.loginByUsernameAndPawword(productDTO.getUsername(), productDTO.getPassword());
        productPage.waitPageOPen();
        productPage.verify(productDTO);
    }

}
