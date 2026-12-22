package teach.me.skills.Lesson30.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class CalculatorStep {

    private int actualResult;

    @Given("Тестовая модель калькулятора: {string}")
    public void calcModel(String modelNumber) {
        System.out.println("Тестовая модель калькулятора: " + modelNumber);
    }

    @When("Когда мы складываем числа {int} и {int}")
    public void sum(int firstNumber, int secondNumber) {
        actualResult = firstNumber + secondNumber;
    }

    @When("Когда мы вычитаем числа {int} и {int}")
    public void subtract(int firstNumber, int secondNumber) {
        actualResult = firstNumber - secondNumber;
    }

    @And("Когда мы добавили {int}")
    public void add(int number) {
        actualResult += number;
    }

    @And("Когда мы убавили {int}")
    public void decrease(int number) {
        actualResult -= number;
    }

    @Then("Тогда мы получаем корректный результат {int}")
    public void result(int expectedResult) {
        Assert.assertEquals(actualResult, expectedResult);
    }
}
