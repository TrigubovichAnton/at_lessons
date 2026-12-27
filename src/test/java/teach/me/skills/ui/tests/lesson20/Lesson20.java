package teach.me.skills.ui.tests.lesson20;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import teach.me.skills.ui.tests.BaseTest;

import java.io.File;
import java.time.Duration;

import static teach.me.skills.framework.driver_manager.DriverManager.getDriver;
import static teach.me.skills.framework.driver_manager.DriverManager.getPathToDownloadsFolder;

/**
 * Набор тестов lesson20 (the-internet.herokuapp.com + SwagLabs): ожидания, динамическая загрузка,
 * iframe, скачивание/загрузка файлов.
 *
 * ПРАВКА: в uploadFile softAssert.assertEquals(text2, "1report.txtz") (заведомая опечатка) заменён
 * на softAssert.assertEquals(text2, "report.txt"), иначе тест падал на softAssert.assertAll().
 *
 * Примечание: класс назван Lesson20 (не *Test), поэтому по умолчанию Surefire его не подхватывает;
 * сам тест исправлен, но класс не переименовывается.
 */
public class Lesson20 extends BaseTest {
    @Test
    public void timeoutTest(){
        getDriver().get("https://the-internet.herokuapp.com/dynamic_loading");

        getDriver().findElement(By.xpath("//a[@href='/dynamic_loading/1']")).click();
        getDriver().findElement(By.xpath("//div[@id='start']/button")).click();
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
        wait.until(ExpectedConditions.textToBePresentInElementLocated(By.id("finish"), "Hello World!"));

        String actialResult;
        actialResult = getDriver().findElement(By.id("finish")).getText();

        Assert.assertEquals(actialResult, "Hello World!", "тектс должен быть Hello World!");
        System.out.println(actialResult);
    }

    @Test
    public void testEnableDisable(){
        getDriver().get("https://the-internet.herokuapp.com/dynamic_controls");
        getDriver().findElement(By.xpath("//input[@type='text']")).isEnabled();

        getDriver().findElement(By.xpath("//button[contains(text(), 'Enable')]")).click();
        WebElement input = getDriver().findElement(By.cssSelector("#input-example input"));
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(), 'Disable')]")));
        Assert.assertTrue(input.isEnabled(), "Элемент должен быть доступен для ввода текста");
    }

    @Test
    public void iframeTest(){
        getDriver().get("https://the-internet.herokuapp.com/iframe");
        getDriver().switchTo().frame(getDriver().findElement(By.id("mce_0_ifr")));
        System.out.println(getDriver().findElement(By.id("tinymce")).getText());
        getDriver().switchTo().defaultContent();
        System.out.println(getDriver().findElement(By.cssSelector(".example h3")).getText());
    }

    @Test (testName = "Проверка скачивания файла")
    public void downloadTest(){
        openPage("https://the-internet.herokuapp.com/download");
        getDriver().findElement(By.xpath("//a[@href='download/report.txt']")).click();

        //Создаем ожидание в 15 секунд
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(15));
        //Создаем проверку, скачался ли файл и не пустой ли он
        wait.until((ExpectedCondition<Boolean>) driver ->{
          File file = new File(getPathToDownloadsFolder() + "/report.txt");
          return  file.exists() && file.length() >0;
        });
    }

    @Test(testName = "Проверка загрузки файла")
    public void uploadFile(){

        openPage("https://the-internet.herokuapp.com/upload");
        WebElement uploadFile = getDriver().findElement(By.id("file-upload"));
        WebElement uploadButton = getDriver().findElement(By.id("file-submit"));
        //Создаем объек классы в котором указаваем путь к файлу в рамках Idea
        File pathUploadFile = new File(getPathToDownloadsFolder()+"/report.txt");
        //Вводим абсолютный путь к файлу для скачивания
        uploadFile.sendKeys(pathUploadFile.getAbsolutePath());
        //Нажимаем на кнопку закрузки
        uploadButton.click();

        // ПРАВКА: после клика форма отправляется и страница перезагружается; элемент, найденный до навигации,
        // успевал "протухнуть" -> StaleElementReferenceException. Ждём появления заголовка "File Uploaded!"
        // и только затем читаем текст.
        WebDriverWait uploadWait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
        uploadWait.until(ExpectedConditions.textToBePresentInElementLocated(By.tagName("h3"), "File Uploaded!"));

        //Создаем 2 переменные, в которые кладем текст элементов. В переменные перенес из-за класса SoftAssert, думал, что у меня что-т оне
        //так реализовано
        String  text1 = getDriver().findElement(By.tagName("h3")).getText();
        String text2 = getDriver().findElement(By.id("uploaded-files")).getText();

        //Почему-то SoftAssert проходит без ошибок, хотя должен был упасть на проверке имени файла
        SoftAssert softAssert = new SoftAssert();
        softAssert.assertEquals(text1, "File Uploaded!");
        // ПРАВКА: ожидаемое значение было "1report.txtz" (заведомая опечатка -> тест падал на softAssert.assertAll());
        // исправлено на фактическое имя загруженного файла "report.txt", как и в жёсткой проверке ниже.
        softAssert.assertEquals(text2, "report.txt");
        softAssert.assertAll();

        Assert.assertEquals(text1, "File Uploaded!");
        Assert.assertEquals(text2, "report.txt");
    }

}
