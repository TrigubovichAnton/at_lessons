package lesson.Test28;

import framework.config.EnvironmentConfig;
import framework.owner.FrameworkConfig;
import org.aeonbits.owner.ConfigFactory;
import org.testng.annotations.Test;


import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;


public class PropertiesTest {

    @Test
    public void propertiesTest() {
        Properties properties = new Properties();

        try (InputStream input = PropertiesTest.class.getClassLoader().getResourceAsStream("owner/framework.properties")) {
            properties.load(input);
            System.out.println(properties.getProperty("swag.labs.base.url"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Test
    public void ownerConfig() {
        FrameworkConfig frameworkConfig = ConfigFactory.create(FrameworkConfig.class);
        System.out.println(frameworkConfig.swagLabsBaseUrl());
        System.out.println(EnvironmentConfig.frameworkConfig.internetBaseUrl());
    }
}
