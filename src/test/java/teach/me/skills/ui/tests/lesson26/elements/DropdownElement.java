package teach.me.skills.ui.tests.lesson26.elements;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

@Log4j2
public class DropdownElement extends BaseElement{

    public DropdownElement(By locator, String name){
        super(locator, name);
    }

    public void selectByText(String text){
       log.info("Выбор варианта: в выпадающем списке {}", name);
        WebElement element = getWait().until(ExpectedConditions.visibilityOfElementLocated(locator));
        Select select = new Select(element);
        log.info("Выбираем элемент");
        select.selectByValue(element.getText());

    }
}
