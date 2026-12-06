package teach.me.skills.lesson26;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import teach.me.skills.lesson26.BaseElement;

@Log4j2
public class DropdownElement extends BaseElement {

    public DropdownElement(By locator, String name) {
        super(locator, name);
    }

    public void selectByText(String text) {
        log.info("Выбор варианта '{}' в выпадающем списке: {}", text, name);
        Select select = new Select(getWait().until(ExpectedConditions.visibilityOfElementLocated(locator)));
        select.selectByVisibleText(text);
    }

    public void selectByIndex(int index) {
        log.info("Выбор варианта по индексу {} выпадающем списке: {}", index, name);
        Select select = new Select(getWait().until(ExpectedConditions.visibilityOfElementLocated(locator)));
        select.selectByIndex(index);
    }

    public String getFirstSelectedOption() {
        log.info("Получение текста первой выбранной опции выпадающего списка: {}", name);
        Select select = new Select(getWait().until(ExpectedConditions.visibilityOfElementLocated(locator)));
        return select.getFirstSelectedOption().getText();
    }
}
