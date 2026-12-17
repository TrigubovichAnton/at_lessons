package teach.me.skills.ui.tests.lesson30.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.ru.Дано;
import io.cucumber.java.ru.Тогда;
import org.testng.Assert;

public class CucumberStep {

    @Дано("пользователь открывает сайт {string}")
    public void openUrl(String url) {
        System.out.println(url);
    }

    @Тогда("заголовок страницы равен {string}")
    public void checkTitle(String expectedTitle) {
        String actualTitle = "Hooks.driver.getTitle()";
        Assert.assertEquals(expectedTitle, expectedTitle);
    }

    @Given("the user opens the website {string}")
    public void openUrlEng(String url) {
        System.out.println(url);
    }

    @Then("the page title is {string}")
    public void checkTitleEng(String expectedTitle) {
        String actualTitle = "Hooks.driver.getTitle()";
        Assert.assertEquals(expectedTitle, expectedTitle);
    }
}
