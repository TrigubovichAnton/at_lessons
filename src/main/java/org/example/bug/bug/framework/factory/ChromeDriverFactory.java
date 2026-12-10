package org.example.bug.bug.framework.factory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

import static org.example.bug.bug.framework.driver_manager.DriverManager.getPathToDownloadsFolder;

public class ChromeDriverFactory extends BaseDriverFactory {
    @Override
    public WebDriver createDriver() {
        ChromeOptions chromeOptions = new ChromeOptions();
        Map<String, Object> expOptions = new HashMap<>();
        expOptions.put("download.default_directory", getPathToDownloadsFolder());
        expOptions.put("download.prompt_for_download", false);
        expOptions.put("download.directory_upgrade", true);
        expOptions.put("plugins.always_open_pdf_externally", true);
        expOptions.put("profile.password_manager_leak_detection", false);
        chromeOptions.setExperimentalOption("prefs", expOptions);
        String remoteUrl = System.getProperty("remoteUrl");
        if (remoteUrl != null && !remoteUrl.isEmpty()) {
            try {
                return new RemoteWebDriver(new URL(remoteUrl), chromeOptions);
            } catch (MalformedURLException e) {
                throw new RuntimeException("Неверный URL для Selenium Grid: " + remoteUrl, e);
            }
        }
        return new ChromeDriver(chromeOptions);
    }
}