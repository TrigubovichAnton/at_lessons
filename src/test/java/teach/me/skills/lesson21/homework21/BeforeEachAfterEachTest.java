package teach.me.skills.lesson21.homework21;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import teach.me.skills.BaseTest;
import teach.me.skills.pages.LoginPage;
import teach.me.skills.pages.ProductsPage;

public class BeforeEachAfterEachTest extends BaseTest {
    WebDriver driver = new FirefoxDriver();
    LoginPage loginPage1 = new LoginPage(driver);
    ProductsPage productsPage1 = new ProductsPage(driver);

    //BeforeEach запускается перед каждым тестом
    @BeforeEach
    public void loginInSwag() {
        //Здесь все стандартно. Этот кусок кода используется везде
        String username = "standard_user";
        String password = "secret_sauce";
        driver.get("https://www.saucedemo.com/");
        loginPage1.fieldLogin().sendKeys(username);
        loginPage1.fieldPassword().sendKeys(password);
        loginPage1.buttonLogin().click();

        Assertions.assertTrue(
                productsPage1.isHeaderLaberDisplayed(),
                "Хэдер лэйбл должен присутствовать на странице"
        );
        //Создаем cookie для того, что бы не выполнять логин каждый раз
        Cookie fixedCookie = new Cookie.Builder("session-username", "standard_user")
                .domain("www.saucedemo.com") // Укажите ваш домен
                .path("/")
                .isSecure(true)      // <--- ГЛАВНОЕ ИСПРАВЛЕНИЕ: явно указываем Secure
                .sameSite("None")    // Оставляем SameSite=None, так как он нужен для кросс-сайта
                .build();

        //Добавляем созданный cookie для авторизации
        driver.manage().addCookie(fixedCookie);
    }

    @Test
    public void aboutPageTest() {
        //Открываем нужную страницу, без логина и пароля
        driver.navigate().to("https://www.saucedemo.com/inventory.html");
        productsPage1.wait.until(ExpectedConditions.visibilityOf(productsPage1.burgerMenuElement()));
        productsPage1.burgerMenuElement().click();
        productsPage1.wait.until(ExpectedConditions.visibilityOf(productsPage1.aboutInBurgerMenuElement()));
        Assertions.assertTrue(productsPage1.aboutInBurgerMenuElement().isDisplayed(), "Кнопка about должна отображаться на странице");
        productsPage1.aboutInBurgerMenuElement().click();
        Assertions.assertEquals(driver.findElement(By.xpath("//body")).getText(), "403 Forbidden", "Текст должен соответсвовать 403 Forbidden");
    }

    @AfterEach
    public void closeDriver() {
        driver.quit();
    }

}
