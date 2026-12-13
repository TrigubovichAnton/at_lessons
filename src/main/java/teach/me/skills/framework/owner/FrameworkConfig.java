package teach.me.skills.framework.owner;

import org.aeonbits.owner.Config;

@Config.LoadPolicy(Config.LoadType.MERGE)
@Config.Sources({"system:properties",
        "classpath:owner/framework.properties"})
public interface FrameworkConfig extends Config {
    @Key("swag.labs.base.url")
    String swagLabsBaseUrl();

    @Key("internet.base.url")
    String internetBaseUrl();

    @Key("browser.name")
    String browserName();

    @Key("browser.timeout.page")
    String browserTimeoutPage();

    @Key("browser.timeout.min")
    String browserTimeoutMin();

    @Key("browser.timeout.medium")
    String browserTimeoutMedium();

    @Key("browser.timeout.max")
    String browserTimeoutMax();

    @Key("browser.download.folder.path")
    String browserDownloadFolderPath();

    @Key("browser.window.size.width")
    String browserWindowSizeWidth();

    @Key("browser.window.size.height")
    String browserWindowSizeHeight();

    @Key("browser.remote.url")
    String browserRemoteUrl();

    @Key("browser.remote")
    boolean isBrowserRemote();

}
