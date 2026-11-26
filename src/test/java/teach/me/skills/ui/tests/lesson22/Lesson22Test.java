package teach.me.skills.ui.tests.lesson22;

import org.assertj.core.api.SoftAssertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import teach.me.skills.ui.tests.BaseTest;

import java.util.List;

import static teach.me.skills.framework.driver_manger.DriverManager.getDriver;

public class Lesson22Test extends BaseTest {

    @Test
    public void systemVariableTest() {
        // Установить VM options -DbrowserName=chrome
        System.out.println(System.getProperty("baseUrl"));
    }

    @Test(invocationCount = 10, threadPoolSize = 3)
    public void loadTestEndpoint() {
        System.out.println("Поток: " + Thread.currentThread().getId());
        getDriver().get(SWAG_LABS_LOGIN_PAGE_URL);
    }

    @Test
    public void streamJavaTest() {
        getDriver().get(THE_INTERNET_PAGE_URL);
        List<WebElement> urls = getDriver().findElements(By.xpath("//li//a"));
        System.out.println(urls.get(0).getText());
        for (WebElement element : urls)
            System.out.println(urls);
        urls.stream()
                .map(webElement -> webElement.getText())
                .forEach(
                        text -> System.out.println(text)
                );

        List<String> urlsText = urls.stream()
                .map(webElement -> webElement.getText())
                .toList();
        System.out.println(urlsText);

        urls.stream()
                .map(webElement -> webElement.getText())
                .filter(text -> text.contains("Drop"))
                .forEach(
                        text -> System.out.println(text)
                );
    }

    @Test
    public void softAssertsTest() {
        getDriver().get("https://the-internet.herokuapp.com/checkboxes");

        WebElement checkbox1 = getDriver().findElement(By.xpath("//input[1]"));
        WebElement checkbox2 = getDriver().findElement(By.xpath("//input[2]"));
        checkbox1.getAttribute("checked");
        checkbox2.getAttribute("checked");

        Assert.assertNull(checkbox1.getAttribute("checked"), "Чекбокс1 должен быть не выбран");
        Assert.assertEquals(checkbox2.getAttribute("checked"), "true", "Чекбокс2 должен быть выбран");

        SoftAssert softAssert = new SoftAssert();
        softAssert.assertNotNull(checkbox1.getAttribute("checked"), "Чекбокс1 должен быть не выбран");
        softAssert.assertEquals(checkbox2.getAttribute("checked"), "false", "Чекбокс2 должен быть выбран");
        softAssert.assertAll();

        SoftAssertions.assertSoftly(softAssertions -> {
            softAssertions.assertThat(checkbox1.getAttribute("checked"))
                    .as("Чекбокс1 должен быть не выбран")
                    .isNotNull();
            softAssertions.assertThat(checkbox2.getAttribute("checked"))
                    .as("Чекбокс2 должен быть выбран")
                    .isEqualTo("false");
        });
    }
}
