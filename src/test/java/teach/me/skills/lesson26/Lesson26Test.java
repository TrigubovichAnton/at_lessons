package teach.me.skills.lesson26;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import teach.me.skills.BaseTest;
import teach.me.skills.pages.ProductsPage;

public class Lesson26Test extends BaseTest {

    private final By INPUT_LOGIN = By.id("user-name");
    private final By INPUT_PASSWORD = By.id("password");
    private final By LOGIN_BUTTON = By.name("login-button");

    @Test(testName = "Тестирование функционала логин")
    public void loginTest() {
        String username = "standard_user",
                password = "secret_sauce";

        openPage(SWAG_LABS_LOGIN_PAGE_URL);
        new BaseElement(INPUT_LOGIN, "Поле ввода логина").inputText(username);
        new BaseElement(INPUT_PASSWORD, "Поле ввода пароля").inputSecretText(password);
        new BaseElement(LOGIN_BUTTON, "Кнопка логин").click();

        ProductsPage productsPage = new ProductsPage(getDriver());
        productsPage.waitPageOpen();
        Assert.assertTrue(
                productsPage.isHeaderLabelDisplayed(),
                "Хэдер лэйбл должен присутствовать на странице");
    }

    @Test(testName = "Выбор значения в выпадающем списке")
    public void selectTest() {
        openPage(THE_INTERNET_PAGE_URL + "dropdown");

        DropdownElement dropdown = new DropdownElement(By.id("dropdown"), "Dropdown List");
        dropdown.selectByText("Option 1");
        Assert.assertEquals(dropdown.getFirstSelectedOption(), "Option 1");
        dropdown.selectByIndex(2);
        Assert.assertEquals(dropdown.getFirstSelectedOption(), "Option 2");
    }

    @Test(testName = "Установка и снятие отметки у чекбоксов")
    public void checkboxTest() {
        openPage(THE_INTERNET_PAGE_URL + "checkboxes");

        CheckboxElement first = new CheckboxElement(By.xpath("(//input[@type='checkbox'])[1]"), "Чекбокс 1");
        CheckboxElement second = new CheckboxElement(By.xpath("(//input[@type='checkbox'])[2]"), "Чекбокс 2");

        Assert.assertFalse(first.isChecked(), "Чекбокс 1 по умолчанию не должен быть отмечен");
        Assert.assertTrue(second.isChecked(), "Чекбокс 2 по умолчанию должен быть отмечен");

        first.check();
        Assert.assertTrue(first.isChecked(), "Чекбокс 1 должен быть отмечен после check()");

        second.uncheck();
        Assert.assertFalse(second.isChecked(), "Чекбокс 2 должен быть снят после uncheck()");
    }
}