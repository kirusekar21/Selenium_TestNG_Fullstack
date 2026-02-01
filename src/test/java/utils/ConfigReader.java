package utils;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {

    private static Properties prop;

    static {
        try {
            FileInputStream ip = new FileInputStream(System.getProperty("user.dir") + "/src/test/resources/Config/global.properties");
            prop = new Properties();
            prop.load(ip);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load global.properties file");
        }
    }

    public static String get(String key) {
        return prop.getProperty(key);
    }
}
