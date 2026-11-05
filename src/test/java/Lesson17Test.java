import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.openqa.selenium.support.ui.Select;
import java.util.List;
import org.openqa.selenium.WebElement;
public class Lesson17Test {
    ChromeDriver driver;
    @BeforeMethod
    public void init(){
        driver = new ChromeDriver();
//    ChromeOptions headlessOptions = new ChromeOptions();
//    headlessOptions.addArguments("--headless=new");
//    driver = new ChromeDriver(headlessOptions);
//    driver.get("https://the-internet.herokuapp.com/");
    }
    @AfterMethod
    public void closeBrowser(){
        driver.quit();
    }

    //    @Test
//    public void keyPressTest(){
//        String rightText = "You entered: BACK_SPACE";
//
//        driver.get("https://the-internet.herokuapp.com/");
//        driver.findElement(By.xpath("//*[text() ='Key Presses']")).click();
//        driver.findElement(By.id("target")).sendKeys("123qwerty" , Keys.BACK_SPACE);
//        String result = driver.findElement(By.id("result")).getText();
//        driver.quit();
//        Assert.assertEquals(result,rightText,"Проверка элемента Key Presses.Последняя введенная клавиша должна быть BACK_SPACE");
//    }
    @Test(testName = "Первый тест")
    public void radioButtonTest(){
        String text = "Color: red, Sport: football";
        driver.get("https://the-internet.herokuapp.com/");
        driver.findElement(By.xpath("//*[text()='Radio Buttons']")).click();
        driver.findElement(By.id("red")).click();
        driver.findElement(By.cssSelector("input[value='football']")).click();
        String result = driver.findElement(By.id("result")).getText();
        Assert.assertEquals(result,text,"Ошибка");
    }
    @Test(testName = "Второй тест")
    public void radioButtonTest2(){
        String text = "Color: blue, Sport: tennis";
        driver.get("https://the-internet.herokuapp.com/");
        driver.findElement(By.xpath("//*[text()='Radio Buttons']")).click();
        driver.findElement(By.id("blue")).click();
        driver.findElement(By.cssSelector("input[value='tennis']")).click();
        String result = driver.findElement(By.id("result")).getText();
        Assert.assertEquals(result,text,"Ошибка");
    }
    @Test
    public void selectTest() {
        driver.get("https://the-internet.herokuapp.com/dropdown");

        WebElement dropdownElement = driver.findElement(By.id("dropdown"));
        Select select = new Select(dropdownElement);


        select.selectByVisibleText("Option 1");
        select.selectByIndex(2);
        select.selectByValue("1");


//        select.deselectByVisibleText("Option 1");
//        select.deselectByIndex(2);
//        select.deselectByValue("1");
//        select.deselectAll();


        boolean isMultiple = select.isMultiple();
        List<WebElement> options = select.getOptions();
        List<WebElement> allSelectedOptions = select.getAllSelectedOptions();

        System.out.println();
    }

}
