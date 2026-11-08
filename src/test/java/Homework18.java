import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Homework18 {
 ChromeDriver driver = new ChromeDriver();
    @Test(testName = "SearchForText")
    public void test4(){
        driver.get("https://www.saucedemo.com/");
        WebElement text = driver.findElement(By.xpath("//*[text()='secret_sauce']"));
        Assert.assertEquals(text.getText(),"secret_sauce","error");
        WebElement text1 = driver.findElement(By.xpath("//*[contains(text(),'secret_')]"));
        Assert.assertEquals(text1.getText(),"secret_sauce","error");

    }
    @Test(testName = "SearchForPosition")
    public void test5(){
        driver.get("https://www.saucedemo.com/");
        WebElement text = driver.findElement(By.xpath("//br[1]"));
        Assert.assertEquals(text.getText(),"secret_sauce","error");
        driver.findElement(By.xpath("//br[last()]"));
    }
    @Test(testName = "Search")
    public void test6(){
        driver.get("https://www.saucedemo.com/");
        driver.findElement(By.xpath("//*[contains(@class,'login_log')]"));
        driver.findElement(By.xpath("//*[starts-with(@class,'login_l')]"));
        driver.findElement(By.xpath("//*[substring-before(@class,'_logo')]"));
    }
}
