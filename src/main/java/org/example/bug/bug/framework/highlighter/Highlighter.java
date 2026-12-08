package org.example.bug.bug.framework.highlighter;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.*;
import org.openqa.selenium.support.events.WebDriverListener;

import java.lang.reflect.Method;

@Log4j2
public class Highlighter implements WebDriverListener {

    private static final int SLEEP_TIME = 50;
    private static final int ELEMENT_MAGNIFICATION_SIZE = 8;

    @Override
    public void beforeClick(WebElement element) {
        highlight(element, "orange");
    }

    @Override
    public void beforeAnyWebElementCall(WebElement element, Method method, Object[] args) {
        highlight(element, "orange");
    }

    @Override
    public void beforeFindElement(WebElement element, By by) {
        highlight(element, "red");
    }

    @Override
    public void afterFindElement(WebDriver driver, By by, WebElement element) {
        highlight(driver, element, "green");
    }

    @Override
    public void beforeGetText(WebElement element) {
        highlight(element, "blue");
    }

    public static <T extends WebElement> T highlight(T element) {
        return highlight(element, "brown");
    }

    public static <T extends WebElement> T highlight(T element, final String color) {
        if (element instanceof WrapsDriver) {
            WebDriver driver = ((WrapsDriver) element).getWrappedDriver();
            return highlight(driver, element, color);
        }
        return element;
    }

    public static <T extends WebElement> T highlight(WebDriver driver, T element, final String color) {
        if (driver != null && element != null && element.getAttribute("__seleniumHighlighting") == null) {
            for (int i = 1; i < ELEMENT_MAGNIFICATION_SIZE; i++) {
                transform(driver, element, color, i);
                sleep(SLEEP_TIME);
            }
            for (int i = ELEMENT_MAGNIFICATION_SIZE; i >= 0; i--) {
                transform(driver, element, color, i);
                sleep(SLEEP_TIME);
            }
        }
        return element;
    }

    private static void transform(WebDriver driver, WebElement element, String color, int i) {
        if (driver instanceof JavascriptExecutor) {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript(
                    "arguments[0].scrollIntoView({behavior: 'auto', block: 'center', inline: 'nearest'});",
                    element);
            js.executeScript(
                    "arguments[0].setAttribute('__seleniumHighlighting', 'done'); " +
                            "arguments[0].setAttribute(arguments[1], arguments[2]);",
                    element,
                    "style",
                    "border: " + i + "px solid " + color + "; border-style: dotted; " +
                            "transform: scale(1, 1." + i + ");");
        }
    }

    private static void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @Override
    public void beforeAnyCall(Object target, Method method, Object[] args) {
        WebDriverListener.super.beforeAnyCall(target, method, args);
    }
}
