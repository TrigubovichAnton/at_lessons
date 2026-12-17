package teach.me.skills.ui.tests.lesson30;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"teach/me/skills/ui/tests/lesson30/steps", "teach/me/skills/ui/tests/lesson30/hooks"},
        plugin = {"pretty",},
        tags = "@смок and not @регрессия"
)
public class CucumberTestRunner extends AbstractTestNGCucumberTests {
}