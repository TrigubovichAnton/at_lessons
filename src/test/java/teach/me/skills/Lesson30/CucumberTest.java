package teach.me.skills.Lesson30;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"teach.me.skills.Lesson30.steps", "teach.me.skills.Lesson30.hooks"},
        plugin = {"pretty"}
)
public class CucumberTest extends AbstractTestNGCucumberTests {
}
