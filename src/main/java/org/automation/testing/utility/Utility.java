package org.automation.testing.utility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Utility {
    public static Object fetchPropertyValue(String key) throws IOException {
        FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"./config.properties");
        Properties prop = new Properties();
        prop.load(fis);
        return prop.get(key);
    }

    public static String fetchLocatorsValue(String key) throws IOException {
        FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"./elements.properties");
        Properties prop = new Properties();
        prop.load(fis);
        return prop.get(key).toString();
    }

    public static String fetchCommLocValue(String key) throws IOException {
        FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"./commonlocators.properties");
        Properties prop = new Properties();
        prop.load(fis);
        return prop.get(key).toString();
    }
}
