package teach.me.skills.ui.tests.lesson26;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import teach.me.skills.framework.elements.ButtonElement;
import teach.me.skills.framework.elements.DropdownElement;
import teach.me.skills.framework.elements.InputElement;
import teach.me.skills.project.swag.labs.pages.LoginPage;
import teach.me.skills.project.swag.labs.pages.ProductsPage;
import teach.me.skills.ui.tests.BaseTest;

import static teach.me.skills.framework.driver_manger.DriverManager.getDriver;

public class Lesson26Test extends BaseTest {

    LoginPage loginPage;
    ProductsPage productsPage;

    private By INPUT_LOGIN = By.id("user-name");
    private By INPUT_PASSWORD = By.id("password");
    private By LOGIN_BUTTON = By.name("login-button");

    @BeforeMethod
    public void initPages() {
        loginPage = new LoginPage(getDriver());
        productsPage = new ProductsPage(getDriver());
    }

    @Test(testName = "Тестирование функционала логин")
    public void loginTest() {
        String username = "standard_user",
                password = "secret_sauce";

        openPage(SWAG_LABS_LOGIN_PAGE_URL);
        new InputElement(INPUT_LOGIN, "Поле ввода логина").inputText(username);
        new InputElement(INPUT_PASSWORD, "Поле ввода пароля").inputSecretText(password);
        new ButtonElement(LOGIN_BUTTON, "Кнопка логин").click();
        new ButtonElement("login", "Кнопка логин").click();

        productsPage.waitPageOpen();
        Assert.assertTrue(
                productsPage.isHeaderLabelDisplayed(),
                "Хэдер лэйбл должен присутствовать на странице"
        );
    }

    @Test
    public void newLoginTest() {
        openPage(SWAG_LABS_LOGIN_PAGE_URL);
        loginPage.loginByUsernameAndPasswordByElements(STANDARD_USER);

        productsPage.waitPageOpen();
        Assert.assertTrue(
                productsPage.isHeaderLabelDisplayed(),
                "Хэдер лэйбл должен присутствовать на странице"
        );
    }

    @Test
    public void selectTest() {
        openPage("https://the-internet.herokuapp.com/dropdown");

        DropdownElement dropdown = new DropdownElement(By.id("dropdown"), "Dropdown List");
        dropdown.selectByText("Option 1");
        Assert.assertEquals(dropdown.getFirstSelectedOption(), "Option 1");
        dropdown.selectByIndex(2);
        Assert.assertEquals(dropdown.getFirstSelectedOption(), "Option 2");
    }
}
