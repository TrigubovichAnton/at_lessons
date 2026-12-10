package teach.me.skills.framework.elements;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;


@Log4j2
public class DropDownElement extends BaseElement{

    public DropDownElement(By locator, String name) {
        super(locator, name);
    }

    public void selectByText(String text){
        log.info("Выбор варианта '{}' в выпадающем списке {}", text, name);
        Select select = new Select(getWait().until(ExpectedConditions.visibilityOfElementLocated(locator)));
        select.selectByVisibleText(text);
    }

    public void selectByIndex(int index){
        log.info("Выбор варианта c индексом '{}' в выпадающем списке {}", index, name);
        Select select = new Select(getWait().until(ExpectedConditions.visibilityOfElementLocated(locator)));
        select.selectByIndex(index);
    }

    public String getFirstSelectedOption(){
        log.info("Первый вариант в выпадающем списке {}", name);
        Select select = new Select(getWait().until(ExpectedConditions.visibilityOfElementLocated(locator)));
        return select.getFirstSelectedOption().getText();
    }
}
