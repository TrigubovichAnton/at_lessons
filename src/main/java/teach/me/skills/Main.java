package teach.me.skills;

import org.openqa.selenium.chrome.ChromeDriver;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
//        System.setProperty("webdriver.chrome.driver", "src/test/resources/chromedriver");

        ChromeDriver driver = new ChromeDriver();
        driver.get("https://teachmeskills.by/kursy/qa-avtomatizirovannoe-testirovanie-online");
        driver.quit();
    }
}