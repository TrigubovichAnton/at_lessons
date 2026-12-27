package teach.me.skills.framework.elements;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

@Log4j2
public class ButtonElement extends BaseElement {
    public ButtonElement(By locator, String name) {
        super(locator, name);
    }

    public ButtonElement(String partOfLocator, String name) {
        super(By.cssSelector(String.format("[name='%s-button']", partOfLocator)), name);
    }

    public void clickButton(String name){
       log.info("Нажать на кнопку {}", name);
        WebElement button = getWait().until(ExpectedConditions.elementToBeClickable(locator));
        button.click();
    }
}