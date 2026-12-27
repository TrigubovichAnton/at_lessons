package teach.me.skills.framework.factory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import teach.me.skills.framework.config.EnvironmentConfig;

import java.net.MalformedURLException;
import java.net.URL;

import static teach.me.skills.framework.driver_manager.DriverManager.getPathToDownloadsFolder;

public class FirefoxDriverFactory extends BaseDriverFactory {
    @Override
    public WebDriver createDriver() {
        FirefoxOptions firefoxOptions = new FirefoxOptions();
        firefoxOptions.addPreference("browser.download.folderList", 2);
        // Передаем абсолютный путь к папке скачивания
        firefoxOptions.addPreference("browser.download.dir", getPathToDownloadsFolder());
        // Скрываем окно со списком загрузок при старте скачивания
        firefoxOptions.addPreference("browser.download.manager.showWhenStarting", false);
        firefoxOptions.addPreference("browser.download.ui.showAlertOnComplete", false);
//        firefoxOptions.addArguments("--headless=new");

//        if (EnvironmentConfig.frameworkConfig.isBrowserRemote()) {
//            try {
//                return new RemoteWebDriver(new URL(EnvironmentConfig.frameworkConfig.browserRemoteUrl()), firefoxOptions);
//            } catch (MalformedURLException e) {
//                throw new RuntimeException("Неверный URL для Selenium Grid: " + EnvironmentConfig.frameworkConfig.isBrowserRemote(), e);
//            }
//        }
        return new FirefoxDriver(firefoxOptions);

    }
}
