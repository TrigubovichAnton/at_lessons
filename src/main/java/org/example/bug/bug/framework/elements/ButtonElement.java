package org.example.bug.bug.framework.elements;

import org.openqa.selenium.By;

public class ButtonElement extends BaseElement {
    public ButtonElement(By locator, String name) {
        super(locator, name);
    }

    public ButtonElement(String partOfLocator, String name) {
        super(By.cssSelector(String.format("[name='%s-button']", partOfLocator)), name);
    }
}
