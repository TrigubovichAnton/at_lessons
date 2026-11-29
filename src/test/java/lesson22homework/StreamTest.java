package lesson22homework;

import base.BaseTest;
import org.example.bug.bug.pages.LoginPage;
import org.example.bug.bug.pages.ProductPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

public class StreamTest extends BaseTest {
    LoginPage loginPage;
    ProductPage productPage;

    @BeforeMethod
    public void settings() {
        String username = "standard_user",
                password = "secret_sauce";
        getDriver().get(SWAG_LABS_LOGIN_PAGE_URL);
        loginPage = new LoginPage(getDriver());
        loginPage.loginByUsernameAndPawword(username, password);
        productPage = new ProductPage(getDriver());
    }

    @Test
    public void checkAllItemsNames() {
        List<WebElement> itemsNames = getDriver().findElements(By.className("inventory_item_name"));
       List<String> productNames = itemsNames.stream()
               .map(element->element.getText())
               .toList();
boolean findBackpack = productNames.stream()
        .anyMatch(name->name.equals("Sauce Labs Backpack"));
        Assert.assertTrue(findBackpack,"В каталоге должен быть Sauce Labs Backpack");
        }
    }

