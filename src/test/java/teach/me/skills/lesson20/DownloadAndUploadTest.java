package teach.me.skills.lesson20;

import org.testng.annotations.Test;
import teach.me.skills.BaseTest;

import java.io.File;

public class DownloadAndUploadTest extends BaseTest {

    @Test
    public void uploadTest() {
        openPage("https://the-internet.herokuapp.com/upload");
        File uploadFile = new File("src/main/resources/text.txt");
//        driver.findElement(By.id("file-upload")).sendKeys(uploadFile.getAbsolutePath());
        System.out.println();
    }

    @Test(invocationCount = 10, threadPoolSize = 3)
    public void downloadTest() {
        openPage("https://the-internet.herokuapp.com/download");
//        driver.findElement(By.xpath("//*[text() = '01_teste-upload.png']")).click();
//        System.out.println();
    }
}
