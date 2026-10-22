package org.example;

import org.openqa.selenium.chrome.ChromeDriver;

public class Example {
    public static void main(String[] args) {
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://www.onliner.by/");
        driver.quit();
    }
}
