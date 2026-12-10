package teach.me.skills.framework.owner;

import org.aeonbits.owner.Config;

@Config.LoadPolicy(Config.LoadType.MERGE)
@Config.Sources({"system:properties",
        "system:env",
        "classpath:owner/framework.properties"})
public interface FrameworkConfig extends Config {

    @Key("swag.labs.base.url")
    String swagLabsBaseUrl();

    @Key("internet.base.url")
    String internetBaseUrl();

    @Key("browser.name")
    String browserName();

    @Key("browser.remote.url")
    String browserRemoteUrl();

    @Key("browser.remote")
    boolean isBrowserRemote();
}
