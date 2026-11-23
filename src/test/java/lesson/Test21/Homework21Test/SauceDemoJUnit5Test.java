package lesson.Test21.Homework21Test;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import pages.LoginPage;
import pages.ProductsPage;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class SauceDemoJUnit5Test {

    private WebDriver driver;
    private boolean isLoginPassed = false;

    @BeforeEach
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);
        options.setExperimentalOption("prefs", prefs);

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @ParameterizedTest(name = "Проверка входа для: {0}")
    @CsvSource({
            "standard_user, secret_sauce",
            "problem_user, secret_sauce",
            "performance_glitch_user, secret_sauce"
    })
    @Order(1)
    public void parameterizedLoginTest(String username, String password) {
        driver.get("https://saucedemo.com");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginByUsernameAndPassword(username, password);

        ProductsPage productsPage = new ProductsPage(driver);
        assertTrue(productsPage.isHeaderLabelDisplayed(),
                "Не удалось войти под пользователем: " + username);

        isLoginPassed = true;
    }

    @Test
    @Order(2)
    public void userActionsAfterLoginTest() {

        assumeTrue(isLoginPassed, "Тест пропущен, так как логин не прошёл");

        driver.get("https://saucedemo.com");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginByUsernameAndPassword("standard_user", "secret_sauce");

        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
        String badgeText = driver.findElement(By.className("shopping_cart_badge")).getText();

        assertEquals("1", badgeText, "Счётчик корзины не обновился");
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
