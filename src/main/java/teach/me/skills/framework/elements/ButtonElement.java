package teach.me.skills.framework.elements;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

@Log4j2
public class ButtonElement extends BaseElement{
    public ButtonElement(By locator, String name) {
        super(locator, name);
    }

    public ButtonElement(String partOfLokator, String name) {
        super(By.cssSelector(String.format("name = '%s-button'", partOfLokator)), name);
    }

    public void click(){
        log.info("Клик левой кнопкой мыши на элемент: {}", name);
        getWait().until(ExpectedConditions.elementToBeClickable(locator)).click();
    }
}
