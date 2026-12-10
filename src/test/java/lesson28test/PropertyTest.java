package lesson28test;

import com.google.j2objc.annotations.Property;
import org.testng.annotations.Test;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class PropertyTest {
    Properties properties = new Properties();
    @Test
public void propertyTest(){
    try (
            InputStream input = Property.class.getClassLoader().getResourceAsStream("owner/framework.properties")) {
        properties.load(input);
        System.out.println(properties.getProperty("swag.labs.base.url"));
    } catch (
            IOException e) {
        e.printStackTrace();
    }
}
}

