package teach.me.skills.pages.homework19;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import teach.me.skills.pages.BasePage;

public class CheckoutPage extends BasePage {

    private By firstName = By.id("first-name");
    private By lastName = By.id("last-name");
    private By postalCode = By.id("postal-code");
    private By continueButton = By.id("continue");
    private By finishButton = By.id("finish");
    private By completeHeader = By.className("complete-header");

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public void fillInformation(String name, String surname, String zip) {
        sendKeys(firstName, name);
        sendKeys(lastName, surname);
        sendKeys(postalCode, zip);
    }

    public void clickContinue() {
        click(continueButton);
    }

    public void clickFinish() {
        click(finishButton);
    }

    public boolean isOrderComplete() {
        return isDisplayed(completeHeader);
    }

}
