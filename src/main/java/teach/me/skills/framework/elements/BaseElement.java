package teach.me.skills.framework.elements;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import static teach.me.skills.framework.driver_manager.DriverManager.getDriver;

import java.time.Duration;

@Log4j2
public class BaseElement {

    protected final WebDriver driver;
    protected final By locator;
    protected final String name;

    protected WebDriverWait getWait(){
        return new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    public BaseElement(By locator, String name) {
        driver = getDriver();
        this.locator = locator;
        this.name = name;
    }

    public String getText(){
        log.info("Получение текста из элемента: {}", name);
        return getWait().until(ExpectedConditions.visibilityOfElementLocated(locator)).getText();
    }



}
