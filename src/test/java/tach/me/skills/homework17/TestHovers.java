package tach.me.skills.homework17;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;

public class TestHovers extends StartStopWebdriver{
    @BeforeMethod
    public void runWebdriver(){
        super.runWebdriver("//a[@href='/tables']");
    }

    @AfterTest
    public void stopWebdriver(){
        driver.quit();
    }
}
