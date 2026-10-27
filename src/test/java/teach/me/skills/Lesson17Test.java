package teach.me.skills;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.ie.InternetExplorerOptions;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.safari.SafariOptions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;

public class Lesson17Test {

    ChromeDriver driver = new ChromeDriver();

    @Test
    public void browsersTest() throws MalformedURLException {
        // 1. Chrome
        ChromeOptions chromeOptions = new ChromeOptions();
        WebDriver chromeDriver = new ChromeDriver(chromeOptions);

        // 2. Mozilla Firefox
        FirefoxOptions firefoxOptions = new FirefoxOptions();
        WebDriver firefoxDriver = new FirefoxDriver(firefoxOptions);

        // 3. Microsoft Edge
        EdgeOptions edgeOptions = new EdgeOptions();
        WebDriver edgeDriver = new EdgeDriver(edgeOptions);

        // 4. Safari (только для macOS)
        SafariOptions safariOptions = new SafariOptions();
        WebDriver safariDriver = new SafariDriver(safariOptions);

        // 5. Internet Explorer (только для Windows)
        InternetExplorerOptions ieOptions = new InternetExplorerOptions();
        WebDriver ieDriver = new InternetExplorerDriver(ieOptions);

        // 6. Opera
        ChromeOptions operaOptions = new ChromeOptions();
        operaOptions.setBinary("C:\\Users\\ИмяПользователя\\AppData\\Local\\Programs\\Opera\\opera.exe");
        WebDriver operaDriver = new ChromeDriver(operaOptions);

        // 7. Remote WebDriver (для Selenium Grid / Docker / Облака)
        ChromeOptions remoteOptions = new ChromeOptions();
        WebDriver remoteDriver = new RemoteWebDriver(new URL("http://localhost:4444/"), remoteOptions);

        // 8. Headless Chrome (без графического окна, для CI/CD)
        ChromeOptions headlessOptions = new ChromeOptions();
        headlessOptions.addArguments("--headless=new");
        WebDriver headlessDriver = new ChromeDriver(headlessOptions);
    }

    @Test
    public void navigateTest() {
        driver.get("https://the-internet.herokuapp.com/");
        String window1 = driver.getWindowHandle();
        System.out.println("Окно 1: " + driver.getTitle());

        driver.switchTo().newWindow(WindowType.TAB);
        driver.get("https://the-internet.herokuapp.com/");
        String window2 = driver.getWindowHandle();
        System.out.println("Окно 2: " + driver.getTitle());

        driver.switchTo().window(window1);

        // Get Browser Information
        String pageTitle = driver.getTitle();
        String currentUrl = driver.getCurrentUrl();
        String pageSource = driver.getPageSource(); // Get the full HTML source

        // Navigation History
        driver.navigate().back();
        driver.navigate().forward();
        driver.navigate().refresh();

        // Window Management
        driver.manage().window().maximize();
        driver.manage().window().minimize(); // May not work on all OS/browser combos
        driver.manage().window().fullscreen();
        // driver.manage().window().setSize(new Dimension(width, height));
        // driver.manage().window().setPosition(new Point(x, y));

        // Close and Quit
        driver.close(); // Closes the current browser window/tab
        driver.quit(); // Closes all browser windows opened by the WebDriver session and ends the session
    }

    @Test
    public void findByTest() {
        WebElement elementById = driver.findElement(By.id("elementId"));
        WebElement elementByName = driver.findElement(By.name("elementName"));
        WebElement elementByClassName = driver.findElement(By.className("className"));
        WebElement elementByTagName = driver.findElement(By.tagName("tagName")); // e.g., "input", "a", "div"
        WebElement elementByLinkText = driver.findElement(By.linkText("Exact Link Text"));
        WebElement elementByPartialLinkText = driver.findElement(By.partialLinkText("Partial Link Text"));
        WebElement elementByCss = driver.findElement(By.cssSelector("cssSelector")); // e.g., "#id", ".class", "tag[attribute='value']"
        WebElement elementByXpath = driver.findElement(By.xpath("//xpathExpression")); // e.g., "//tag[@attribute='value']"

        // Find multiple elements (returns an empty list if none found)
        List<WebElement> elements = driver.findElements(By.className("multipleElements"));

        // Find an element within the context of another element
        WebElement parentElement = driver.findElement(By.id("parentElementId"));
        WebElement childElement = parentElement.findElement(By.className("childElementClass"));
    }

    @Test
    public void webElementTest() {
        WebElement element = driver.findElement(By.id("someId"));
        WebElement inputField = driver.findElement(By.name("username"));
        WebElement checkBox = driver.findElement(By.xpath("//input[@type='checkbox']"));
        WebElement submitButton = driver.findElement(By.tagName("button"));

        // Clicking
        element.click();

        // Typing Text
        inputField.sendKeys("Text to type");
        inputField.sendKeys(Keys.ENTER); // Simulate pressing Enter key

        // Clearing Text
        inputField.clear();

        // Getting Text and Attributes
        String visibleText = element.getText();
        String attributeValue = element.getAttribute("value"); // e.g., value of an input field
        String cssValue = element.getCssValue("font-size"); // Get CSS property value

        // Checking Element State
        boolean isDisplayed = element.isDisplayed(); // Is the element visible?
        boolean isEnabled = element.isEnabled(); // Is the element enabled for interaction?
        boolean isSelected = checkBox.isSelected(); // Is the checkbox/radio button selected?

        // Submitting a Form
        // Can be called on any element within the form, or the form element itself
        inputField.submit();
        submitButton.click(); // Often preferred
    }

    @Test
    public void selectTest() {
        driver.get("https://the-internet.herokuapp.com/dropdown");

        WebElement dropdownElement = driver.findElement(By.id("dropdown"));
        Select select = new Select(dropdownElement);//new Select(driver.findElement(By.id("dropdown")))
        select.selectByVisibleText("Option 1");
        select.selectByIndex(2);
        select.selectByValue("1");

        select.deselectByVisibleText("Option 1");
        select.deselectByIndex(2);
        select.deselectByValue("1");
        select.deselectAll();

        boolean isMultiple = select.isMultiple();
        List<WebElement> options = select.getOptions();
        List<WebElement> allSelectedOptions = select.getAllSelectedOptions();
    }

    @Test
    public void actionTest() {
        Actions actions = new Actions(driver);

        WebElement dropdownElement = driver.findElement(By.id("dropdown"));
        actions.click(dropdownElement).perform();

        actions.moveToElement(dropdownElement).perform();

        actions.doubleClick(dropdownElement).perform();

        actions.contextClick(dropdownElement).perform();

        // ----

        WebElement element1 = null, element2 = null;

        actions.dragAndDrop(element1,element2).perform();

        actions.clickAndHold(element1)
                .moveToElement(element2)
                .release()
                .build().perform();

        element1.sendKeys("123");
        actions.sendKeys(element1,"HelloWorld").perform();

        actions.keyDown(Keys.SHIFT)
                .sendKeys(element1,"hello world")
                .keyUp(Keys.SHIFT)
                .perform();

        actions.keyDown(Keys.CONTROL)
                .sendKeys("a")
                .keyUp(Keys.CONTROL)
                .perform();

        actions.scrollToElement(element1);
    }
}
