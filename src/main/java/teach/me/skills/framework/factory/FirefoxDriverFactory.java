package teach.me.skills.framework.factory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.MalformedURLException;
import java.net.URL;

import static teach.me.skills.framework.driver_manager.DriverManager.getPathToDownloadsFolder;

public class FirefoxDriverFactory extends BaseDriverFactory {
    @Override
    public WebDriver createDriver() {
        FirefoxOptions options = new FirefoxOptions();
        options.addPreference("browser.download.folderList", 2);
        // Передаем абсолютный путь к папке скачивания
        options.addPreference("browser.download.dir", getPathToDownloadsFolder());
        // Скрываем окно со списком загрузок при старте скачивания
        options.addPreference("browser.download.manager.showWhenStarting", false);
        options.addPreference("browser.download.ui.showAlertOnComplete", false);
        options.addArguments("--headless");

        String remoteUrl = System.getProperty("remoteUrl");
        if (remoteUrl != null && !remoteUrl.isEmpty()) {
            try {
                return new RemoteWebDriver(new URL(remoteUrl), options);
            } catch (MalformedURLException e) {
                throw new RuntimeException("Неверный URL для Selenium Grid: " + remoteUrl, e);
            }
        }
        return new FirefoxDriver(options);

    }
}
