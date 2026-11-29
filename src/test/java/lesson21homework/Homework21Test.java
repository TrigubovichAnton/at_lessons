package lesson21homework;

import lesson19test.BaseTest;
import org.example.bug.bug.pages.LoginPage;
import org.example.bug.bug.pages.ProductPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Homework21Test extends BaseTest {
    LoginPage loginPage;
    ProductPage productPage;

    @BeforeMethod(onlyForGroups = "swagLabs")
    public void setupSwagLabs() {
        loginPage = new LoginPage(driver);
        loginPage.getLoginPage();
        productPage = new ProductPage(driver);
    }

    @Test(testName = "TyposTest", retryAnalyzer = RetryListener.class)
    public void typosTest() {
        driver.get("https://the-internet.herokuapp.com/typos");
        WebElement text = driver.findElement(By.xpath("//div[@class='example']/p[2]"));
        String actualText = text.getText();
        String expectedText = "Sometimes you'll see a typo, other times you won't.";
        Assert.assertEquals(actualText, expectedText, "Ошибка, текст не совпадает");
    }

    @Test(testName = "LoginTest", groups = "swagLabs")
    public void loginTest() {
        String username = "standard_user";
        String password = "secret_sauce";
        loginPage.loginByUsernameAndPawword(username, password);
        String Title = productPage.getHeaderText();
        Assert.assertEquals(Title, "Swag Labs", "Ошибка: не совпадает заголовок сайта");
    }

    @Test(testName = "dependsOnMethodsTest", dependsOnMethods = {"loginTest"}, groups = "swagLabs")
    public void dependsOnMethodsTest() {
        String username = "standard_user";
        String password = "secret_sauce";
        loginPage.loginByUsernameAndPawword(username, password);
        String Title = productPage.getHeaderText();
        Assert.assertEquals(Title, "Swag Labs", "Ошибка: не совпадает заголовок сайта");
        productPage.ButtonClick();
        Assert.assertEquals(productPage.CartText(), "1", "Ошибка: в корзину добавлено больше или меньше одного товара");
    }
}
