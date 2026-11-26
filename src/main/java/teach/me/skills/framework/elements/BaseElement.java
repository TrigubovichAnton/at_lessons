package teach.me.skills.framework.elements;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static teach.me.skills.framework.driver_manger.DriverManager.getDriver;

@Log4j2
public class BaseElement {

    protected final WebDriver driver;
    protected final By locator;
    protected final String name;

    public BaseElement(By locator, String name) {
        this.locator = locator;
        this.name = name;
        driver = getDriver();
    }

    protected WebDriverWait getWait() {
        return new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    public String getText() {
        log.info("Получение текста из элемента: {}", name);
        return getWait().until(ExpectedConditions.visibilityOfElementLocated(locator)).getText();
    }

    public void click() {
        log.info("Клик левой кнопкой мыши на элемент: {}", name);
        getWait().until(ExpectedConditions.elementToBeClickable(locator)).click();
    }
}
