package teach.me.skills.ui.tests.lesson30.steps;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import teach.me.skills.framework.elements.ButtonElement;

import java.time.Duration;

import static teach.me.skills.framework.driver_manager.DriverManager.createDriver;

public class CheckTasksJavaRushStep {
    protected WebDriver driver;
    protected ButtonElement buttonElement;

    int sizeElements;
    private final By BUTTON_TASKS = By.xpath("//a[@href='/tasks']");

    @Before
    public void init() {
        driver = createDriver();
    }

    @Given("open page javaRush {string}")
    public void openPage(String url) {
        driver.get(url);
    }

    @Given("click the Tasks button")
    public void clickButton() {
        System.out.println("Driver instance: " + System.identityHashCode(driver));
        buttonElement = new ButtonElement(BUTTON_TASKS, "buttonTask");
        buttonElement.clickButton("Tasks");
        try {
            Thread.sleep(1000); // Задержка ровно 3 секунды (3000 миллисекунд)
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        Assert.assertEquals(12, countElements(), "The page did not load completely");
    }

    @And("enter text into the search field {string}")
    public void inputText(String text) {
        driver.findElement(By.cssSelector("div.filter__slot input")).sendKeys(text);
        String actualText = driver.findElement(By.cssSelector("div.filter__slot input")).getAttribute("value");
        Assert.assertEquals(actualText, text, "The text was not entered or does not match");
    }

    @And("click the Find button")
    public void clickButtonFind() {
        driver.findElement(By.cssSelector("div.search__button button")).click();
    }

    @Then("verify that the filter works")
    public void veryfyFilterWorks() {
        Assert.assertEquals(1, countElements(), "The page did not load completely");
    }

    @After
    public void closeDriver() {
        driver.quit();
    }

    public int countElements() {
        return sizeElements = driver.findElements(By.cssSelector("ul.tasks-list li.tasks-list__item")).size();
    }
}
