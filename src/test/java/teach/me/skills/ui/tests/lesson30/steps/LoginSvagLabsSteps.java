package teach.me.skills.ui.tests.lesson30.steps;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.But;
import io.cucumber.java.en.Given;
import org.openqa.selenium.WebDriver;
import teach.me.skills.project.swag.labs.pages.LoginPage;
import teach.me.skills.project.swag.labs.pages.ProductsPage;

import static teach.me.skills.framework.driver_manager.DriverManager.createDriver;

public class LoginSvagLabsSteps {
    WebDriver driver;
    LoginPage loginPage;
    ProductsPage productsPage;

    @Before
    public void init() {
        driver = createDriver();
        loginPage = new LoginPage(driver);
        productsPage = new ProductsPage(driver);
    }

    @Given("open page {string}")
    public void openPageCucumber(String page){
        driver.get(page);
    }

    @But("we found error {string}")
    public void error(String actualTextEror){
        loginPage.assertLoginErrorText(actualTextEror);
    }

    @Given("input login {string}")
    public void inputUserName(String userName){
        loginPage.sendKeysUsername(userName);
    }

    @Given("input password {string}")
    public void inputPassword(String password){
        loginPage.sendKeysPassword(password);
    }

    @Given("press button")
    public void pressButton(){
        loginPage.clickOnLoginButton();
    }

    @Given("product page is opened")
    public void checkOpenedPage(){
        productsPage.isHeaderLabelDisplayed();
    }

    @After
    public void closeDriver() {
        driver.quit();
    }

}
