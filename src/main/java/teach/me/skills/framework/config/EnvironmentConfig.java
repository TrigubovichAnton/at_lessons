package teach.me.skills.framework.config;

import lombok.Getter;
import org.aeonbits.owner.ConfigFactory;
import teach.me.skills.framework.owner.FrameworkConfig;

public class EnvironmentConfig {
    public static final FrameworkConfig frameworkConfig = ConfigFactory.create(FrameworkConfig.class);
}
