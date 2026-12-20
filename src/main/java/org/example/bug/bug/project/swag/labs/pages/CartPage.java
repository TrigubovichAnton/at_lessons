package org.example.bug.bug.project.swag.labs.pages;

import org.example.bug.bug.framework.elements.ButtonElement;
import org.example.bug.bug.framework.elements.InputElement;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CartPage extends BasePage {
    private By PAGE_TITLE = By.className("title");
    private By BUTTON_CHECKOUT = By.id("checkout");
    private By BUTTON_CONTINUE = By.id("continue");
    private By BUTTON_FINISH = By.id("finish");
    private By FIRST_NAME = By.id("first-name");
    private By LAST_NAME = By.id("last-name");
    private By POSTAL_CODE = By.id("postal-code");
    private By COMPLETE_HEADER = By.className("complete-header");

    ButtonElement buttonCheckOut = new ButtonElement(BUTTON_CHECKOUT, "Кнопка проверить");
    ButtonElement buttonContinue = new ButtonElement(BUTTON_CONTINUE, "Кнопка проверить");
    ButtonElement buttonFinish = new ButtonElement(BUTTON_FINISH, "Кнопка финиш");
    InputElement firsName = new InputElement(FIRST_NAME, "Имя");
    InputElement lastName = new InputElement(LAST_NAME, "Фамилия");
    InputElement postalCode = new InputElement(POSTAL_CODE, "Почтовый индекс");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public void waitPageOPen() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(BUTTON_CHECKOUT));
    }

    public String getPageTitleText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(PAGE_TITLE)).getText();
    }

    public void clickCheckout() {
        buttonCheckOut.click();
    }

    public void sendFirstName() {
        firsName.inputText("Иван");
    }

    public void sendSecondtName() {
        lastName.inputText("Иванов");
    }

    public void sendPostCode() {
        postalCode.inputText("7788");
    }

    public void clickContinueButton() {
        buttonContinue.click();
    }

    public void clickFinishButton() {
        buttonFinish.click();
    }

    public String getCompleteHeader() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(COMPLETE_HEADER)).getText();
    }
}
