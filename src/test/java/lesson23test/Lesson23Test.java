package lesson23test;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import jdk.jfr.Description;
import lesson19test.BaseTest;
import lesson19test.OldBaseTest;
import org.example.bug.bug.project.swag.labs.pages.LoginPage;
import org.example.bug.bug.project.swag.labs.pages.ProductPage;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

@Test(testName = "allurtest",description = "Предусловия: Залогиниться пользователем.")
@Description("Тесткейс: Страница Products. Сортировка по убыванию цены.\n" +
        "Предусловия: Залогиниться пользователем.\n" +
        "1) На странице Products изменить сортировку продуктов на сортировку по убыванию цены.\n" +
        "2) Проверить что цена 1го продукта меньше цены 2го продукта")
@Epic("Epic: UI тестирование проекта Swag Labs")
@Feature("Feature: Сервис продуктовой  страницы")
@Story("Story: Тестирование функционала фильтрации")
public class Lesson23Test extends OldBaseTest {

    public void logintest() {
        String username = "standard_user";
        String password = "secret_sauce";
        driver.get(SWAG_LABS_LOGIN_PAGE_URL);
        LoginPage loginPage = new LoginPage(driver);
        ProductPage productPage = new ProductPage(driver);
        loginPage.loginByUsernameAndPawword(username, password);
        productPage.CliclSort();
        productPage.CliclHightToLow();
        String price49 = driver.findElement(By.xpath("(//*[@data-test='inventory-item-price'])[1]")).getText();
        String price29 = driver.findElement(By.xpath("(//*[@data-test='inventory-item-price'])[2]")).getText();
        price49 = price49.replace("$", "");
        price29 = price29.replace("$", "");
        double doubleprice49 = Double.valueOf(price49);
        double doubleprice29 = Double.valueOf(price29);
        Assert.assertTrue(doubleprice49 > doubleprice29, "Ошибка сравнения");
    }
}
