package teach.me.skills.lesson21.homework21;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import teach.me.skills.pages.LoginPage;
import teach.me.skills.pages.ProductsPage;

import java.util.stream.Stream;

public class ParamTest {
    WebDriver driver = new FirefoxDriver();
    LoginPage loginPage1 = new LoginPage(driver);
    ProductsPage productsPage1 = new ProductsPage(driver);

    //Создаем Steam со списком пользователей для авторизации
    static Stream<String> logins() {
        return Stream.of("standard_user", "problem_user", "standard_user");
    }

    //Данный тест будет запушен 3 раза с разными пользователями
    @ParameterizedTest
    //Передаем метод, в котором перечислили все пользователи
    @MethodSource("logins")
    public void loginInSwag(String login) {
        String password = "secret_sauce";
        driver.get("https://www.saucedemo.com/");
        loginPage1.fieldLogin().sendKeys(login);
        loginPage1.fieldPassword().sendKeys(password);
        loginPage1.buttonLogin().click();

        Assertions.assertTrue(
                productsPage1.isHeaderLaberDisplayed(),
                "Хэдер лэйбл должен присутствовать на странице"
        );
    }

    @AfterEach
    public void closeDriver() {
        driver.quit();
    }
}
