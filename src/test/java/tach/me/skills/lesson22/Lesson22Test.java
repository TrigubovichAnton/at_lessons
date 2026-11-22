package tach.me.skills.lesson22;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import tach.me.skills.homework19.BaseTest.BaseTest;

public class Lesson22Test extends BaseTest {
    @Test
    public void mavenTest(){
        //установить VM-Option
        System.out.println(System.getProperty("browserName"));
    }

    @Test
    public void softAssertTest(){
        openPage(THE_INTERNET_PAGE_URL);
        SoftAssert softAssert = new SoftAssert();
        //Комментарий
    }
}
