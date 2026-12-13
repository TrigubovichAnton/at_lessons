package lesson24test;

import lesson19test.BaseTest;
import lombok.extern.log4j.Log4j2;
import org.example.bug.bug.dto.ProductDTO;
import org.example.bug.bug.pages.LoginPage;
import org.example.bug.bug.pages.ProductPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
@Log4j2
public class Lesson24Test extends BaseTest {
    LoginPage loginPage;
    ProductPage productPage;

    @BeforeMethod
    public void initPages() {
        loginPage = new LoginPage(getDriver());
        productPage = new ProductPage(getDriver());
    }

    @Test
    public void loginTest() {
        log.info("Старт теста по авторизации пользователя");
        String username = "standard_user",
                password = "secret_sauce";
        openPage(SWAG_LABS_INVENTORY_PAGE_URL);
        loginPage
                .sendLogin(username)
                .sendPassword(password)
                .clickOnLoginButton();
        log.info("Проверка заголовка страницы после авторизации");
        Assert.assertEquals(productPage.getHeaderText(), "Swag Labs", "Текст заголовка после авторизации не совпадает с ожидаемым");
    }

    @Test
    public void itemCheckTest() {
        ProductDTO productDTO =  ProductDTO.builder()
                .username("standard_user")
                .password("secret_sauce")
                .productName("Sauce Labs Bolt T-Shirt")
                .productDescription("Get your testing superhero on with the Sauce Labs bolt T-shirt. From American Apparel, 100% ringspun combed cotton, heather gray with red bolt.")
                .productPrice("$15.99")
                .build();

        openPage( SWAG_LABS_LOGIN_PAGE_URL);
        loginPage.loginByUsernameAndPawword(productDTO.getUsername(), productDTO.getPassword());
        log.info("Проверка заголовка страницы после авторизации");
        Assert.assertEquals(productPage.getHeaderText(), "Swag Labs", "Текст заголовка после авторизации не совпадает с ожидаемым");
        productPage.verifyProductByName(productDTO);
    }
}
