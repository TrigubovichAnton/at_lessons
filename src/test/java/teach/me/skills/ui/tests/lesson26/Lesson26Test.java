package teach.me.skills.ui.tests.lesson26;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;
import teach.me.skills.ui.tests.BaseTest;
import teach.me.skills.ui.tests.lesson26.elements.DropdownElement;
import teach.me.skills.project.swag.labs.pages.LoginPage;

import java.util.List;

import static teach.me.skills.framework.driver_manager.DriverManager.getDriver;

/**
 * lesson26: тест логина на Swag Labs + тест выпадающего списка на the-internet.
 *
 * ПРАВКА: в loginTest использовалась необъявленная переменная loginPage
 * ("cannot find symbol: variable loginPage"). Добавлено создание
 * LoginPage loginPage = new LoginPage(getDriver()); + import LoginPage.
 * getDriver() теперь доступен через BaseTest.getDriver().
 */
public class Lesson26Test extends BaseTest {
    @Test(testName = "Тестирование функционала логин")
    public void loginTest() {
        String username = "standard_user",
                password = "secret_sauce";

        openPage(SWAG_LABS_LOGIN_PAGE_URL);

        // ПРАВКА: переменная loginPage не была объявлена/инициализирована ("cannot find symbol: variable loginPage").
        // Создаём LoginPage поверх текущего WebDriver. Добавлен импорт teach.me.skills.project.swag.labs.pages.LoginPage.
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.loginByUsernameAndPassword(username, password);

//        Assert.assertTrue(
//                productsPage.isHeaderLabelDisplayed(),
//                "Хэдер лэйбл должен присутствовать на странице"
//        );
    }

//    By element = getDriver().findElement(By.xpath("//a[@href='/dropdown']"));
    DropdownElement dropdownElement = new DropdownElement(By.xpath("//a[@href='/dropdown']"), "Выпадающий список");

    @Test
    public void dropdownTest(){
        openPage(THE_INTERNET_PAGE_URL);




        WebElement link = getDriver().findElement(By.xpath("//a[@href='/dropdown']"));
        link.click();
        WebElement dropdowlList = getDriver().findElement(By.id("dropdown"));
        Select select = new Select(dropdowlList);

        List<WebElement> allElements = select.getOptions();
        Assert.assertEquals(allElements.size(), 3, "Количество элементов должно быть равным 3");

        select.selectByIndex(1);
        Assert.assertEquals(select.getFirstSelectedOption().getText(), "Option 1", "Текст должен быть равен Option 1");

        select.selectByIndex(2);
        Assert.assertEquals(select.getFirstSelectedOption().getText(), "Option 2", "Текст должен быть равен Option 2");
    }
}
