package Lessons.lesson30;

import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"src/test/java/Lessons/lesson30/steps", "src/test/java/Lessons/lesson30/steps/hooks"},
        plugin = {"pretty"}
)
public class TestRunner {

}
