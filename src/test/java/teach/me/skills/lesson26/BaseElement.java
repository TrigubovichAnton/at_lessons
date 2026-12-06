package teach.me.skills.lesson26;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import teach.me.skills.pages.driver_manager.DriverManager;

import java.time.Duration;


@Log4j2
public class BaseElement {

    private final WebDriver driver;
    protected final By locator;
    protected final String name;

    public BaseElement(By locator, String name) {
        this.locator = locator;
        this.name = name;
        driver = DriverManager.getDriver();
    }

    protected WebDriverWait getWait() {
        return new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    protected WebElement getElement() {
        return getWait().until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public String getText() {
        log.info("Получение текста из элемента: {}", name);
        return getElement().getText();
    }

    public boolean isDisplayed() {
        try {
            boolean displayed = getElement().isDisplayed();
            log.info("Элемент '{}' отображается: {}", name, displayed);
            return displayed;
        } catch (org.openqa.selenium.TimeoutException e) {
            log.warn("Элемент '{}' не появился за отведённое время", name);
            return false;
        }
    }

    public void click() {
        log.info("Клик левой кнопкой мыши на элемент: {}", name);
        getWait().until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    public void inputText(String text) {
        log.info("Ввод текста '{}' в элемент: {}", text, name);
        getElement().sendKeys(text);
    }

    public void clearAndType(String text) {
        log.info("Очистка поля и ввод текста '{}' в элемент: {}", text, name);
        WebElement element = getElement();
        element.clear();
        element.sendKeys(Keys.CONTROL, "a");
        element.sendKeys(Keys.DELETE);
        element.sendKeys(text);
    }

    public void inputSecretText(String secretText) {
        log.info("Ввод текста *** в элемент: {}", name);
        getElement().sendKeys(secretText);
    }
}
