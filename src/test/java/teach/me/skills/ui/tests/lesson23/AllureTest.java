package teach.me.skills.ui.tests.lesson23;

import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import teach.me.skills.project.swag.labs.pages.LoginPage;
import teach.me.skills.project.swag.labs.pages.ProductsPage;
import teach.me.skills.ui.tests.BaseTest;

import static teach.me.skills.framework.driver_manager.DriverManager.getDriver;

@Epic("Epic: UI тестирование проекта Swag Labs")
@Feature("Feature: Сервис продуктовой страница")
@Story("Story: Тестирование функционала фильтрации продуктов")
public class AllureTest extends BaseTest {

    LoginPage loginPage;
    ProductsPage productsPage;

    @BeforeMethod
    public void initPages() {
        loginPage = new LoginPage(getDriver());
        productsPage = new ProductsPage(getDriver());
    }

    @Test(testName = "Тестирование функционала логин", description = "Тестирование функционала логин")
    @Description("""
            Тесткейс: Страница Products. Сортировка по убыванию цены.
            Предусловия: Залогиниться пользователем.
            1) На странице Products изменить сортировку продуктов на сортировку по убыванию цены.
            2) Проверить что цена 1го продукта меньше цены 2го продукта
            """)
    @Severity(SeverityLevel.BLOCKER)
    @Owner("Тригубович Антон")
    @Link(name = "Страница сайта", url = "https://www.saucedemo.com/")
    @Issue("BUG-11")
    @TmsLink("TC-11")
    public void loginTest() {
        String username = "standard_user",
                password = "secret_sauce";

        openPage(SWAG_LABS_LOGIN_PAGE_URL);
        loginPage.loginByUsernameAndPassword(username, password);

//        Allure.step("Проводим проверку что станица Products открыта");
        assertF();
    }

    @Step("Проводим проверку что станица Products открыта")
    public void assertF(){
        Assert.assertFalse(
                productsPage.isHeaderLabelDisplayed(),
                "Хэдер лэйбл должен присутствовать на странице"
        );
    }

    @Test
    public void firstTest() {
        String money = "$59.13";
//        money = money.replace("$", "");
        double moneyDouble = Double.valueOf(money);
        System.out.println(moneyDouble + 1);
        String moneyString = String.valueOf(moneyDouble);
        System.out.println(moneyString);
    }
}