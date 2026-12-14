package framework.config;

import framework.owner.FrameworkConfig;
import org.aeonbits.owner.ConfigFactory;

public class EnvironmentConfig {
    public static final FrameworkConfig frameworkConfig = ConfigFactory.create(FrameworkConfig.class);
}
