package org.example.bug.bug.framework.owner;

import org.aeonbits.owner.Config;

@Config.LoadPolicy(Config.LoadType.MERGE)
@Config.Sources({"system:properties",
        "classpath:owner/framework.properties"})
public interface FrameworkConfig extends Config {
    @Key("swag.labs.base.url")
    String getSwagLabsBaseURL();
}
