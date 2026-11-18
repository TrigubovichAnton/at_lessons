package teach.me.skills.lesson18;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


public class Lesson_18 {

    private WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.get("https://saucedemo.com/");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        driver.quit();
    }

    @Test
    public void locatorsTest() {

        WebElement elementById = driver.findElement(By.id("root"));
        WebElement elementByName = driver.findElement(By.name("password"));
        WebElement elementByClassName = driver.findElement(By.className("login_logo"));

        WebElement elementByIdCss = driver.findElement(By.cssSelector("#login-button"));
        WebElement elementByNameCss = driver.findElement(By.cssSelector("[name='password']"));
        WebElement elementByClassNameCss = driver.findElement(By.cssSelector(".login_logo"));
        WebElement elementByTagNameCss = driver.findElement(By.cssSelector("input"));

        WebElement elementByClass1 = driver.findElement(By.cssSelector(".submit-button.btn_action"));
        WebElement elementByClass2 = driver.findElement(By.cssSelector("input.submit-button"));
        WebElement elementByTagNameClass = driver.findElement(By.cssSelector(".login_wrapper-inner .form_group"));
        WebElement elementByAtribute = driver.findElement(By.cssSelector("[data-test='username']"));

        WebElement elementSpace = driver.findElement(By.cssSelector("[class~='submit-button']"));
        WebElement elementDash = driver.findElement(By.cssSelector("[id|='login']"));
        WebElement elementStart = driver.findElement(By.cssSelector("[placeholder^='Pass']"));
        WebElement elementDollar = driver.findElement(By.cssSelector("[id$='button']"));
        WebElement elementStar = driver.findElement(By.cssSelector("[placeholder*='word']"));

        WebElement elementByIdXpath = driver.findElement(By.xpath("//input[@id='login-button']"));
        WebElement elementByNameXpath = driver.findElement(By.xpath("//input[@name='password']"));
        WebElement elementByClassNameXpath = driver.findElement(By.xpath("//div[@class='login_logo']"));
        WebElement elementByTagNameXpath = driver.findElement(By.xpath("//form"));

        WebElement firstOfType     = driver.findElement(By.cssSelector("#login_credentials br:first-of-type"));
        WebElement firstOfTypeX    = driver.findElement(By.xpath("//div[@id='login_credentials']/br[1]"));

        WebElement lastOfType      = driver.findElement(By.cssSelector("#login_credentials br:last-of-type"));
        WebElement lastOfTypeX     = driver.findElement(By.xpath("//div[@id='login_credentials']/br[last()]"));

        WebElement nthOfType       = driver.findElement(By.cssSelector("#login_credentials br:nth-of-type(3)"));
        WebElement nthOfTypeX      = driver.findElement(By.xpath("//div[@id='login_credentials']/br[3]"));

        WebElement nthLastOfType   = driver.findElement(By.cssSelector("#login_credentials br:nth-last-of-type(1)"));
        WebElement nthLastOfTypeX  = driver.findElement(By.xpath("//div[@id='login_credentials']/br[last()]"));

        WebElement firstBrOnPage   = driver.findElement(By.xpath("(//br)[1]"));

        WebElement textExact       = driver.findElement(By.xpath("//*[text()='secret_sauce']"));
        WebElement textContains    = driver.findElement(By.xpath("//*[contains(text(),'secret')]"));
        WebElement textNormalized  = driver.findElement(By.xpath("//*[normalize-space(text())='secret_sauce']"));

        WebElement parent          = driver.findElement(By.xpath("//input[@id='login-button']/.."));              // родитель (form)
        WebElement grandParent     = driver.findElement(By.xpath("//input[@id='login-button']/../.."));           // родитель родителя
        WebElement ancestorDiv     = driver.findElement(By.xpath("//input[@id='login-button']/ancestor::div[1]")); // ближайший div выше


        Assert.assertTrue(elementById.isDisplayed());
        Assert.assertTrue(elementByName.isDisplayed());
        Assert.assertTrue(elementByClassName.isDisplayed());
        Assert.assertTrue(elementByIdCss.isDisplayed());
        Assert.assertTrue(elementByNameCss.isDisplayed());
        Assert.assertTrue(elementByClassNameCss.isDisplayed());
        Assert.assertTrue(elementByTagNameCss.isDisplayed());
        Assert.assertTrue(elementByTagNameClass.isDisplayed());
        Assert.assertTrue(elementSpace.isDisplayed());
        Assert.assertTrue(elementDash.isDisplayed());
        Assert.assertTrue(elementStart.isDisplayed());
        Assert.assertTrue(elementDollar.isDisplayed());
        Assert.assertTrue(elementStar.isDisplayed());
        Assert.assertTrue(elementByIdXpath.isDisplayed());
        Assert.assertTrue(elementByNameXpath.isDisplayed());
        Assert.assertTrue(elementByClassNameXpath.isDisplayed());
        Assert.assertTrue(elementByTagNameXpath.isDisplayed());
        Assert.assertTrue(elementByClass1.isDisplayed());
        Assert.assertTrue(elementByClass2.isDisplayed());
        Assert.assertTrue(elementByAtribute.isDisplayed());
        Assert.assertNotNull(firstOfType);
        Assert.assertNotNull(firstOfTypeX);
        Assert.assertNotNull(lastOfType);
        Assert.assertNotNull(lastOfTypeX);
        Assert.assertNotNull(nthOfType);
        Assert.assertNotNull(nthOfTypeX);
        Assert.assertNotNull(nthLastOfType);
        Assert.assertNotNull(nthLastOfTypeX);
        Assert.assertNotNull(firstBrOnPage);

        Assert.assertTrue(textExact.isDisplayed());
        Assert.assertTrue(textContains.isDisplayed());
        Assert.assertTrue(textNormalized.isDisplayed());

        Assert.assertTrue(parent.isDisplayed());
        Assert.assertTrue(grandParent.isDisplayed());
        Assert.assertTrue(ancestorDiv.isDisplayed());
    }
}
