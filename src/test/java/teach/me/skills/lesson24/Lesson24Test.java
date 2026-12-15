package teach.me.skills.lesson24;

import lombok.extern.log4j.Log4j2;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import teach.me.skills.BaseTest;
import teach.me.skills.swag_labs.DTO.ProductDTO;
import teach.me.skills.swag_labs.pages.ProductsPage;
import java.io.File;
@Log4j2
public class Lesson24Test extends BaseTest {

    private ProductsPage productsPage;

    @BeforeMethod
    public void initPages() {
        productsPage = new ProductsPage(getDriver());
    }

    @Test(testName = "Тестирование функционала логин")
    public void loginTest() {
        log.info("Начало проверки авторизации");
        loginAsStandardUser();

        Assert.assertTrue(
                productsPage.isHeaderLabelDisplayed(),
                "Хэдер лэйбл должен присутствовать на странице"
        );
        log.info("Страница Products успешно открыта после авторизации");
    }

    @Test
    public void productCheckTest() {
        log.info("Начало проверки данных товара");
        ProductDTO product = new ProductDTO(
                "Sauce Labs Bolt T-Shirt",
                "Get your testing superhero on with the Sauce Labs bolt T-shirt."
                        + " From American Apparel, 100% ringspun combed cotton, heather gray with red bolt.",
                "$15.99",
                "Add to cart",
                new File(""));

        log.info("Подготовлены ожидаемые данные товара: {}", product.getProductName());

        loginAsStandardUser();
        productsPage.waitPageOpen();
        log.info("Страница Products открыта");

        Assert.assertTrue(
                productsPage.isHeaderLabelDisplayed(),
                "После авторизации должна открыться страница Products"
        );

        log.info("Начата проверка товара: {}", product.getProductName());
        productsPage.verifyProductByName(product);
        log.info("Проверка товара завершена успешно");
    }
}
