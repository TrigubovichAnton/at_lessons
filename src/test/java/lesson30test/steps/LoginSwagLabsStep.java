package lesson30test.steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lesson30test.hook.SwagLabsHook;
import org.example.bug.bug.project.swag.labs.pages.LoginPage;
import org.example.bug.bug.project.swag.labs.pages.ProductPage;
import org.testng.Assert;

import static lesson30test.hook.SwagLabsHook.driver;

public class LoginSwagLabsStep {
    private LoginPage loginPage;
    private ProductPage productPage;

    @Given("Открыть страницу Swag Labs")
    public void openPage() {
        SwagLabsHook.driver.get("https://www.saucedemo.com/");
        loginPage = new LoginPage(SwagLabsHook.driver);
        productPage = new ProductPage(SwagLabsHook.driver);
    }

    @When("Ввод логина {string}")
    public void putUsername(String username) {
        loginPage.sendLogin(username);
    }
    @And("Ввод пароля {string}")
    public void enterPassword(String password) {
        loginPage.sendPassword(password);
        loginPage.clickOnLoginButton();
    }
    @Then("product Page is opened")
    public void verify(){
        Assert.assertEquals(productPage.getHeaderText(),"Swag Labs","error");
    }
}