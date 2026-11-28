package lesson26test;

import lesson19test.BaseTest;
import org.example.bug.bug.pages.LoginPage;
import org.example.bug.bug.pages.ProductPage;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Lesson26Test extends BaseTest {
    LoginPage loginPage;
    ProductPage productPage;

    private By INPUT_LOGIN = By.xpath("//*[@id='user-name']");
    private By INPUT_PASSWORD = By.xpath("//*[@id='password']");
    private By LOGIN_BUTTON = By.xpath("//*[@id='login-button']");
    @BeforeMethod
    public void initPages(){
        loginPage = new LoginPage(getDriver());
        productPage = new ProductPage(getDriver());
    }
    @Test
    public void selectTest() {
        getDriver().get("https://the-internet.herokuapp.com/dropdown");

        DropdownElement dropdown = new DropdownElement(By.id("dropdown"), "Dropdown List");
        dropdown.selectByText("Option 1");
        Assert.assertEquals(dropdown.getFirstSelectedOption(), "Option 1");
        dropdown.selectByIndex(2);
        Assert.assertEquals(dropdown.getFirstSelectedOption(), "Option 2");
    }
}
