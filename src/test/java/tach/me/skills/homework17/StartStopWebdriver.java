package tach.me.skills.homework17;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class StartStopWebdriver {

    protected FirefoxDriver driver;
    public String actualResilt;

    public void runWebdriver(String xpath){
        driver = new FirefoxDriver();
        driver.get("http://the-internet.herokuapp.com/");
        driver.manage().window().maximize();
        WebElement link = driver.findElement(By.xpath(xpath));
        link.click();
    }

    public void stopWebdriver(){
        driver.quit();
    }

}
