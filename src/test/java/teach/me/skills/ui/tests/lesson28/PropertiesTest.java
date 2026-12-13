package teach.me.skills.ui.tests.lesson28;

import com.google.j2objc.annotations.Property;
import org.aeonbits.owner.Config;
import org.aeonbits.owner.ConfigFactory;
import org.testng.annotations.Test;
import teach.me.skills.framework.config.EnvironmentConfig;
import teach.me.skills.framework.owner.FrameworkConfig;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class PropertiesTest{
    @Test
    public void propertyTest(){
        Properties properties = new Properties();
        try(InputStream input = Property.class.getClassLoader().getResourceAsStream("owner/framework.properties")){
            properties.load(input);
            System.out.println(properties.getProperty("swag.labs.base.url"));
        }catch(IOException e){
            e.printStackTrace();
        }
    }

    @Test
    public void ownerConfig(){

        System.out.println(EnvironmentConfig.frameworkConfig.swagLabsBaseUrl());
    }
}
