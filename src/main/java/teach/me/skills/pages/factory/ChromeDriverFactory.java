//package teach.me.skills.pages.factory;
//
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeOptions;
//
//import java.util.HashMap;
//import java.util.Map;
//
//import static teach.me.skills.driver_manger.DriverManager.getPathToDownloadsFolder;
//
//public class ChromeDriverFactory extends BaseDriverFactory {
//    @Override
//    public WebDriver createDriver() {
//        ChromeOptions chromeOptions = new ChromeOptions();
//        Map<String, Object> expOptions = new HashMap<>();
//        expOptions.put("download.default_directory", getPathToDownloadsFolder());
//        expOptions.put("download.prompt_for_download", false);
//        expOptions.put("download.directory_upgrade", true);
//        expOptions.put("plugins.always_open_pdf_externally", true);
//        expOptions.put("profile.password_manager_leak_detection", false);
//        chromeOptions.setExperimentalOption("prefs", expOptions);
//
//        return new ChromeDriver(chromeOptions);
//    }
//}
