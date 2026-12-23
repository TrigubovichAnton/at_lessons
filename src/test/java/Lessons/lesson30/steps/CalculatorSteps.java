package Lessons.lesson30.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class CalculatorSteps {
    private int actualSumResult;

    @Given("Тестовая модель калькулятора")
    public void test(){
        System.out.println("Номер 1");
    }
    @When("Когда мы слаживаем два числа {int}+{int}")
    public void sum(int firstNumber, int secondNumber){
        actualSumResult = firstNumber + secondNumber;
    }
    @Then("Мы получаем число {int}")
    public void result(int expectedResult){
        Assert.assertEquals(actualSumResult, expectedResult, "Не совпадает");
    }
}
