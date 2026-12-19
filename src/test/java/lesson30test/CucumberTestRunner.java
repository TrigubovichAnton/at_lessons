package lesson30test;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"lesson30test.steps", "lesson30test.hook"},
        plugin = {"pretty"}
        //tags = "@смок or @регресия"
)
public class CucumberTestRunner extends AbstractTestNGCucumberTests {
}

