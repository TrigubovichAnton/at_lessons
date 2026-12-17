package teach.me.skills.ui.tests.lesson30.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class CalculatorStep {

    private int actualSumResult;

    @Given("Тестовая модель калькулятора: {string}")
    public void calcModel(String model) {
        System.out.println("Тестовая модель калькулятора:" + model);
    }

    @When("Когда мы складываем числа {int} и {int}")
    public void sum(int firstNumber, int secondNumber) {
        actualSumResult = firstNumber + secondNumber;
    }

    @When("Когда мы добавили {int}")
    public void add(int number) {
        actualSumResult += number;
    }

    @When("Когда мы убавили {int}")
    public void minusNumber(int number) {
        actualSumResult -= number;
    }

    @When("Когда мы вычитаем числа {int} и {int}")
    public void minus(int firstNumber, int secondNumber) {
        actualSumResult = firstNumber - secondNumber;
    }

    @Then("Тогда мы получаем корректный результат {int}")
    public void result(int expectedResult) {
        Assert.assertEquals(actualSumResult, expectedResult, "Сложение произошло не верно");
    }
}
