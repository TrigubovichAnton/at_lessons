package teach.me.skills.ui.tests.lesson_23;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import teach.me.skills.ui.tests.BaseTest;
import teach.me.skills.project.swag.labs.pages.LoginPage;
import teach.me.skills.project.swag.labs.pages.ProductsPage;

import java.util.List;

import static teach.me.skills.framework.driver_manager.DriverManager.getDriver;

public class AllureTest extends BaseTest {
    ProductsPage productsPage;
    LoginPage loginPage;

    @BeforeMethod
    public void initialization(){
        productsPage = new ProductsPage(getDriver());
        loginPage = new LoginPage(getDriver());
        openPage(SWAG_LABS_LOADING_PAGE_URL);
        loginPage.loginByUsernameAndPassword("standard_user", "secret_sauce");
    }

    @Test
    public void filterTest(){
        openPage(SWAG_LABS_PRODUCTS_PAGE_URL);

        WebElement dropdown = getDriver().findElement(productsPage.SORT_CONTAINER);
        Select options = new Select(dropdown);
        options.selectByValue("hilo");

        List<WebElement> prices = getDriver().findElements(By.className("inventory_item_price"));
        String firstPrice = prices.getFirst().getText();
        String secondPrice = prices.get(1).getText();

        firstPrice = firstPrice.replace("$", "");
        secondPrice = secondPrice.replace("$", "");

        Assert.assertTrue(Double.valueOf(firstPrice)>Double.valueOf(secondPrice), "Цена первого товара должна быть больше чем второго");
    }

}
