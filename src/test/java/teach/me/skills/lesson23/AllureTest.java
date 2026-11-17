package teach.me.skills.lesson23;

import io.qameta.allure.*;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;
import teach.me.skills.BaseTest;

@Epic("Epic")
@Feature("Faeture")
@Story("Story")
public class AllureTest extends BaseTest {
    @Test (testName = "Тест для работы с репортом allure", description = "тестовое описание")
    @Description("тест тест тест тест тест тест тест тест тест тест тест тест тест тест тест тест тест тест тест тест тест " +
            "тест тест тест тест тест тест тест тест тест тест тест тест тест тест ")
    public void sortProductsTest(){
        String username = "standard_user";
        String password = "secret_sauce";

        openPage(SWAG_LABS_LOGIN_PAGE_URL);
        loginPage.loginByUsernameAndPassword(username, password);

        Select select = new Select(productsPage.prodectSortContainerElement());
        select.selectByValue("hilo");

        String strPrice1 = productsPage.priceOneElement().getText();
        String strPrice2 = productsPage.priceTwoElement().getText();

        strPrice1 = strPrice1.replace("$", "");
        strPrice2 = strPrice2.replace("$", "");

        double doubPrice1 = Double.parseDouble(strPrice1);
        double doubPrice2 = Double.parseDouble(strPrice2);

        Assert.assertTrue(doubPrice1 > doubPrice2, "Цена первого товара должна быть больше чем цена второго товара");
    }
}
