package tach.me.skills.homework17;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class StartStopWebdriver {

    protected ChromeDriver driver;

    public void runWebdriver(String xpath){
        driver = new ChromeDriver();
        driver.get("http://the-internet.herokuapp.com/");
        driver.manage().window().fullscreen();
        WebElement link = driver.findElement(By.xpath(xpath));
        link.click();
    }

    public void stopWebdriver(){
        driver.quit();
    }

}
