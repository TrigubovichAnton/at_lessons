package teach.me.skills.framework.factory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.HashMap;
import java.util.Map;

public class ChromeDriverFactory extends BaseDriverFactory {

    @Override
    public WebDriver createDriver() {
        ChromeOptions chromeOptions = new ChromeOptions();
        Map<String, Object> expOptions = new HashMap<>();
        expOptions.put("profile.password_manager_leak_detection", false);
        chromeOptions.setExperimentalOption("prefs", expOptions);

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*"); // Защита от ошибок WebSocket
        options.addArguments("--start-maximized");
        return new ChromeDriver(options);
    }
}
