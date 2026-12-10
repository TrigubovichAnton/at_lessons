package teach.me.skills.framework.elements;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

@Log4j2
public class InputElement extends BaseElement{

    public InputElement(By locator, String name) {
        super(locator, name);
    }

    public void inputText(String text){
        log.info("Ввод текста - '{}' в элемент: {}", text, name);
        WebElement element = getWait().until(ExpectedConditions.visibilityOfElementLocated(locator));
        element.sendKeys(text);
    }

    public void clearAndType(String text){
        log.info("Очистка поля и ввод текста - '{}' в элемент: {}", text, name);
        WebElement element = getWait().until(ExpectedConditions.visibilityOfElementLocated(locator));
        element.clear();
        element.sendKeys(Keys.COMMAND, "a");
        element.sendKeys(Keys.DELETE);
        element.sendKeys(text);
    }

    public void inputSecretText(String text){
        log.info("Ввод текста *** в элемент: {}", name);
        WebElement element = getWait().until(ExpectedConditions.visibilityOfElementLocated(locator));
        element.sendKeys(text);
    }
}
